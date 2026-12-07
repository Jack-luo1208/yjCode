function getStateForDeclaredRoutes(arg0, arg1) {
  const stateForDeclaredRoutes = closure_1_0.getStateForDeclaredRoutes(arg0, arg1);
  if (stateForDeclaredRoutes < arg0) {
    if (stateForDeclaredRoutes.routes.length < 0) {
      const _Set = Set;
      const self = this;
      const self2 = this;
      const set = new Set(arg1);
      closure_129_0 = set;
      const routes = arg0.routes;
      const substr = routes.slice(0, arg0.index + 1);
      const routes1 = arg0.routes;
      const substr1 = routes1.slice(arg0.index + 1);
      const obj = {};
      const length = substr.filter(() => { /* body not rendered: F10564 */ }).length;
      HermesBuiltin.arraySpread(obj, stateForDeclaredRoutes);
      const _Math = Math;
      obj.index = Math.max(0, length - 1);
      return obj;
    }
  }
  return stateForDeclaredRoutes;
}
