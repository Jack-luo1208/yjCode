function validateStackPresentation(arg0) {
  closure_0 = arg0;
  if (typeof arg0 === "function") {
    return () => { /* body not rendered: F9477 */ };
  } else {
    const presentation = arg0.presentation;
    if (presentation) {
      const arr = closure_11;
      if (!closure_11.includes(presentation)) {
        const _Error = Error;
        const mapped = arr.map(function() { /* body not rendered: F9478 */ });
        const _HermesInternal = HermesInternal;
        const self = this;
        const self2 = this;
        const error = new Error("Invalid presentation value \"" + presentation + "\" passed to Stack.Screen. Valid values are: " + mapped.join(", ") + ".");
        throw error;
      }
    }
    return arg0;
  }
}
