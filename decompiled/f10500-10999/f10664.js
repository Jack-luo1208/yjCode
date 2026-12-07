function constructState(arg0) {
  try {
    const tmp2 = arg0;
    if (!tmp2) {
      return closure_1_1;
    }
  } catch (e) {
    const first = arg0.routes[0];
    const tmp5 = closure_1_0;
    if (tmp5) {
      if (!first.state) {
        return closure_1_1;
      }
    }
    const obj = { routes: null };
    const obj1 = {};
    HermesBuiltin.arraySpread(obj1, first);
    obj1.state = closure_1_2(first.state);
    const items = [];
    items[0] = obj1;
    obj.routes = items;
    return obj;
  }
}
