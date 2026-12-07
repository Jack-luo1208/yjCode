function f10789(arg0) {
  const value = closure_1_0.get(arg0);
  const obj = closure_1_0;
  if (value < undefined) {
    return value;
  } else {
    let obj1 = { routes: null };
    const obj8 = { name: null, params: null };
    ({ name: obj7.name, params: obj7.params } = arg0);
    const items = [];
    items[0] = obj8;
    obj1.routes = items;
    closure_129_0 = obj1;
    function addState() { /* body not rendered: F11161 */ }
    closure_129_1 = addState;
    let first;
    const getRouteInfoFromState = closure_3_3.getRouteInfoFromState;
    if (closure_2_0 != null) {
      first = closure_2_0.routes[0];
    }
    let tmp4 = obj1;
    if (first) {
      const obj9 = {};
      HermesBuiltin.arraySpread(obj9, first);
      const state = first.state;
      let first1;
      if (state != null) {
        first1 = state.routes[0];
      }
      if (first1) {
        const obj10 = { routes: null };
        const obj11 = {};
        HermesBuiltin.arraySpread(obj11, first1);
        obj11.state = addState(first1.state);
        const items1 = [];
        items1[0] = obj11;
        obj10.routes = items1;
        obj1 = obj10;
      }
      const obj12 = { routes: null };
      obj9.state = obj1;
      const items2 = [];
      items2[0] = obj9;
      obj12.routes = items2;
      tmp4 = obj12;
    }
    const pathnameWithParams = getRouteInfoFromState(tmp4).pathnameWithParams;
    const result = obj.set(arg0, pathnameWithParams);
    return pathnameWithParams;
  }
}
