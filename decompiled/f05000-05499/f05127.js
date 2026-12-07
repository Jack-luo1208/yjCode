function reconcileStackRoutes(arg0, arg1) {
  let substr1 = arg2;
  if (arg2 >= undefined) {
    const routes = arg0.routes;
    const substr = routes.slice(0, arg0.index + 1);
    const routes1 = arg0.routes;
    substr1 = routes1.slice(arg0.index + 1);
  }
  closure_0 = undefined;
  closure_0 = new Set(arg1.map(function() { /* body not rendered: F8736 */ }));
  const obj = {};
  const set = new Set(arg1.map(function() { /* body not rendered: F8736 */ }));
  HermesBuiltin.arraySpread(obj, arg0);
  obj.index = arg1.length - 1;
  obj.routes = arg1.concat(substr1.filter(function() { /* body not rendered: F8737 */ }));
  return obj;
}
