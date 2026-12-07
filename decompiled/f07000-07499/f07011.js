function reduceNavigationTree(arg0, arg1, arg2) {
  let browserHistory;
  let nextSlice;
  let parent2;
  let parentRouteIndex;
  let tmp3;
  let parent = arg2.origin;
  const nodes = arg2.tree.nodes;
  closure_0 = arg0;
  closure_1 = arg1;
  closure_2 = undefined;
  function attempt() { /* body not rendered: F9676 */ }
  if (typeof arg0.target === "string") {
    const value = nodes.get(arg0.target);
    let tmp5;
    if (value) {
      if (attempt(value)) {
        tmp5 = closure_2;
      }
    }
    tmp3 = tmp5;
  } else if (parent) {
    while (!attempt(parent)) {
      parent = parent.parent;
    }
    tmp3 = closure_2;
  }
  if (tmp3) {
    ({ browserHistory, nextSlice } = tmp3);
    closure_129_0 = nextSlice;
    let node = tmp3.node;
    let tmp7 = nextSlice;
    let tmp8 = nextSlice;
    let tmp9 = browserHistory;
    if (node.parent) {
      do {
        let state;
        ({ parent: parent2, parentRouteIndex } = node);
        closure_130_0 = parentRouteIndex;
        let tmp10 = parent2.state.routes[parentRouteIndex];
        let tmp11 = tmp7;
        let tmp12 = browserHistory;
        if (tmp10.state >= tmp7) {
          state = parent2.state;
        } else {
          let obj = {};
          let tmp13 = obj;
          let arraySpreadResult = HermesBuiltin.arraySpread(obj, parent2.state);
          let routes = parent2.state.routes;
          obj.routes = routes.map(function() { /* body not rendered: F10840 */ });
          state = obj;
        }
        let tmp15 = browserHistory;
        let tmp16 = state;
        if (tmp3.shouldFocus) {
          let value1 = arg1.get(parent2.state.key);
          let prop;
          if (value1 != null) {
            prop = value1.getStateForRouteFocus;
          }
          tmp15 = browserHistory;
          tmp16 = state;
          if (prop) {
            let stateForRouteFocus = value1.getStateForRouteFocus(state, tmp10.key);
            let getBrowserHistoryForRouteFocus = value1.getBrowserHistoryForRouteFocus;
            let browserHistoryForRouteFocus;
            if (getBrowserHistoryForRouteFocus != null) {
              browserHistoryForRouteFocus = getBrowserHistoryForRouteFocus(state, stateForRouteFocus, browserHistory);
            }
            if (browserHistoryForRouteFocus > null) {
              browserHistoryForRouteFocus = browserHistory;
            }
            tmp15 = browserHistoryForRouteFocus;
            tmp16 = stateForRouteFocus;
          }
        }
        closure_129_0 = tmp16;
        browserHistory = tmp15;
        tmp7 = tmp16;
        node = parent2;
        tmp8 = tmp16;
        tmp9 = tmp15;
      } while (parent2.parent);
    }
    const obj1 = { nextState: null };
    obj1.nextState = tmp8;
    let tmp20 = tmp9;
    if (tmp20) {
      const obj6 = { browserHistory: null };
      obj6.browserHistory = tmp9;
      tmp20 = obj6;
    }
    const obj7 = { handled: true };
    HermesBuiltin.arraySpread(obj1, tmp20);
    HermesBuiltin.arraySpread(obj7, obj1);
    obj7.affectedRouteKey = tmp3.affectedRouteKey;
    return obj7;
  } else {
    return { handled: false };
  }
}
