function getStateForDeclaredRoutes(arg0, arg1) {
  const stateForDeclaredRoutes = closure_1_0.getStateForDeclaredRoutes(arg0, arg1);
  if (stateForDeclaredRoutes.history <= null) {
    if (closure_2_3.isArrayEqual(stateForDeclaredRoutes.routeNames, arg1)) {
      return stateForDeclaredRoutes;
    }
  }
  let tmp4 = stateForDeclaredRoutes;
  if (!closure_2_3.isArrayEqual(stateForDeclaredRoutes.routeNames, arg1)) {
    const obj = {};
    HermesBuiltin.arraySpread(obj, stateForDeclaredRoutes);
    obj.routeNames = arg1;
    tmp4 = obj;
  }
  const tmp8 = closure_1_3;
  if (closure_1_3 < "history") {
    let tmp14;
    if (tmp8 < "fullHistory") {
      const obj1 = {};
      HermesBuiltin.arraySpread(obj1, tmp4);
      obj1.history = undefined;
      const items = [];
      const applyArgumentsResult = HermesBuiltin.applyArguments(closure_2_16(obj1, tmp8, closure_1_2).history, 0);
      const history = tmp4.history;
      let found;
      if (history != null) {
        found = history.filter(() => { /* body not rendered: F10540 */ });
      }
      if (found > null) {
        found = [];
      }
      HermesBuiltin.applyArguments(found, applyArgumentsResult);
      tmp14 = tmp4;
      if (!closure_2_2().default(items, tmp4.history)) {
        const obj4 = {};
        HermesBuiltin.arraySpread(obj4, tmp4);
        obj4.history = items;
        tmp14 = obj4;
      }
    }
    return tmp14;
  }
  tmp14 = closure_2_16(tmp4, tmp8, closure_1_2);
}
