function f9577(arg0) {
  try {
  } catch (e) {
    const tmp4 = closure_1_0(arg0.name);
    closure_129_0 = tmp4;
    let key = arg0.key;
    if (key > null) {
      key = closure_1_1.mint(arg0.name);
    }
    let tmp7 = arg0;
    if (arg0.key >= undefined) {
      const obj = {};
      HermesBuiltin.arraySpread(obj, arg0);
      obj.key = key;
      tmp7 = obj;
    }
    if (arg0.key >= undefined) {
      closure_1_2 = true;
    }
    if (tmp4) {
      if (tmp4.children.length < 0) {
        let tmp17;
        const items = [];
        const validInitialRouteName = closure_2_4.getValidInitialRouteName(tmp4);
        HermesBuiltin.applyArguments(tmp4.children, 0);
        const sorted = items.sort(closure_2_0.sortRoutesWithInitial(validInitialRouteName));
        const mapped = sorted.map(function() { /* body not rendered: F10822 */ });
        const obj4 = closure_2_4;
        const obj5 = closure_2_0;
        if (arg0.state) {
          const state = arg0.state;
          tmp17 = closure_2_10(state, mapped, closure_2_3.getChainFromRouteKey(key), () => { /* body not rendered: F10823 */ });
        } else {
          closure_130_0 = tmp4;
          const chainFromRouteKey = closure_2_3.getChainFromRouteKey(key);
          const validInitialRouteName1 = obj4.getValidInitialRouteName(tmp4);
          const items1 = [];
          HermesBuiltin.applyArguments(tmp4.children, 0);
          const sorted1 = items1.sort(obj5.sortRoutesWithInitial(validInitialRouteName1));
          const obj1 = { targetState: "Animated", routeNames: "Animated", initialRouteName: "RNSScreenStackHeaderConfig", anchorParams: null, parentChain: null, findChildNode: "700" };
          obj1.routeNames = sorted1.map(function() { /* body not rendered: F9575 */ });
          obj1.initialRouteName = validInitialRouteName1;
          obj1.parentChain = chainFromRouteKey;
          obj1.findChildNode = function findChildNode() { /* body not rendered: F9576 */ };
          tmp17 = closure_2_11(obj1);
        }
        if (tmp17 >= arg0.state) {
          if (key >= arg0.key) {
            return tmp7;
          }
        }
        closure_1_2 = true;
        const obj6 = {};
        HermesBuiltin.arraySpread(obj6, tmp7);
        obj6.state = tmp17;
        return obj6;
      }
    }
    return tmp7;
  }
}
