function f8976(arg0, arg1) {
  let flag = false;
  if (closure_0) {
    const tmp2 = closure_1;
    let key1;
    if (closure_1 != null) {
      key1 = tmp2.key;
    }
    flag = false;
    if (key1) {
      flag = false;
      if (closure_4) {
        const key = tmp2.key;
        const findFocusedRouteResult = closure_1_3.findFocusedRoute(tmp5);
        let key2;
        if (findFocusedRouteResult != null) {
          key2 = findFocusedRouteResult.key;
        }
        let tmp9 = key === key2;
        if (tmp9) {
          let someResult;
          if (closure_2 != null) {
            const routes = closure_2.routes;
            someResult = routes.some(() => { /* body not rendered: F10663 */ });
          }
          tmp9 = someResult;
        }
        flag = tmp9;
      }
    }
  }
  closure_0 = flag;
  const obj = { routes: null };
  const items = [];
  const obj1 = { name: arg0, params: arg1 };
  items[0] = obj1;
  obj.routes = items;
  closure_1 = obj;
  function constructState() { /* body not rendered: F10664 */ }
  closure_2 = constructState;
  let tmp11 = obj;
  if (closure_4) {
    const first = closure_4.routes[0];
    if (!flag) {
      const obj7 = {};
      HermesBuiltin.arraySpread(obj7, first);
      const state = first.state;
      let tmp16 = obj;
      if (state) {
        const first1 = state.routes[0];
        if (!flag) {
          const obj8 = { routes: null };
          const obj9 = {};
          HermesBuiltin.arraySpread(obj9, first1);
          obj9.state = constructState(first1.state);
          const items1 = [];
          items1[0] = obj9;
          obj8.routes = items1;
          tmp16 = obj8;
        } else {
          tmp16 = obj;
        }
      }
      const obj10 = { routes: null };
      obj7.state = tmp16;
      const items2 = [];
      items2[0] = obj7;
      obj10.routes = items2;
      tmp11 = obj10;
    } else {
      tmp11 = obj;
    }
  }
  let config;
  const tmp21 = closure_5;
  if (closure_3 != null) {
    config = closure_3.config;
  }
  return tmp21(tmp11, config);
}
