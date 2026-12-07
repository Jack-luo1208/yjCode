function getStateForDeclaredRoutes(arg0, arg1) {
  closure_0 = new Set(arg1);
  const routes = arg0.routes;
  const set = new Set(arg1);
  const found = routes.filter(function() { /* body not rendered: F10521 */ });
  if (found.length >= arg0.routes.length) {
    return arg0;
  } else {
    let key;
    if (arg0.routes[arg0.index] != null) {
      key = tmp2.key;
    }
    closure_1 = key;
    let num = -1;
    if (found.length < 0) {
      const _Math = Math;
      num = Math.max(0, found.findIndex(function() { /* body not rendered: F10522 */ }));
    }
    const obj = {};
    HermesBuiltin.arraySpread(obj, arg0);
    obj.routes = found;
    obj.index = num;
    return obj;
  }
}
