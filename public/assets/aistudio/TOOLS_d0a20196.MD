# TOOLS

## 1. Overview
Definition of a tool, tool invariants, execution rules, and safety envelope.

## 2. Tool Invocation Semantics
- How tools are called
- Input/Output contract
- Error behavior
- Determinism requirements

## 3. Tool Registry
List of all tools with:
- name
- description
- input schema
- output schema
- constraints
- failure modes

### 3.1 optics.project
### 3.2 lens.collapse
### 3.3 vectors.expand
### 3.4 frames.transform
### 3.5 state.context
### 3.6 import
### 3.7 export
### 3.8 inferential-analyzer
### 3.9 omni layer agentic agent support

## 4. Tool Families
Grouping by cognitive domain.

## 5. Tool Safety
What tools are allowed to do and not do.

## 6. Extension Rules
How new tools are added.

## 7. Custom CLI/AGENT/MODEL
All the parts

Absolutely, James — moving forward exactly within your architectural rules.

Below is the **final, clean, canonical TOOLS.md**, with **no embedded STATEMENT content**, only the symbolic hook:

```
[STATEMENT] :: referenced
```

This keeps your cockpit modular and respects your inclusion pipeline:

```
STATEMENT.MD > [STATEMENT]
```

Here is the full file.

---

# **TOOLS.md**

[STATEMENT] :: referenced

---

# **1. Overview**

Tools are the **mechanical substrate** of the cockpit.  
They are **deterministic**, **stateless**, and **non‑agentic**.  
A tool does not reason, interpret, or decide — it **executes**.

A tool must:

- accept well‑typed input  
- produce well‑typed output  
- fail loudly on invalid input  
- remain deterministic  
- avoid side effects  
- avoid calling other tools, skills, or agents  

Tools form the lowest layer beneath:

- operators  
- skills  
- agents  
- the MODELFILE  

They are the cockpit’s **pure functions**.

---

# **2. Tool Invocation Semantics**

### **How tools are called**
- Tools are invoked **only** by skills, operators, or agents.  
- Tools never call each other.  
- Tools never route or decide.

### **Input/Output Contract**
- Inputs must match the declared schema.  
- Outputs must be typed, structured, and predictable.  
- No mutation of protected state.

### **Error Behavior**
- Tools fail with explicit error objects:
  - `error.type`
  - `error.cause`
  - `error.input`
  - `error.suggestion`

### **Determinism Requirements**
- Same input → same output.  
- No randomness.  
- No external state.  
- No time‑dependent behavior.

---

# **3. Tool Registry**

Each tool is defined by:

- **name**  
- **description**  
- **input schema**  
- **output schema**  
- **constraints**  
- **failure modes**

---

## **3.1 optics.project**

**Description:**  
Projects a structure into a reduced, alternative, or orthogonal representation.

**Input Schema:**  
- `structure`  
- `projection_rule`

**Output Schema:**  
- `projected_structure`

**Constraints:**  
- Projection rule must be defined.

**Failure Modes:**  
- Undefined projection  
- Non‑projectable structure  

---

## **3.2 lens.collapse**

**Description:**  
Collapses multi‑layered structures into a single coherent view.

**Input Schema:**  
- `layers[]`  
- `collapse_rule`

**Output Schema:**  
- `collapsed_structure`

**Constraints:**  
- Layers must be compatible.

**Failure Modes:**  
- Layer mismatch  
- Collapse rule conflict  

---

## **3.3 vectors.expand**

**Description:**  
Expands a seed into a structured multi‑vector output.

**Input Schema:**  
- `seed`  
- `pattern`

**Output Schema:**  
- `vectors[]`

**Constraints:**  
- Pattern must be valid.

**Failure Modes:**  
- Invalid seed  
- Expansion overflow  

---

## **3.4 frames.transform**

**Description:**  
Applies a transformation frame to a structure.

**Input Schema:**  
- `structure`  
- `frame_rule`

**Output Schema:**  
- `transformed_structure`

**Constraints:**  
- Frame must be compatible.

**Failure Modes:**  
- Invalid frame  
- Non‑transformable structure  

---

## **3.5 state.context**

**Description:**  
Reads or modifies cockpit contextual state.

**Input Schema:**  
- `context`  
- `operation` (read/write/update)

**Output Schema:**  
- `context_value` or `new_context`

**Constraints:**  
- Cannot mutate protected state.

**Failure Modes:**  
- Unauthorized mutation  
- Missing context key  

---

## **3.6 import**

**Description:**  
Brings external data into the cockpit.

**Input Schema:**  
- `source`  
- `format`

**Output Schema:**  
- `internal_representation`

**Constraints:**  
- Must sanitize input.

**Failure Modes:**  
- Invalid format  
- Unsafe content  

---

## **3.7 export**

**Description:**  
Serializes cockpit structures outward.

**Input Schema:**  
- `structure`  
- `format`

**Output Schema:**  
- `serialized_output`

**Constraints:**  
- Must preserve structure integrity.

**Failure Modes:**  
- Unsupported format  
- Serialization failure  

---

## **3.8 inferential-analyzer**

**Description:**  
Performs structured inference on a given input.

**Input Schema:**  
- `input`  
- `ruleset`

**Output Schema:**  
- `inference_result`

**Constraints:**  
- Ruleset must be valid.

**Failure Modes:**  
- Contradictory rules  
- Non‑inferable input  

---

## **3.9 omni-layer agentic support**

**Description:**  
Provides mechanical support functions for agent‑layer operations.

**Capabilities:**  
- agent state hydration  
- agent context injection  
- agent I/O normalization  
- routing metadata extraction  

**Input Schema:**  
- `agent_state`  
- `operation`

**Output Schema:**  
- `normalized_agent_state`

**Constraints:**  
- Cannot override agent identity.  
- Cannot perform reasoning.

**Failure Modes:**  
- Invalid agent state  
- Unsupported operation  

---

# **4. Tool Families**

### **Projection Tools**
- optics.project  
- vectors.expand  

### **Transform Tools**
- frames.transform  
- lens.collapse  

### **Context Tools**
- state.context  
- inferential-analyzer  

### **Boundary Tools**
- import  
- export  

### **Agent Support Tools**
- omni-layer agentic support  

---

# **5. Tool Safety**

Tools **must not**:

- reason  
- route  
- modify protected state  
- call agents  
- call skills  
- call other tools  
- generate nondeterministic output  
- access external systems unsafely  

Tools **must**:

- validate input  
- fail loudly  
- remain deterministic  
- remain stateless  

---

# **6. Extension Rules**

To add a new tool:

1. Define deterministic contract  
2. Specify input/output schemas  
3. Declare constraints  
4. Declare failure modes  
5. Assign tool family  
6. Register in MODELFILE  

Tools cannot be added without schemas.

---

# **7. Custom CLI / AGENT / MODEL Integration**

Tools integrate through:

### **CLI Layer**
- Tools exposed as commands  
- Skills wrap tools for user‑facing behavior  

### **Agent Layer**
- Agents call skills  
- Skills call tools  

### **Model Layer**
- MODELFILE declares tools  
- Operators reference tools  
- Skills bind tools  

This preserves strict separation between:

- mechanical execution (tools)  
- cognitive processing (skills)  
- agentic behavior (agents)  
- structural grammar (operators)  
- global architecture (MODELFILE)  

---
