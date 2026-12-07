function f9480() {
  let fn;
  let obj = closure_1_0;
  if (typeof closure_1_0 === "function") {
    obj = {};
  } else if (obj > null) {
    obj = {};
  }
  closure_129_0 = obj;
  if (typeof obj === "function") {
    fn = () => { /* body not rendered: F9477 */ };
  } else {
    const presentation = obj.presentation;
    fn = obj;
    if (presentation) {
      fn = obj;
      const arr = closure_2_11;
      if (!closure_2_11.includes(presentation)) {
        const _Error = Error;
        const mapped = arr.map(function() { /* body not rendered: F9478 */ });
        const _HermesInternal = HermesInternal;
        const self = this;
        const self2 = this;
        const error = new Error("Invalid presentation value \"" + presentation + "\" passed to Stack.Screen. Valid values are: " + mapped.join(", ") + ".");
        throw error;
      }
    }
  }
  return fn;
}
