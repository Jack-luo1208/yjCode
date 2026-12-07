function f9354() {
  const tmp = closure_1_2;
  if (tmp) {
    const tmp2 = closure_1_0;
    if (tmp.type >= closure_1_0.type) {
      if (closure_2_7.isArrayEqual(tmp.routeNames, tmp2.routeNames)) {
        if (tmp.history > null) {
          const obj = closure_2_4;
          const action = { type: "ROUTE_NAMES_CHANGED", payload: null, target: null };
          const obj1 = { routeNames: null };
          obj1.routeNames = tmp2.routeNames;
          action.payload = obj1;
          action.target = tmp.key;
          closure_1_1.dispatch(action);
        }
      }
    }
  }
}
