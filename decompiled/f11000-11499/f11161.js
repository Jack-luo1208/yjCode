function addState(arg0) {
  let first;
  if (arg0 != null) {
    first = arg0.routes[0];
  }
  if (first) {
    const obj = { routes: null };
    const obj1 = {};
    HermesBuiltin.arraySpread(obj1, first);
    obj1.state = closure_1_1(first.state);
    const items = [];
    items[0] = obj1;
    obj.routes = items;
    return obj;
  } else {
    return closure_1_0;
  }
}
