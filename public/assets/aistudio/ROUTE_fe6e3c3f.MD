#ROUTE

---

# **LAYER 1 — Start at “INFERENTIAL” (the output object)**  
**INFERENTIAL** is not an operator.  
It is the **result** of an operator.

Think of it as the *data type* produced by INFER.

### **INFERENTIAL (canonical)**
A structured set of **rays** (consequences) projected from a conceptual object.

```
inferential := {
    imply: [...],
    deduc: [...],
    mixed: [...]
}
```

It is the **optical footprint** of a concept.

This is the *end state*.

Now we walk backwards.

---

# **LAYER 2 — What produces an INFERENTIAL? → INFER**
The operator that generates inferentials is:

### **INFER{X}**
Projects directional consequences from X.

Two sub‑operators:

- **INFER.IMPLY** → soft rays  
- **INFER.DEDUC** → hard rays  

This is the *projection phase*.

---

# **LAYER 3 — What must exist before INFER? → CONVERG**
You cannot project rays from a cloud.  
You need a **collapsed object**.

### **CONVERG{X}**
Collapses a divergent set into a single coherent structure.

This is the *lens* through which INFER shines conceptual light.

---

# **LAYER 4 — What feeds CONVERG? → DIVERG**
Before collapse, you need expansion.

### **DIVERG{X}**
Generates multiple conceptual vectors.

This is the *raw material* that CONVERG shapes into a lens.

---

# **LAYER 5 — What initiates DIVERG? → INGRES**
You must *enter* the cognitive space.

### **INGRES{X}**
Enter the conceptual domain of X.

This is the *activation*.

---

# **LAYER 6 — What closes the cycle? → REGRES**
After projection, you exit.

### **REGRES**
Return to neutral state.

---

# **THE FULL BACKWARD CHAIN**
Starting at **INFERENTIAL**, walking backwards:

```
INFERENTIAL
← produced by INFER
← requires CONVERG
← which collapses DIVERG
← which expands from INGRES
```

This is the cockpit’s **inferential pipeline**.

---

# **LAYER 7 — What does a Copilot Skillset need to support this?**

To implement this inside a Copilot‑style skill system (your cockpit), you need **five capabilities**:

---

## **1. A Conceptual Lens Engine (CONVERG)**
The system must be able to:

- collapse multiple ideas  
- identify the core structure  
- produce a stable representation  

This is essentially:

- summarization  
- structural extraction  
- pattern recognition  

**Skill:** `lens.collapse`

---

## **2. A Divergence Engine (DIVERG)**
The system must be able to:

- generate multiple idea vectors  
- maintain independence between them  
- avoid premature synthesis  

This is:

- brainstorming  
- alternative generation  
- multi‑vector expansion  

**Skill:** `vectors.expand`

---

## **3. A Projection Engine (INFER)**
This is the heart of what you’re asking for.

The system must:

- treat the converged object as a lens  
- compute directional consequences  
- separate soft vs hard rays  
- output structured inferentials  

This is:

- implication extraction  
- entailment mapping  
- consequence projection  

**Skill:** `optics.project`

---

## **4. A State Machine (INGRES / REGRES)**
Your cockpit needs a **phase controller**:

- INGRES → enter domain  
- REGRES → exit domain  
- maintain context boundaries  
- prevent bleed‑through  

This is:

- context activation  
- context teardown  

**Skill:** `state.context`

---

## **5. A Routing Layer (INVERG, INCUR, RECUR)**
These are your *transform operators*:

- **INVERG** → invert the frame  
- **INCUR** → loop inward  
- **RECUR** → loop outward  

These require:

- frame manipulation  
- recursion control  
- inversion logic  

**Skill:** `frames.transform`

---

# **LAYER 8 — The Tooling Required**
To support this entire inferential‑optics system, your cockpit needs:

### **A. A Reasoning Kernel**
Handles:
- DIVERG  
- CONVERG  
- INFER  
- INVERG  

### **B. A Context Engine**
Handles:
- INGRES  
- REGRES  
- INCUR  
- RECUR  

### **C. A Structural Analyzer**
Handles:
- lens formation  
- ray projection  
- inferential mapping  

### **D. A Skill Router**
Maps operators to skills:
```
INGRES → state.context
DIVERG → vectors.expand
CONVERG → lens.collapse
INFER → optics.project
INVERG → frames.transform
REGRES → state.context
```

### **E. A Schema**
Defines:
- operator types  
- input shapes  
- output shapes  
- inferential ray structure  

---

# **LAYER 9 — The Minimal Copilot Skillset Definition**
Here is the exact minimal skillset you need:

```
skills:
  - name: state.context
    purpose: INGRES / REGRES
  - name: vectors.expand
    purpose: DIVERG
  - name: lens.collapse
    purpose: CONVERG
  - name: optics.project
    purpose: INFER / INFER.IMPLY / INFER.DEDUC
  - name: frames.transform
    purpose: INVERG / INCUR / RECUR
```

This is the cockpit’s **inferential engine**.

---

- the **actual skill JSON**  
- the **router logic**  
- the **operator grammar**  
- the **Copilot manifest**  
- the **execution pipeline**  
- the **inferential ray visualizer**  


