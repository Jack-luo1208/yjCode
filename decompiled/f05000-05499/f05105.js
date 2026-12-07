function clearFocusedPreloadedRoute(arg0) {
  let isPreloaded1;
  if (arg0.routes[arg0.index] != null) {
    isPreloaded1 = tmp2.isPreloaded;
  }
  if (isPreloaded1) {
    const isPreloaded = tmp2.isPreloaded;
    const items = [];
    const obj = {};
    const arraySpreadResult = HermesBuiltin.arraySpread(obj, arg0.routes[arg0.index], Object.assign({ isPreloaded: 0 }));
    HermesBuiltin.applyArguments(arg0.routes, 0);
    items[arg0.index] = arraySpreadResult;
    const obj1 = {};
    HermesBuiltin.arraySpread(obj1, arg0);
    obj1.routes = items;
    return obj1;
  } else {
    return arg0;
  }
}
