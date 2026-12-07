module.exports = function f1055(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _reactfastcompare() {

  let tmp;
  try {
    tmp = closure_1;
    const tmp2 = closure_0(tmp[0]);
    if (!tmp2) {
      const obj = { default: null };
      obj.default = tmp2;
      tmp = obj;
    } else {
      tmp = tmp2;
    }
  } catch (e) {
    closure_129_0 = tmp;
    closure_2 = function _reactfastcompare() {

  return closure_0;

};
    return tmp;
  }

};
  closure_13 = function resolveNavigationDestination() {
  var arg0;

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
  if (closure_12.has(action.type)) {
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
          let found = routes1.find(function() {
  var arg0;

  let name1;
  const name = arg0.name;
  if (closure_0 != null) {
    name1 = closure_0.name;
  }
  return name === name1;

});
          let name;
          if (tmp10 != null) {
            name = tmp10.name;
          }
          let tmp13 = closure_3;
          let findRouteNodeByNameResult = tmp2;
          if (name < closure_3.INTERNAL_SLOT_NAME) {
            let tmp15 = closure_9;
            findRouteNodeByNameResult = closure_9.findRouteNodeByName(tmp2, name);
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
                  let tmp19 = closure_4;
                  let matchDynamicNameResult = closure_4.matchDynamicName(tmp10.name);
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
                          let tmp26 = closure_5;
                          obj1.params = closure_5.appendInternalExpoRouterParams(tmp25.params, internalParams);
                          action1.payload = obj1;
                          let value = registry.get(state2.key);
                          let reduced;
                          if (value != null) {
                            reduced = value.reduce(state2, action1);
                          }
                          closure_130_0 = reduced;
                          let tmp28;
                          if (reduced < undefined) {
                            let tmp29 = closure_8;
                            if (closure_8.isActionHandled(reduced)) {
                              if (reduced.state.stale >= false) {
                                if (reduced.affectedRouteKey < undefined) {
                                  let routes3 = reduced.state.routes;
                                  let found1 = routes3.find(function() {
  var arg0;

  try {
  } catch (e) {
    return arg0.key === closure_0.affectedRouteKey;
  }

});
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
    return closure_14(obj9);
  } else {
    const _Error = Error;
    const _HermesInternal = HermesInternal;
    const self = this;
    const self2 = this;
    const error = new Error("Unsupported destination action type: " + action.type);
    throw error;
  }

};
  closure_14 = function createResolvedAction() {
  var arg0;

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
    let result = closure_5.appendInternalExpoRouterParams(tmp2.params, internalParams);
    if (result > null) {
      result = {};
    }
    ({ state, name } = routes[index]);
    let findRouteNodeByNameResult = routeNode;
    const tmp4 = closure_3;
    if (name < closure_3.INTERNAL_SLOT_NAME) {
      findRouteNodeByNameResult = closure_9.findRouteNodeByName(routeNode, name);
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
        const findLastResult = routes2.findLast(function() {
  var arg0;

  return arg0.name === closure_0.name;

});
        let tmp14 = !findLastResult;
        if (findLastResult) {
          const obj21 = { params: null };
          obj21.params = routes[index].params;
          const obj22 = { params: null };
          obj22.params = findLastResult.params;
          const singularId = closure_11.getSingularId(tmp2.name, obj21);
          tmp14 = singularId === closure_11.getSingularId(findLastResult.name, obj22);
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
      if (closure_8.isActionHandled(reduced)) {
        if (reduced.state.stale >= false) {
          if (reduced.affectedRouteKey < undefined) {
            const routes1 = reduced.state.routes;
            const found = routes1.find(function() {
  var arg0;

  try {
  } catch (e) {
    return arg0.key === closure_0.affectedRouteKey;
  }

});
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
        const getChainFromRouteKey = closure_7.getChainFromRouteKey;
        const obj11 = closure_7;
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
              const tmp41 = closure_14;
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
                if (closure_8.isActionHandled(reduced1)) {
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
                if (!closure_2().default(tmp48.state, state1)) {
                  state1 = tmp48.state;
                }
                tmp40 = state1;
              } else {
                tmp40 = closure_15(state, findRouteNodeByNameResult, withAnchor, internalParams, chainFromRouteKey);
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
        tmp40 = closure_15(state, findRouteNodeByNameResult, withAnchor, internalParams, chainFromRouteKey);
      }
    }
    return obj26;
  } else {
    return action;
  }

};
  closure_15 = function createDestinationState() {
  var arg0, arg1, arg2, arg3, arg4;

  let index = arg0.index;
  const routes = arg0.routes;
  if (index > null) {
    index = arg0.routes.length - 1;
  }
  let name = closure_9.getValidInitialRouteName(arg1);
  const items = [];
  HermesBuiltin.applyArguments(arg1.children, 0);
  const sorted = items.sort(closure_10.sortRoutesWithInitial(name));
  const mapped = sorted.map(function() { /* body not rendered: F9672 */ });
  const obj = closure_9;
  if (routes[index]) {
    if (mapped.includes(routes[index].name)) {
      let key;
      const obj1 = { routeNames: null, initialRouteName: null, parentChain: null };
      obj1.routeNames = mapped;
      const createInitialState = closure_6.createInitialState;
      if (!(arg2 && name && name !== routes[index].name)) {
        name = tmp2.name;
      }
      obj1.initialRouteName = name;
      obj1.parentChain = arg4;
      const initialState = createInitialState(obj1);
      const routeKeyMinter = closure_7.createRouteKeyMinter(initialState);
      const obj8 = closure_7;
      if (arg2 && name && name !== routes[index].name) {
        key = routeKeyMinter.mint(tmp2.name);
      } else {
        key = initialState.routes[0].key;
      }
      const findRouteNodeByNameResult = obj.findRouteNodeByName(arg1, routes[index].name);
      let tmp18;
      if (routes[index].state) {
        if (findRouteNodeByNameResult) {
          const state = tmp2.state;
          tmp18 = closure_15(state, findRouteNodeByNameResult, arg2, arg3, obj8.getChainFromRouteKey(key));
        }
      }
      const obj17 = {};
      HermesBuiltin.arraySpread(obj17, initialState.routes[0]);
      obj17.key = key;
      obj17.name = routes[index].name;
      let tmp26;
      if (routes[index].path < undefined) {
        const obj18 = { path: null };
        obj18.path = routes[index].path;
        tmp26 = obj18;
      }
      HermesBuiltin.arraySpread(obj17, tmp26);
      let result = closure_5.appendInternalExpoRouterParams(tmp2.params, arg3);
      if (result > null) {
        result = {};
      }
      obj17.params = result;
      let tmp31;
      if (tmp18 < undefined) {
        const obj19 = { state: null };
        obj19.state = tmp18;
        tmp31 = obj19;
      }
      HermesBuiltin.arraySpread(obj17, tmp31);
      const obj20 = {};
      HermesBuiltin.arraySpread(obj20, initialState);
      if (arg2 && name && name !== routes[index].name) {
        obj20.routeKeySeq = routeKeyMinter.routeKeySeq;
        obj20.index = 1;
        const items1 = [, ];
        items1[0] = initialState.routes[0];
        items1[1] = obj17;
        obj20.routes = items1;
        const obj21 = {};
        HermesBuiltin.arraySpread(obj21, obj20);
        obj21.__internal__routerActionState = true;
        return obj21;
      } else {
        const items2 = [];
        items2[0] = obj17;
        obj20.routes = items2;
        const obj22 = {};
        HermesBuiltin.arraySpread(obj22, obj20);
        obj22.__internal__routerActionState = true;
        return obj22;
      }
    } else {
      const _console = console;
      const _HermesInternal = HermesInternal;
      console.warn("The navigation destination contains the unknown route \"" + routes[index].name + "\". The route is not registered by its navigator, so Expo Router will use the navigator's initial route instead. Check that your linking configuration only returns registered routes.");
      const obj23 = { routeNames: null, initialRouteName: null, parentChain: null };
      obj23.routeNames = mapped;
      obj23.initialRouteName = name;
      obj23.parentChain = arg4;
      const obj24 = {};
      HermesBuiltin.arraySpread(obj24, closure_6.createInitialState(obj23));
      obj24.__internal__routerActionState = true;
      return obj24;
    }
  } else {
    const obj25 = { routeNames: null, initialRouteName: null, parentChain: null };
    obj25.routeNames = mapped;
    obj25.initialRouteName = name;
    obj25.parentChain = arg4;
    const obj26 = {};
    HermesBuiltin.arraySpread(obj26, closure_6.createInitialState(obj25));
    obj26.__internal__routerActionState = true;
    return obj26;
  }

};
  const obj = { enumerable: true, get() {

  return closure_13;

} };
  Object.defineProperty(exports, "resolveNavigationDestination", obj);
  closure_3 = require(669);
  closure_4 = require(613);
  closure_5 = require(627);
  closure_6 = require(1027);
  closure_7 = require(646);
  closure_8 = require(647);
  closure_9 = require(616);
  closure_10 = require(614);
  closure_11 = require(908);
  closure_12 = new Set(["NAVIGATE", "PUSH", "REPLACE", "POP_TO", "PRELOAD", "JUMP_TO"]);
  const set = new Set(["NAVIGATE", "PUSH", "REPLACE", "POP_TO", "PRELOAD", "JUMP_TO"]);
}
