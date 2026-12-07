function appendScreenStackPropsToOptions(arg0, arg1) {
  const obj = {};
  HermesBuiltin.arraySpread(obj, arg0);
  HermesBuiltin.arraySpread(obj, arg1.options);
  closure_0 = obj;
  closure_129_0 = obj;
  if (typeof obj !== "function") {
    const presentation = obj.presentation;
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
  }
  const Children = closure_3().Children;
  const item = Children.forEach(arg1.children, () => { /* body not rendered: F9479 */ });
  return closure_0;
}
