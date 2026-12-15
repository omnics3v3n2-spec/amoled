#requires -Version 7.0
<#
.SYNOPSIS
  ADOnAIOS WebView2 experiment bootstrap and scaffold generator.
.DESCRIPTION
  Ensures core development dependencies, configures WebView2 LAB/MAX flags,
  creates a canonical experiment template, and scaffolds one or all experiments.

  Security-sensitive switches are isolated behind -UnsafeTest. They are never
  enabled by the default Max profile.
#>
[CmdletBinding(SupportsShouldProcess)]
param(
  [ValidateSet('Ensure','New','ApplyAll','Audit','Reset')]
  [string]$Action = 'Ensure',
  [string]$Name,
  [string]$Root = "$env:USERPROFILE\ADOnAIOS\experiments",
  [ValidateSet('Balanced','Max')]
  [string]$Profile = 'Max',
  [switch]$UnsafeTest,
  [switch]$InstallVisualStudioBuildTools,
  [switch]$Force
)

Set-StrictMode -Version Latest
$ErrorActionPreference = 'Stop'
$ProgressPreference = 'SilentlyContinue'

$StateRoot = Join-Path $env:LOCALAPPDATA 'ADOnAIOS\WebViewLab'
$LogRoot = Join-Path $StateRoot 'logs'
$UserDataRoot = Join-Path $StateRoot 'userdata'
$Log = Join-Path $LogRoot ("bootstrap-{0}.log" -f (Get-Date -Format 'yyyyMMdd-HHmmss'))
New-Item -ItemType Directory -Force $Root,$StateRoot,$LogRoot,$UserDataRoot | Out-Null
Start-Transcript -Path $Log -Force | Out-Null

function Write-Step([string]$Text) { Write-Host "`n==> $Text" -ForegroundColor Cyan }
function Has([string]$Command) { [bool](Get-Command $Command -ErrorAction SilentlyContinue) }
function Invoke-WingetEnsure {
  param([Parameter(Mandatory)][string]$Id,[string]$Label=$Id)
  if (-not (Has winget)) { throw 'winget is required. Install or repair App Installer, then rerun.' }
  Write-Step "Ensuring $Label"
  $found = winget list --id $Id --exact --accept-source-agreements 2>$null | Select-String -SimpleMatch $Id
  if (-not $found -or $Force) {
    winget install --id $Id --exact --silent --accept-package-agreements --accept-source-agreements
    if ($LASTEXITCODE -ne 0) { throw "Dependency installation failed: $Id (exit $LASTEXITCODE)" }
  } else { Write-Host "Present: $Label" -ForegroundColor Green }
}

$BalancedFlags = @(
  '--enable-logging=stderr',
  '--log-level=0',
  '--enable-features=msWebView2EnableDraggableRegions'
)
$MaxFlags = $BalancedFlags + @(
  '--auto-open-devtools-for-tabs',
  '--disable-background-timer-throttling',
  '--disable-backgrounding-occluded-windows',
  '--disable-renderer-backgrounding',
  '--enable-gpu-rasterization',
  '--enable-zero-copy',
  '--ignore-gpu-blocklist',
  '--enable-precise-memory-info',
  '--enable-experimental-web-platform-features',
  '--enable-features=WebAssemblySimd,WebAssemblyThreads,SharedArrayBuffer',
  '--autoplay-policy=no-user-gesture-required'
)
$UnsafeFlags = @(
  '--disable-web-security',
  '--allow-running-insecure-content',
  '--allow-insecure-localhost',
  '--allow-file-access-from-files',
  '--disable-site-isolation-trials',
  '--ignore-certificate-errors'
)

function Get-Flags {
  $f = if ($Profile -eq 'Max') { $MaxFlags } else { $BalancedFlags }
  if ($UnsafeTest) { $f += $UnsafeFlags }
  # Last duplicate switch wins in Chromium; deduplicate exact values here.
  @($f | Select-Object -Unique)
}
function Set-LabFlags {
  $value = (Get-Flags) -join ' '
  [Environment]::SetEnvironmentVariable('WEBVIEW2_ADDITIONAL_BROWSER_ARGUMENTS',$value,'User')
  $env:WEBVIEW2_ADDITIONAL_BROWSER_ARGUMENTS = $value
  Set-Content -Path (Join-Path $StateRoot 'active-flags.txt') -Value $value -Encoding utf8
  Write-Host "Activated $Profile flags for current process and future user processes." -ForegroundColor Green
  if ($UnsafeTest) { Write-Warning 'UNSAFE_TEST is active. Use only with disposable local content and isolated user data.' }
}
function Ensure-Dependencies {
  Invoke-WingetEnsure 'Microsoft.EdgeWebView2Runtime' 'WebView2 Evergreen Runtime'
  Invoke-WingetEnsure 'Microsoft.DotNet.SDK.10' '.NET SDK 10'
  Invoke-WingetEnsure 'Git.Git' 'Git'
  Invoke-WingetEnsure 'OpenJS.NodeJS.LTS' 'Node.js LTS'
  Invoke-WingetEnsure 'Microsoft.VisualStudioCode' 'Visual Studio Code'
  if ($InstallVisualStudioBuildTools) {
    Invoke-WingetEnsure 'Microsoft.VisualStudio.2022.BuildTools' 'Visual Studio 2022 Build Tools'
  }
  dotnet --info | Out-File (Join-Path $StateRoot 'dotnet-info.txt') -Encoding utf8
  node --version | Set-Content (Join-Path $StateRoot 'node-version.txt')
  npm --version | Set-Content (Join-Path $StateRoot 'npm-version.txt')
  git --version | Set-Content (Join-Path $StateRoot 'git-version.txt')
}
function New-Experiment {
  param([Parameter(Mandatory)][string]$ExperimentName)
  if ($ExperimentName -notmatch '^[A-Za-z][A-Za-z0-9._-]{1,63}$') { throw 'Name must start with a letter and use 2-64 letters, digits, dot, underscore, or hyphen.' }
  $dir = Join-Path $Root $ExperimentName
  if ((Test-Path $dir) -and -not $Force) { throw "Experiment exists: $dir (use -Force to refresh generated files)" }
  New-Item -ItemType Directory -Force $dir,(Join-Path $dir 'web'),(Join-Path $dir 'data'),(Join-Path $dir 'logs'),(Join-Path $dir 'tests') | Out-Null

  $proj = @"
<Project Sdk="Microsoft.NET.Sdk">
  <PropertyGroup>
    <OutputType>WinExe</OutputType>
    <TargetFramework>net10.0-windows</TargetFramework>
    <UseWPF>true</UseWPF>
    <Nullable>enable</Nullable>
    <ImplicitUsings>enable</ImplicitUsings>
  </PropertyGroup>
  <ItemGroup><PackageReference Include="Microsoft.Web.WebView2" Version="1.*" /></ItemGroup>
</Project>
"@
  Set-Content (Join-Path $dir "$ExperimentName.csproj") $proj -Encoding utf8
  Set-Content (Join-Path $dir 'App.xaml') '<Application x:Class="Experiment.App" xmlns="http://schemas.microsoft.com/winfx/2006/xaml/presentation" xmlns:x="http://schemas.microsoft.com/winfx/2006/xaml" StartupUri="MainWindow.xaml" />' -Encoding utf8
  Set-Content (Join-Path $dir 'App.xaml.cs') 'using System.Windows; namespace Experiment; public partial class App : Application { }' -Encoding utf8
  Set-Content (Join-Path $dir 'MainWindow.xaml') '<Window x:Class="Experiment.MainWindow" xmlns="http://schemas.microsoft.com/winfx/2006/xaml/presentation" xmlns:x="http://schemas.microsoft.com/winfx/2006/xaml" xmlns:wv2="clr-namespace:Microsoft.Web.WebView2.Wpf;assembly=Microsoft.Web.WebView2.Wpf" Title="Experiment" Width="1280" Height="800"><wv2:WebView2 x:Name="View" /></Window>' -Encoding utf8
  $code = @"
using Microsoft.Web.WebView2.Core;
using System;
using System.IO;
using System.Windows;
namespace Experiment;
public partial class MainWindow : Window {
  public MainWindow() { InitializeComponent(); Loaded += async (_,__) => {
    var root = Path.Combine(Environment.GetFolderPath(Environment.SpecialFolder.LocalApplicationData), "ADOnAIOS", "WebViewLab", "userdata", "$ExperimentName");
    var options = new CoreWebView2EnvironmentOptions { AdditionalBrowserArguments = Environment.GetEnvironmentVariable("WEBVIEW2_ADDITIONAL_BROWSER_ARGUMENTS") ?? "" };
    var env = await CoreWebView2Environment.CreateAsync(null, root, options);
    await View.EnsureCoreWebView2Async(env);
    View.CoreWebView2.Settings.AreDevToolsEnabled = true;
    View.CoreWebView2.Settings.AreDefaultContextMenusEnabled = true;
    View.CoreWebView2.Settings.IsWebMessageEnabled = true;
    View.CoreWebView2.SetVirtualHostNameToFolderMapping("experiment.local", Path.Combine(AppContext.BaseDirectory, "web"), CoreWebView2HostResourceAccessKind.DenyCors);
    View.Source = new Uri("https://experiment.local/index.html");
  }; }
}
"@
  Set-Content (Join-Path $dir 'MainWindow.xaml.cs') $code -Encoding utf8
  $html = @"
<!doctype html><meta charset="utf-8"><meta name="viewport" content="width=device-width,initial-scale=1">
<title>$ExperimentName</title><style>:root{color-scheme:dark;background:#0b0f14;color:#dce7f3;font:16px system-ui}main{max-width:900px;margin:10vh auto;padding:24px}code{color:#8ee3cf}</style>
<main><h1>$ExperimentName</h1><p>WebView2 experiment surface active.</p><code id="status"></code></main><script>document.querySelector('#status').textContent='ready · '+navigator.userAgent;</script>
"@
  Set-Content (Join-Path $dir 'web\index.html') $html -Encoding utf8
  $manifest = [ordered]@{ schemaVersion='1.0'; id=$ExperimentName; name=$ExperimentName; kind='experiment'; host='WebView2'; profile=$Profile; unsafe=[bool]$UnsafeTest; enabled=$true; status='registered'; root=$dir; entry='https://experiment.local/index.html'; userData=(Join-Path $UserDataRoot $ExperimentName); dependencies=@('Microsoft.EdgeWebView2Runtime','Microsoft.DotNet.SDK.10','Git.Git','OpenJS.NodeJS.LTS'); capabilities=@('devtools','webMessage','virtualHost','isolatedUserData'); created=(Get-Date).ToString('o'); updated=(Get-Date).ToString('o') }
  $manifest | ConvertTo-Json -Depth 5 | Set-Content (Join-Path $dir 'experiment.json') -Encoding utf8
  Push-Location $dir
  try { dotnet restore; dotnet build -c Debug } finally { Pop-Location }
  Write-Host "Created and built: $dir" -ForegroundColor Green
}
function Apply-All {
  # Ensure every first-level experiment directory has a manifest before applying policy.
  Get-ChildItem $Root -Directory -ErrorAction SilentlyContinue | ForEach-Object {
    $manifestPath = Join-Path $_.FullName 'experiment.json'
    if (-not (Test-Path $manifestPath)) {
      $entry = if (Test-Path (Join-Path $_.FullName 'web\index.html')) { 'https://experiment.local/index.html' } else { $null }
      [ordered]@{
        schemaVersion='1.0'; id=$_.Name; name=$_.Name; kind='experiment'; host='WebView2';
        profile=$Profile; unsafe=[bool]$UnsafeTest; enabled=$true; status='registered';
        root=$_.FullName; entry=$entry; userData=(Join-Path $UserDataRoot $_.Name);
        dependencies=@('Microsoft.EdgeWebView2Runtime','Microsoft.DotNet.SDK.10','Git.Git','OpenJS.NodeJS.LTS');
        capabilities=@('devtools','webMessage','virtualHost','isolatedUserData');
        created=(Get-Date).ToString('o'); updated=(Get-Date).ToString('o')
      } | ConvertTo-Json -Depth 5 | Set-Content $manifestPath -Encoding utf8
    }
  }
  $manifests = Get-ChildItem $Root -Filter experiment.json -File -Recurse -ErrorAction SilentlyContinue
  foreach ($m in $manifests) {
    $j = Get-Content $m.FullName -Raw | ConvertFrom-Json
    $j.profile = $Profile; $j.unsafe = [bool]$UnsafeTest
    $j | ConvertTo-Json | Set-Content $m.FullName -Encoding utf8
    $proj = Get-ChildItem $m.Directory.FullName -Filter *.csproj -File | Select-Object -First 1
    if ($proj) { dotnet restore $proj.FullName; dotnet build $proj.FullName -c Debug }
  }
  Write-Host "Applied profile to $($manifests.Count) registered experiment(s)." -ForegroundColor Green
}
function Audit {
  $runtime = Get-ItemProperty 'HKLM:\SOFTWARE\WOW6432Node\Microsoft\EdgeUpdate\Clients\{F1E7E0C0-7F3B-4A2F-BE04-C2EB5F7776C7}' -ErrorAction SilentlyContinue
  [pscustomobject]@{
    Root=$Root; Profile=$Profile; Unsafe=[bool]$UnsafeTest
    Flags=[Environment]::GetEnvironmentVariable('WEBVIEW2_ADDITIONAL_BROWSER_ARGUMENTS','User')
    DotNet=$(if(Has dotnet){dotnet --version}else{'missing'})
    Node=$(if(Has node){node --version}else{'missing'})
    Git=$(if(Has git){git --version}else{'missing'})
    RegisteredExperiments=@(Get-ChildItem $Root -Filter experiment.json -File -Recurse -ErrorAction SilentlyContinue).Count
    RuntimeRegistryDetected=[bool]$runtime
    Log=$Log
  } | Format-List
}

try {
  switch ($Action) {
    'Ensure'   { Ensure-Dependencies; Set-LabFlags; Audit }
    'New'      { Ensure-Dependencies; Set-LabFlags; if (-not $Name) { throw '-Name is required for -Action New.' }; New-Experiment $Name }
    'ApplyAll' { Ensure-Dependencies; Set-LabFlags; Apply-All; Audit }
    'Audit'    { Audit }
    'Reset'    { [Environment]::SetEnvironmentVariable('WEBVIEW2_ADDITIONAL_BROWSER_ARGUMENTS',$null,'User'); Remove-Item Env:WEBVIEW2_ADDITIONAL_BROWSER_ARGUMENTS -ErrorAction SilentlyContinue; Write-Host 'WebView2 user flags cleared.' -ForegroundColor Green }
  }
} finally { Stop-Transcript | Out-Null }
