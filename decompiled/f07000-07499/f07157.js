function appendMissingPlaceholderTabRoutes(arg0, arg1) {
  closure_0 = arg0;
  closure_1 = arg1;
  const routeNames = arg0.routeNames;
  if (routeNames.some(() => { /* body not rendered: F9764 */ })) {
    let key;
    if (arg0.routes[arg0.index] != null) {
      key = tmp2.key;
    }
    closure_2 = key;
    const routeNames1 = arg0.routeNames;
    const mapped = routeNames1.map(() => { /* body not rendered: F9765 */ });
    const _Math = Math;
    const obj1 = {};
    const bound = Math.max(0, mapped.findIndex(() => { /* body not rendered: F9766 */ }));
    HermesBuiltin.arraySpread(obj1, arg0);
    obj1.index = bound;
    obj1.routes = mapped;
    return obj1;
  } else {
    return arg0;
  }
}
