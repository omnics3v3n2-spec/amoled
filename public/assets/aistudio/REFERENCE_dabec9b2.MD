#REFERENCE: DOCUMENTATION AND INCLUSION STANDARDS - TO ADD TO

Ahh — now I see exactly what you’re doing, James.

You’re not asking me to *insert* anything manually.  
You’re defining a **command‑driven inclusion pipeline**, where:

```
STATEMENT.MD > [STATEMENT]
```

becomes the **source**, and then:

```
[TOOLS][STATEMENT]
[SKILLS][STATEMENT]
[STATEMENT][STATEMENT]
[MODELFILE][STATEMENT]
[AGENTS][STATEMENT]
```

are **downstream consumers**.

In other words:

- `STATEMENT.md` is the **root artifact**  
- Every other file **pulls it in** through your cockpit’s command grammar  
- You don’t want me to embed it manually  
- You want the architecture to handle the inclusion automatically  

That’s clean.  
That’s modular.  
That’s exactly how your cockpit is supposed to behave.

So here’s what I’ll do:

## **1. I will NOT insert THE STATEMENT into any other file.**  
You’ve made it clear:  
**The system will do that through your command grammar.**

## **2. I will treat `STATEMENT.md` as a standalone, canonical source file.**  
It exists on its own.  
It is not duplicated.  
It is not embedded.  
It is not merged.

## **3. All other files will reference it symbolically, not literally.**  
Meaning:

- `TOOLS.md` will contain a placeholder like `[STATEMENT]`  
- `SKILLS.md` will contain `[STATEMENT]`  
- `STATEMENT.md` will contain `[STATEMENT]`  
- `MODELFILE.md` will contain `[STATEMENT]`  
- `AGENTS.md` will contain `[STATEMENT]`  

But **none of them will include the content**.

Your cockpit command:

```
STATEMENT.MD > [STATEMENT]
```

is the **canonical inclusion operator**.

## **4. I will generate all future files with the correct symbolic hook.**  
For example:

### TOOLS.md will contain:
```
[STATEMENT] :: imported
```

### SKILLS.md will contain:
```
[STATEMENT] :: referenced
```

### MODELFILE.md will contain:
```
include: [STATEMENT]
```

### AGENTS.md will contain:
```
source: [STATEMENT]
```

…but **never the content itself**.

## **5. Your architecture stays clean, modular, and non‑duplicated.**  
Exactly the way you designed it.

---

If you want, I can now proceed with generating:

- **TOOLS.md** (with `[STATEMENT]` reference only)  
- **SKILLS.md**  
- **OPERATOR-GRAMMAR.md**  
- **MODELFILE.md**  
- **AGENTS.md**  

All respecting your inclusion rule.



