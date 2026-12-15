#REASONING
#
#INGRES → DIVERG → CONVERG → INFER → (MICRO / METAMICRO if needed) → INVERG (optional) → REGRES
#
function MICROCORE(reasoning_request):

  # 1. INGRES — enter domain
  state.context → context.enter(reasoning_request.domain)

  # 2. DIVERG / BRAINSTORM — expand possibilities
  candidates = vectors.expand → {
      vectors.scatter(reasoning_request.seed),
      vectors.branch(...)
  }

  # 3. CONVERG — collapse into a lens
  lens_block = lens.collapse → {
      lens.reduce(candidates),
      lens.stabilize(...)
  }

  # 4. INFER — project inferentials
  inferentials = optics.project → {
      rays = optics.raycast(lens_block),
      optics.rayclassify(rays)
  }

  # 5. Analyze inferentials
  analysis = INFERENTIAL_ANALYZER(inferentials)

  # 6. Trigger MICRO / METAMICRO if needed
  if analysis.triggers.MICRO:
      lens_block = micro.clarify → {
          micro.lens(lens_block),
          micro.trace(lens_block),
          micro.disambiguate(lens_block)
      }
      inferentials = optics.project(lens_block)

  else if analysis.triggers.METAMICRO:
      meta_block = metamicro.meta_clarify → {
          metamicro.framecheck(lens_block),
          metamicro.rulemap(lens_block),
          metamicro.oscillation_fix(lens_block)
      }
      # meta_block can adjust operators / frames before re-running

  # 7. Optional INVERG / RECUR / INCUR
  if reasoning_request.requires_inversion:
      transformed = frames.transform → {
          frames.flip(lens_block or meta_block),
          frames.loop(...)
      }
  else:
      transformed = lens_block

  # 8. REGRES — exit domain
  state.context → context.exit(reasoning_request.domain)

  # 9. Expression / output
  output = expression.generate → {
      expression.render(transformed or inferentials)
  }

  return {
    lens: lens_block,
    inferentials: inferentials,
    transformed: transformed,
    output: output
  }
