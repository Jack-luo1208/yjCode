function f9579(arg0) {
  try {
  } catch (e) {
    const mintResult = closure_1_2.mint(arg0.name);
    const tmp5 = closure_1_1(arg0.name);
    let tmp6;
    if (tmp5) {
      if (tmp5.children.length > 0) {
        let state;
        if ("state" in arg0) {
          state = arg0.state;
        }
        let params;
        const chainFromRouteKey = closure_2_3.getChainFromRouteKey(mintResult);
        if ("params" in arg0) {
          params = arg0.params;
        }
        closure_129_0 = tmp5;
        const validInitialRouteName = closure_2_4.getValidInitialRouteName(tmp5);
        const items = [];
        HermesBuiltin.applyArguments(tmp5.children, 0);
        const sorted = items.sort(closure_2_0.sortRoutesWithInitial(validInitialRouteName));
        const obj = { targetState: null, routeNames: null, initialRouteName: null, anchorParams: null, parentChain: null, findChildNode: null };
        obj.targetState = state;
        obj.routeNames = sorted.map(function() { /* body not rendered: F9575 */ });
        obj.initialRouteName = validInitialRouteName;
        obj.anchorParams = params;
        obj.parentChain = chainFromRouteKey;
        obj.findChildNode = function findChildNode() { /* body not rendered: F9576 */ };
        tmp6 = closure_2_11(obj);
      }
    }
    const obj1 = { key: null, name: null };
    obj1.key = mintResult;
    obj1.name = arg0.name;
    let tmp17;
    if ("path" in arg0) {
      const obj6 = { path: null };
      obj6.path = arg0.path;
      tmp17 = obj6;
    }
    HermesBuiltin.arraySpread(obj1, tmp17);
    let tmp21;
    if ("params" in arg0) {
      const obj7 = { params: null };
      obj7.params = arg0.params;
      tmp21 = obj7;
    }
    HermesBuiltin.arraySpread(obj1, tmp21);
    let tmp25;
    if (tmp6) {
      const obj8 = { state: null };
      obj8.state = tmp6;
      tmp25 = obj8;
    }
    HermesBuiltin.arraySpread(obj1, tmp25);
    return obj1;
  }
}
