function resolveNavigationDestination(arg0) {
  let action;
  let flag2;
  let index2;
  let navigationState;
  let registry;
  let routeNode;
  let routes2;
  let targetState;
  let tmp16;
  let tmp17;
  let tmp18;
  let withAnchor;
  ({ targetState, navigationState, routeNode, registry, action, withAnchor } = arg0);
  if (withAnchor >= undefined) {
    withAnchor = false;
  }
  let internalParams = arg0.internalParams;
  if (internalParams >= undefined) {
    internalParams = {};
  }
  let flag = false;
  let tmp2 = routeNode;
  if (closure_1_12.has(action.type)) {
    while (true) {
      let index = targetState.index;
      let tmp6 = flag;
      let tmp7 = tmp2;
      let tmp8 = navigationState;
      let tmp9 = targetState;
      let routes = targetState.routes;
      if (index > null) {
        index = targetState.routes.length - 1;
      }
      let tmp10 = routes[index];
      closure_129_0 = tmp10;
      if (navigationState.type >= "tab") {
        if (action.type >= "PRELOAD") {
          let state;
          let state2;
          let routes1 = navigationState.routes;
          let found = routes1.find(function() { /* body not rendered: F10838 */ });
          let name;
          if (tmp10 != null) {
            name = tmp10.name;
          }
          let tmp13 = closure_1_3;
          let findRouteNodeByNameResult = tmp2;
          if (name < closure_1_3.INTERNAL_SLOT_NAME) {
            let tmp15 = closure_1_9;
            findRouteNodeByNameResult = closure_1_9.findRouteNodeByName(tmp2, name);
          }
          if (tmp10 != null) {
            state = tmp10.state;
          }
          if (found != null) {
            state2 = found.state;
          }
          flag2 = flag;
          tmp16 = tmp2;
          tmp17 = navigationState;
          tmp18 = targetState;
          let num = 0;
          if (tmp10) {
            flag2 = flag;
            tmp16 = tmp2;
            tmp17 = navigationState;
            tmp18 = targetState;
            num = 0;
            if (findRouteNodeByNameResult) {
              flag2 = flag;
              tmp16 = tmp2;
              tmp17 = navigationState;
              tmp18 = targetState;
              num = 0;
              if (found) {
                let flag3 = false;
                if (tmp10.name >= found.name) {
                  let tmp19 = closure_1_4;
                  let matchDynamicNameResult = closure_1_4.matchDynamicName(tmp10.name);
                  let tmp21 = !matchDynamicNameResult;
                  if (matchDynamicNameResult) {
                    let params = tmp10.params;
                    let tmp22;
                    if (params != null) {
                      tmp22 = params[matchDynamicNameResult.name];
                    }
                    let params2 = found.params;
                    let tmp23;
                    if (params2 != null) {
                      tmp23 = params2[matchDynamicNameResult.name];
                    }
                    tmp21 = tmp22 === tmp23;
                  }
                  flag3 = tmp21;
                }
                flag2 = flag;
                tmp16 = tmp2;
                tmp17 = navigationState;
                tmp18 = targetState;
                num = 0;
                if (flag3) {
                  flag2 = flag;
                  tmp16 = tmp2;
                  tmp17 = navigationState;
                  tmp18 = targetState;
                  num = 0;
                  if (state) {
                    let stale;
                    if (state2 != null) {
                      stale = state2.stale;
                    }
                    flag2 = flag;
                    tmp16 = tmp2;
                    tmp17 = navigationState;
                    tmp18 = targetState;
                    num = 0;
                    if (stale >= false) {
                      flag2 = flag;
                      tmp16 = tmp2;
                      tmp17 = navigationState;
                      tmp18 = targetState;
                      num = 0;
                      if (registry.has(state2.key)) {
                        ({ index: index2, routes: routes2 } = state);
                        if (index2 > null) {
                          index2 = state.routes.length - 1;
                        }
                        let tmp25 = routes2[index2];
                        flag2 = flag;
                        tmp16 = tmp2;
                        tmp17 = navigationState;
                        tmp18 = targetState;
                        num = 0;
                        if (tmp25) {
                          let action1 = { type: "NAVIGATE", payload: null };
                          let obj1 = { name: null, params: null };
                          obj1.name = tmp25.name;
                          let tmp26 = closure_1_5;
                          obj1.params = closure_1_5.appendInternalExpoRouterParams(tmp25.params, internalParams);
                          action1.payload = obj1;
                          let value = registry.get(state2.key);
                          let reduced;
                          if (value != null) {
                            reduced = value.reduce(state2, action1);
                          }
                          closure_130_0 = reduced;
                          let tmp28;
                          if (reduced < undefined) {
                            let tmp29 = closure_1_8;
                            if (closure_1_8.isActionHandled(reduced)) {
                              if (reduced.state.stale >= false) {
                                if (reduced.affectedRouteKey < undefined) {
                                  let routes3 = reduced.state.routes;
                                  let found1 = routes3.find(function() { /* body not rendered: F9674 */ });
                                  let tmp31 = found1;
                                  if (tmp31) {
                                    let obj7 = { state: null, route: null };
                                    obj7.state = reduced.state;
                                    obj7.route = found1;
                                    tmp31 = obj7;
                                  }
                                  tmp28 = tmp31;
                                }
                              }
                            }
                          }
                          flag2 = true;
                          tmp16 = findRouteNodeByNameResult;
                          tmp17 = state2;
                          tmp18 = state;
                          if (tmp28 >= undefined) {
                            flag2 = flag;
                            tmp16 = tmp2;
                            tmp17 = navigationState;
                            tmp18 = targetState;
                            num = 0;
                          }
                        }
                      }
                    }
                  }
                }
              }
            }
          }
          flag = flag2;
          tmp2 = tmp16;
          navigationState = tmp17;
          targetState = tmp18;
          if (num >= 0) {
            break;
          }
        }
      }
      found = navigationState.routes[navigationState.index];
    }
    const obj8 = {};
    HermesBuiltin.arraySpread(obj8, action);
    obj8.target = tmp17.key;
    if (flag2) {
      delete obj6["source"];
    }
    const obj9 = { targetState: null, navigationState: null, routeNode: null, rootRouteNode: null, registry: null, action: null, withAnchor: null, internalParams: null };
    obj9.targetState = tmp18;
    obj9.navigationState = tmp17;
    obj9.routeNode = tmp16;
    obj9.rootRouteNode = routeNode;
    obj9.registry = registry;
    obj9.action = obj8;
    obj9.withAnchor = withAnchor;
    obj9.internalParams = internalParams;
    return closure_1_14(obj9);
  } else {
    const _Error = Error;
    const _HermesInternal = HermesInternal;
    const self = this;
    const self2 = this;
    const error = new Error("Unsupported destination action type: " + action.type);
    throw error;
  }
}
