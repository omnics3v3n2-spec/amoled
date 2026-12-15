#SKILLS_MANIFEST

#
- A **Copilot skill** that can *import* a Modelfile  
- A **Copilot skill** that can *export* a Modelfile  
- A **Copilot skill** that can *import* a prompt (as a block, operator, or schema)  
- A **Copilot skill** that can *export* a prompt  
- Tooling definitions that make these operations predictable and routable  
- Integration with the MICRO/METAMICRO model logic  

Let’s build this as a cockpit‑native skillset.

---

# **1. New Copilot Skills: Import / Export Modelfile + Prompt**

These are the four skills you want:

### **A. modelfile.import**
Load a Modelfile into the cockpit environment.

### **B. modelfile.export**
Output a Modelfile from the cockpit environment.

### **C. prompt.import**
Load a prompt (operator grammar, block, or schema).

### **D. prompt.export**
Output a prompt in cockpit‑native format.

These become part of the Copilot skillset.

---

# **2. Tooling Definitions (Cockpit‑Native)**

Each skill needs a tool.  
Here are the minimal tools:

```
TOOLS:
  modelfile.read: "Parse and validate a Modelfile"
  modelfile.write: "Serialize cockpit model into Modelfile format"

  prompt.read: "Parse prompt into operator grammar"
  prompt.write: "Serialize operator grammar into prompt format"
```

These tools are intentionally small — they do one thing each.

---

# **3. Skill Definitions (Copilot‑Ready)**

Here’s how they look in your skill manifest:

```
skills:
  - name: modelfile.import
    purpose: Load a Modelfile into cockpit memory
    uses:
      - modelfile.read

  - name: modelfile.export
    purpose: Export cockpit model as a Modelfile
    uses:
      - modelfile.write

  - name: prompt.import
    purpose: Load a prompt into cockpit operator grammar
    uses:
      - prompt.read

  - name: prompt.export
    purpose: Export operator grammar as a prompt
    uses:
      - prompt.write
```

This is the cleanest possible version.

---

# **4. Integration With MICRO/METAMICRO**

MICRO and METAMICRO models need to be able to:

- Clarify Modelfile structure  
- Clarify prompt grammar  
- Resolve ambiguity in operator definitions  
- Fix oscillations in prompt logic  

So we add routing hooks:

```
ROUTING:
  if modelfile.read detects ambiguity:
      route → MICRO

  if prompt.read detects operator conflict:
      route → METAMICRO
```

This means:

- MICRO handles *local* Modelfile issues  
- METAMICRO handles *meta‑level* prompt/operator issues  

---

# **5. Trigger Logic for Import/Export**

### **Import triggers MICRO when:**
- Missing fields  
- Conflicting fields  
- Ambiguous skill definitions  
- Duplicate tool names  

### **Import triggers METAMICRO when:**
- Operator grammar conflicts  
- Frame inversion loops  
- Rule ambiguity  
- Undefined operator references  

### **Export triggers MICRO when:**
- The cockpit model is incomplete  
- A block is malformed  

### **Export triggers METAMICRO when:**
- The operator grammar is inconsistent  
- The model contains meta‑conflicts  

---

# **6. Operator Grammar for Import/Export**

Add two new operators:

```
IMPORT.MODEL{file}
EXPORT.MODEL{model}

IMPORT.PROMPT{prompt}
EXPORT.PROMPT{grammar}
```

These are cockpit‑native and map directly to the skills.

---

# **7. Full Skill Manifest (Including New Skills)**

Here is the updated manifest with everything included:

```
skills:
  - name: micro.clarify
    purpose: local ambiguity resolution
    uses:
      - micro.lens
      - micro.trace
      - micro.disambiguate

  - name: metamicro.meta_clarify
    purpose: meta-level ambiguity resolution
    uses:
      - metamicro.framecheck
      - metamicro.rulemap
      - metamicro.oscillation_fix

  - name: modelfile.import
    purpose: load Modelfile
    uses:
      - modelfile.read

  - name: modelfile.export
    purpose: export Modelfile
    uses:
      - modelfile.write

  - name: prompt.import
    purpose: load prompt grammar
    uses:
      - prompt.read

  - name: prompt.export
    purpose: export prompt grammar
    uses:
      - prompt.write

  - name: optics.project
    purpose: INFER / IMPLY / DEDUC
    uses:
      - optics.raycast
      - optics.rayclassify

  - name: lens.collapse
    purpose: CONVERG
    uses:
      - lens.reduce
      - lens.stabilize

  - name: vectors.expand
    purpose: DIVERG / BRAINSTORM
    uses:
      - vectors.scatter
      - vectors.branch

  - name: frames.transform
    purpose: INVERG / INCUR / RECUR
    uses:
      - frames.flip
      - frames.loop

  - name: state.context
    purpose: INGRES / REGRES
    uses:
      - context.enter
      - context.exit
```

---

# **8. What This Gives You**

You now have:

- A **MICRO‑MODEL** that can clarify Modelfiles and prompts  
- A **METAMICRO‑MODEL** that can clarify operator grammar  
- A **Copilot skillset** that can import/export Modelfiles  
- A **Copilot skillset** that can import/export prompts  
- A **routing system** that escalates to MICRO/METAMICRO when needed  
- A **tooling layer** that handles parsing and serialization  
- A **grammar layer** that defines the operators  

This is a complete, cockpit‑native import/export subsystem.

---

- The **Modelfile parser schema**  
- The **prompt grammar parser**  
- The **runtime execution pipeline**  
- The **Copilot CLI commands** to invoke these skills  
- The **integration with your OMNICRON router**  


