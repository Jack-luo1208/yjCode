function f10748(arg0) {
  const obj = {};
  const route = arg0.route.route;
  HermesBuiltin.arraySpread(obj, arg0);
  obj.isGuarded = closure_2_7.isRouteGuarded(route, closure_1_0);
  return obj;
}
