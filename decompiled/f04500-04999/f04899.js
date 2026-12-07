function findRouteNodeAndParamsForState(arg0, arg1) {
  let state;
  let tmp = arg1;
  const obj = {};
  if (arg1) {
    let tmp5 = tmp2;
    let tmp6 = tmp2;
    if (tmp) {
      do {
        let index = tmp.index;
        let tmp7 = tmp5;
        let tmp8 = tmp;
        let routes = tmp.routes;
        if (index > null) {
          index = tmp.routes.length - 1;
        }
        let tmp9 = routes[index];
        let params;
        let _Object = Object;
        if (tmp9 != null) {
          params = tmp9.params;
        }
        let obj1 = assign(obj, params);
        let name;
        if (tmp9 != null) {
          name = tmp9.name;
        }
        closure_0 = name;
        let found;
        if (tmp5 != null) {
          let children = tmp5.children;
          found = children.find(() => { /* body not rendered: F8634 */ });
        }
        state = undefined;
        if (tmp9 != null) {
          state = tmp9.state;
        }
        tmp = state;
        tmp5 = found;
        tmp6 = found;
      } while (state);
    }
    const obj4 = { routeNode: null, params: null };
    obj4.routeNode = tmp6;
    obj4.params = obj;
    return obj4;
  } else {
    const obj5 = { routeNode: "type", params: "mark" };
    obj5.params = obj;
    return obj5;
  }
}
