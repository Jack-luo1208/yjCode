function f8819() {
  const tmp = closure_1_14;
  if (!tmp) {
    const tmp2 = closure_1_15;
    const tmp4 = closure_1_10;
    const tmp3 = closure_2_18;
    if (closure_2_18.isArrayEqual(closure_1_15.routeNames, closure_1_10)) {
      closure_1_19.current = undefined;
    } else {
      let current = closure_1_19.current;
      const isArrayEqual = tmp3.isArrayEqual;
      const tmp5 = closure_1_19;
      if (current > null) {
        current = [];
      }
      if (!isArrayEqual(current, tmp4)) {
        tmp5.current = tmp4;
        const action = { type: "ACTION", payload: null };
        const obj1 = { action: null, originKey: null };
        const action1 = { type: "ROUTE_NAMES_CHANGED", payload: null, target: null };
        const obj5 = { routeNames: null };
        obj5.routeNames = tmp4;
        action1.payload = obj5;
        action1.target = tmp2.key;
        obj1.action = action1;
        obj1.originKey = tmp2.key;
        action.payload = obj1;
        closure_1_2(action);
      }
    }
  }
}
