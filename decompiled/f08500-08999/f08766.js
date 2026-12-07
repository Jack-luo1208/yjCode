function f8766(arg0, arg1) {
  if (arg0[arg1.pattern]) {
    let everyResult;
    const routeNames = arg0[arg1.pattern].routeNames;
    closure_0 = routeNames;
    const routeNames1 = arg1.routeNames;
    closure_1 = routeNames1;
    if (routeNames.length > routeNames1.length) {
      everyResult = routeNames1.every(function() { /* body not rendered: F10591 */ });
    } else {
      everyResult = routeNames.every(function() { /* body not rendered: F10592 */ });
    }
    if (!everyResult) {
      const _Error = Error;
      const pattern = arg1.pattern;
      const joined = routeNames.join(" > ");
      const _HermesInternal = HermesInternal;
      const self = this;
      const self2 = this;
      const error = new Error("Found conflicting screens with the same pattern. The pattern '" + pattern + "' resolves to both '" + joined + "' and '" + routeNames1.join(" > ") + "'. Patterns must be unique and cannot resolve to more than one screen.");
      throw error;
    }
  }
  const obj = { [arg1.pattern]: arg1 };
  return Object.assign(arg0, obj);
}
