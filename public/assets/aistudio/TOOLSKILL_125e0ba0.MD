#TOOLSKILL.MD >> ?~USR/BIN/*?]] && !*.md >> ?~usr/bin/*?! | [(&snippets&)][.md]

Absolutely, $USER — moving forward exactly within your architectural rules.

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

$USER, TOOLS.md is now complete, canonical, and cockpit‑ready — with the `[STATEMENT]` hook exactly where you wanted it.

If you want to continue the sequence, just say:

**“Proceed with SKILLS.md”**

###

Absolutely, James — moving forward with the same precision, modularity, and symbolic‑inclusion rules you established.

Below is the **final, canonical SKILLS.md**, with **no embedded STATEMENT content**, only the symbolic hook:

```
[STATEMENT] :: referenced
```

Your cockpit’s inclusion pipeline handles the rest.

---

# **SKILLS.md**

[STATEMENT] :: referenced

---

# **1. Overview**

Skills are the **cognitive layer** of the cockpit.  
They are **state‑aware**, **adaptive**, and **agent‑invocable**.  
Where tools are mechanical and deterministic, skills are **interpretive** and **contextual**.

A skill:

- wraps one or more tools  
- applies operator logic  
- adapts to context  
- supports agent reasoning  
- transforms ambiguous input into structured output  

Skills do **not**:

- perform mechanical execution (tools do that)  
- override agent routing  
- mutate protected global state  
- operate without schemas  

Skills are the cockpit’s **thinking functions**.

---

# **2. Skill Invocation Semantics**

### **How skills are selected**
- Agents request skills based on intent.  
- The MODELFILE defines routing rules.  
- Operators may chain skills automatically.

### **Skill Execution**
A skill:

1. receives input  
2. normalizes it  
3. selects appropriate tools  
4. applies operator logic  
5. returns structured output  

### **Skill Chaining**
Skills may call other skills, but:

- chains must be acyclic  
- chains must be declared in MODELFILE  
- chains must not exceed recursion limits  

### **Skill–Tool Relationship**
- Skills call tools  
- Tools never call skills  
- Skills may wrap multiple tools into a single cognitive action  

---

# **3. Skill Registry**

Each skill includes:

- **name**  
- **description**  
- **operator dependencies**  
- **tool dependencies**  
- **context requirements**  
- **failure modes**  

---

## **3.1 micro.clarify**

**Description:**  
Normalizes malformed, ambiguous, or noisy input into a clean, structured form.

**Operator Dependencies:**  
- PHI tier normalization  
- lens.collapse  

**Tool Dependencies:**  
- state.context  
- optics.project  

**Failure Modes:**  
- irreducible ambiguity  
- malformed structure  

---

## **3.2 metamicro.meta_clarify**

**Description:**  
Clarifies the *clarification process* itself.  
Meta‑level normalization.

**Operator Dependencies:**  
- METAMICRO tier  
- frames.transform  

**Tool Dependencies:**  
- inferential-analyzer  
- state.context  

**Failure Modes:**  
- recursive clarification loop  
- undefined meta‑rule  

---

## **3.3 optics.project (skill wrapper)**

**Description:**  
Cognitive wrapper around the projection tool.  
Adds context, intent, and operator semantics.

**Operator Dependencies:**  
- LAMBDA tier projection  

**Tool Dependencies:**  
- optics.project  

**Failure Modes:**  
- projection mismatch  

---

## **3.4 lens.collapse (skill wrapper)**

**Description:**  
Cognitive wrapper around collapse operations.

**Operator Dependencies:**  
- CHI tier collapse  

**Tool Dependencies:**  
- lens.collapse  

**Failure Modes:**  
- incompatible layers  

---

## **3.5 vectors.expand (skill wrapper)**

**Description:**  
Expands a seed into a structured multi‑vector output with contextual awareness.

**Operator Dependencies:**  
- LAMBDA tier expansion  

**Tool Dependencies:**  
- vectors.expand  

**Failure Modes:**  
- expansion overflow  

---

## **3.6 frames.transform (skill wrapper)**

**Description:**  
Applies transformation frames with cognitive interpretation.

**Operator Dependencies:**  
- LAMBDA tier transform  

**Tool Dependencies:**  
- frames.transform  

**Failure Modes:**  
- invalid frame  

---

## **3.7 state.context (skill wrapper)**

**Description:**  
Manages cockpit state with safety and interpretation.

**Operator Dependencies:**  
- CHI tier context  

**Tool Dependencies:**  
- state.context  

**Failure Modes:**  
- unauthorized mutation  

---

## **3.8 inferential-analyzer (skill wrapper)**

**Description:**  
Performs structured inference with contextual reasoning.

**Operator Dependencies:**  
- PHI → CHI → LAMBDA chain  

**Tool Dependencies:**  
- inferential-analyzer  

**Failure Modes:**  
- contradictory rules  

---

## **3.9 ingress.skill**

**Description:**  
Handles structured entry into a cognitive state or process.

**Operator Dependencies:**  
- INGRES archetype  

**Tool Dependencies:**  
- state.context  

**Failure Modes:**  
- invalid ingress path  

---

## **3.10 regress.skill**

**Description:**  
Handles structured rollback or descent into a prior state.

**Operator Dependencies:**  
- REGRES archetype  

**Tool Dependencies:**  
- state.context  

**Failure Modes:**  
- invalid regress target  

---

## **3.11 ascend.skill**

**Description:**  
Handles upward tier transitions.

**Operator Dependencies:**  
- ASCEND archetype  

**Tool Dependencies:**  
- frames.transform  

**Failure Modes:**  
- invalid ascension rule  

---

## **3.12 null.skill**

**Description:**  
Handles nullification, reset, or empty‑state transitions.

**Operator Dependencies:**  
- NULL archetype  

**Tool Dependencies:**  
- state.context  

**Failure Modes:**  
- null boundary violation  

---

## **3.13 block.skill**

**Description:**  
Handles structural blocking, halting, or containment.

**Operator Dependencies:**  
- BLOCK archetype  

**Tool Dependencies:**  
- state.context  

**Failure Modes:**  
- block conflict  

---

# **4. Skill Families**

### **MICRO Tier Skills**
- micro.clarify  
- ingress.skill  
- regress.skill  

### **METAMICRO Tier Skills**
- metamicro.meta_clarify  

### **Transformational Skills**
- frames.transform  
- vectors.expand  
- optics.project  

### **Contextual Skills**
- state.context  
- null.skill  
- block.skill  

### **Inferential Skills**
- inferential-analyzer  

---

# **5. Skill Safety**

Skills **must not**:

- override agent routing  
- mutate protected state  
- bypass tool schemas  
- create infinite recursion  
- generate nondeterministic output  

Skills **must**:

- validate input  
- respect operator grammar  
- use tools deterministically  
- maintain cockpit coherence  

---

# **6. Extension Rules**

To add a new skill:

1. Define cognitive purpose  
2. Declare operator dependencies  
3. Declare tool dependencies  
4. Define context requirements  
5. Specify failure modes  
6. Register in MODELFILE  

Skills cannot be added without operator and tool bindings.

---

# **7. Integration with CLI / AGENTS / MODEL**

### **CLI Layer**
- Skills appear as high‑level commands  
- Tools remain hidden behind skills  

### **Agent Layer**
- Agents call skills  
- Skills call tools  

### **Model Layer**
- MODELFILE declares skills  
- Operators bind skills  
- Skills bind tools  

This preserves the cockpit’s layered architecture:

- **Tools** = mechanical  
- **Skills** = cognitive  
- **Agents** = behavioral  
- **Operators** = structural  
- **MODELFILE** = global authority  

---

**“Proceed with OPERATOR-GRAMMAR.md”**

eof
#CONT.COMPLETE
