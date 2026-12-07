function f9477() {
  const items = [];
  HermesBuiltin.applyArguments(HermesBuiltin.apply(0), 0);
  const applyWithNewTargetResult = HermesBuiltin.applyWithNewTarget(items, undefined);
  closure_129_0 = applyWithNewTargetResult;
  if (typeof applyWithNewTargetResult !== "function") {
    const presentation = applyWithNewTargetResult.presentation;
    if (presentation) {
      const arr2 = closure_2_11;
      if (!closure_2_11.includes(presentation)) {
        const _Error = Error;
        const mapped = arr2.map(function() { /* body not rendered: F9478 */ });
        const _HermesInternal = HermesInternal;
        const self = this;
        const self2 = this;
        const error = new Error("Invalid presentation value \"" + presentation + "\" passed to Stack.Screen. Valid values are: " + mapped.join(", ") + ".");
        throw error;
      }
    }
  }
  return applyWithNewTargetResult;
}
