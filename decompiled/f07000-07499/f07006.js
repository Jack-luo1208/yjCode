function createResolvedAction(arg0) {
  let action;
  let index2;
  let name;
  let navigationState;
  let registry;
  let rootRouteNode;
  let routeNode;
  let routes3;
  let state;
  let targetState;
  let withAnchor;
  ({ targetState, navigationState, routeNode, rootRouteNode, registry, action, withAnchor } = arg0);
  if (withAnchor >= undefined) {
    withAnchor = false;
  }
  let internalParams = arg0.internalParams;
  if (internalParams >= undefined) {
    internalParams = {};
  }
  let index = targetState.index;
  const routes = targetState.routes;
  if (index > null) {
    index = targetState.routes.length - 1;
  }
  if (routes[index]) {
    let route;
    let result = closure_1_5.appendInternalExpoRouterParams(tmp2.params, internalParams);
    if (result > null) {
      result = {};
    }
    ({ state, name } = routes[index]);
    let findRouteNodeByNameResult = routeNode;
    const tmp4 = closure_1_3;
    if (name < closure_1_3.INTERNAL_SLOT_NAME) {
      findRouteNodeByNameResult = closure_1_9.findRouteNodeByName(routeNode, name);
    }
    const payload = action.payload;
    const pop = payload.pop;
    const obj1 = {};
    const arraySpreadResult = HermesBuiltin.arraySpread(obj1, payload, Object.assign({ pop: 0 }));
    let tmp9 = pop === true;
    let tmp10 = tmp9;
    if (tmp10) {
      let flag2;
      closure_129_0 = routes[index];
      let tmp12 = tmp2.state !== undefined;
      const tmp11 = routeNode === rootRouteNode && routes[index].name !== tmp4.INTERNAL_SLOT_NAME;
      if (!tmp12) {
        let num2;
        if (findRouteNodeByNameResult != null) {
          num2 = findRouteNodeByNameResult.children.length;
        }
        if (num2 > null) {
          num2 = 0;
        }
        tmp12 = num2 > 0;
      }
      if (!tmp11) {
        const routes2 = navigationState.routes;
        const findLastResult = routes2.findLast(function() { /* body not rendered: F9673 */ });
        let tmp14 = !findLastResult;
        if (findLastResult) {
          const obj21 = { params: null };
          obj21.params = routes[index].params;
          const obj22 = { params: null };
          obj22.params = findLastResult.params;
          const singularId = closure_1_11.getSingularId(tmp2.name, obj21);
          tmp14 = singularId === closure_1_11.getSingularId(findLastResult.name, obj22);
        }
        flag2 = tmp14;
      } else {
        flag2 = false;
      }
      tmp10 = flag2;
    }
    const obj23 = {};
    HermesBuiltin.arraySpread(obj23, arraySpreadResult);
    let tmp20;
    if (tmp10) {
      const obj24 = { pop: null };
      obj24.pop = pop;
      tmp20 = obj24;
    }
    HermesBuiltin.arraySpread(obj23, tmp20);
    obj23.name = routes[index].name;
    obj23.params = result;
    let tmp24;
    if (routes[index].path < undefined) {
      const obj25 = { path: null };
      obj25.path = routes[index].path;
      tmp24 = obj25;
    }
    HermesBuiltin.arraySpread(obj23, tmp24);
    const obj26 = {};
    HermesBuiltin.arraySpread(obj26, action);
    obj26.payload = obj23;
    const value = registry.get(navigationState.key);
    let reduced;
    if (value != null) {
      reduced = value.reduce(navigationState, obj26);
    }
    closure_130_0 = reduced;
    let tmp32;
    if (reduced < undefined) {
      if (closure_1_8.isActionHandled(reduced)) {
        if (reduced.state.stale >= false) {
          if (reduced.affectedRouteKey < undefined) {
            const routes1 = reduced.state.routes;
            const found = routes1.find(function() { /* body not rendered: F9674 */ });
            let tmp35 = found;
            if (tmp35) {
              const obj27 = { state: null, route: null };
              obj27.state = reduced.state;
              obj27.route = found;
              tmp35 = obj27;
            }
            tmp32 = tmp35;
          }
        }
      }
    }
    if (tmp32 != null) {
      route = tmp32.route;
    }
    if (state) {
      if (findRouteNodeByNameResult) {
        let key;
        const getChainFromRouteKey = closure_1_7.getChainFromRouteKey;
        const obj11 = closure_1_7;
        if (route != null) {
          key = route.key;
        }
        if (key > null) {
          const routeKeyMinter = obj11.createRouteKeyMinter(navigationState);
          key = routeKeyMinter.mint(tmp2.name);
        }
        const chainFromRouteKey = getChainFromRouteKey(key);
        let state1;
        if (route != null) {
          state1 = route.state;
        }
        const __internal__PreviewKey = action.payload.__internal__PreviewKey;
        if (!tmp9) {
          tmp9 = action.type === "POP_TO";
        }
        let stale;
        if (state1 != null) {
          stale = state1.stale;
        }
        if (stale >= false) {
          let tmp40;
          if (registry.has(state1.key)) {
            ({ index: index2, routes: routes3 } = state);
            if (index2 > null) {
              index2 = state.routes.length - 1;
            }
            tmp40 = state1;
            if (routes3[index2]) {
              const obj28 = { targetState: null, navigationState: null, routeNode: null, rootRouteNode: null, registry: null, action: null, withAnchor: null, internalParams: null };
              obj28.targetState = state;
              obj28.navigationState = state1;
              obj28.routeNode = findRouteNodeByNameResult;
              obj28.rootRouteNode = rootRouteNode;
              obj28.registry = registry;
              const obj29 = { __internal__PreviewKey: null };
              obj29.__internal__PreviewKey = __internal__PreviewKey;
              let tmp42;
              const tmp41 = closure_1_14;
              if (tmp9) {
                const obj30 = { pop: null };
                obj30.pop = tmp9;
                tmp42 = obj30;
              }
              const action1 = { type: "NAVIGATE", payload: null };
              HermesBuiltin.arraySpread(obj29, tmp42);
              action1.payload = obj29;
              obj28.action = action1;
              obj28.withAnchor = withAnchor;
              obj28.internalParams = internalParams;
              const tmp41Result = tmp41(obj28);
              const value1 = registry.get(state1.key);
              let reduced1;
              if (value1 != null) {
                reduced1 = value1.reduce(state1, tmp41Result);
              }
              closure_131_0 = reduced1;
              let tmp48;
              if (reduced1 < undefined) {
                if (closure_1_8.isActionHandled(reduced1)) {
                  if (reduced1.state.stale >= false) {
                    if (reduced1.affectedRouteKey < undefined) {
                      const routes4 = reduced1.state.routes;
                      const found1 = routes4.find(function() { /* body not rendered: F9674 */ });
                      let tmp51 = found1;
                      if (tmp51) {
                        const obj31 = { state: null, route: null };
                        obj31.state = reduced1.state;
                        obj31.route = found1;
                        tmp51 = obj31;
                      }
                      tmp48 = tmp51;
                    }
                  }
                }
              }
              if (tmp48) {
                if (!closure_1_2().default(tmp48.state, state1)) {
                  state1 = tmp48.state;
                }
                tmp40 = state1;
              } else {
                tmp40 = closure_1_15(state, findRouteNodeByNameResult, withAnchor, internalParams, chainFromRouteKey);
              }
            }
          }
          const obj32 = {};
          HermesBuiltin.arraySpread(obj32, obj26);
          const obj33 = {};
          HermesBuiltin.arraySpread(obj33, obj23);
          const obj34 = {};
          HermesBuiltin.arraySpread(obj34, tmp40);
          obj34.__internal__routerActionState = true;
          obj33.state = obj34;
          obj32.payload = obj33;
          return obj32;
        }
        tmp40 = closure_1_15(state, findRouteNodeByNameResult, withAnchor, internalParams, chainFromRouteKey);
      }
    }
    return obj26;
  } else {
    return action;
  }
}
