function markPreloadedRoutes(arg0) {
  closure_0 = arg0;
  closure_1 = false;
  let tmp3 = arg0;
  if (closure_1) {
    const obj = {};
    HermesBuiltin.arraySpread(obj, arg0);
    obj.routes = tmp2;
    tmp3 = obj;
  }
  return tmp3;
}
