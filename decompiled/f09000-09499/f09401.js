function getStateForAction(arg0, arg1, arg2) {
  let affectedRouteKey2;
  let concat;
  let state;
  closure_129_0 = arg1;
  const ensureStateTypeResult = closure_2_4.ensureStateType(arg0, "stack");
  if (arg1.target) {
    if (arg1.target < ensureStateTypeResult.key) {
      return closure_2_1.RouterActionHandling.Unhandled;
    }
  }
  let tmp3 = arg1.type === "PUSH";
  if (!tmp3) {
    tmp3 = arg1.type === "NAVIGATE";
  }
  if (!tmp3) {
    tmp3 = arg1.type === "POP";
  }
  if (!tmp3) {
    tmp3 = arg1.type === "POP_TO_TOP";
  }
  if (!tmp3) {
    tmp3 = arg1.type === "REPLACE";
  }
  if (!tmp3) {
    tmp3 = arg1.type === "PRELOAD";
  }
  if (tmp3) {
    let singular;
    if (arg1.payload) {
      if ("singular" in arg1.payload) {
        singular = arg1.payload.singular;
      }
    }
    const type = arg1.type;
    if ("PUSH" < type) {
      if ("NAVIGATE" < type) {
        if ("PRELOAD" >= type) {
          const routeNames = ensureStateTypeResult.routeNames;
          if (routeNames.includes(arg1.payload.name)) {
            const stateForAction = closure_1_0.getStateForAction(ensureStateTypeResult, arg1, arg2);
            if (closure_2_6.isActionHandled(stateForAction)) {
              let state1;
              const affectedRouteKey = stateForAction.affectedRouteKey;
              closure_129_4 = affectedRouteKey;
              const routes = stateForAction.state.routes;
              const findIndexResult = routes.findIndex(() => { /* body not rendered: F10794 */ });
              if (typeof closure_2_9 !== "function") {
                const merged = Object.assign();
              }
              let params1;
              if (arg1.payload) {
                if ("params" in arg1.payload) {
                  if (typeof arg1.payload.params === "object") {
                    params1 = arg1.payload.params;
                  }
                }
              }
              const getInternalExpoRouterParams = closure_2_0.getInternalExpoRouterParams;
              const tmp13 = closure_2_0;
              const tmp15 = getInternalExpoRouterParams(params1)[tmp13.INTERNAL_EXPO_ROUTER_ZOOM_TRANSITION_SOURCE_ID_PARAM_NAME];
              let tmp16;
              if (tmp15) {
                if (typeof tmp15 === "string") {
                  tmp16 = tmp15;
                }
              }
              const routes2 = stateForAction.state.routes;
              let toSplicedResult1 = routes2;
              if (findIndexResult > ensureStateTypeResult.index + 1) {
                const tmp17 = routes2[findIndexResult];
                const toSplicedResult = routes2.toSpliced(findIndexResult, 1);
                toSplicedResult1 = toSplicedResult.toSpliced(ensureStateTypeResult.index + 1, 0, tmp17);
              }
              let mapped = toSplicedResult1;
              if (tmp16) {
                mapped = toSplicedResult1.map(function() { /* body not rendered: F10795 */ });
              }
              const obj1 = {};
              HermesBuiltin.arraySpread(obj1, stateForAction);
              if (mapped >= stateForAction.state.routes) {
                state1 = stateForAction.state;
              } else {
                state1 = {};
                HermesBuiltin.arraySpread(state1, stateForAction.state);
                state1.routes = mapped;
              }
              obj1.state = state1;
              obj1.affectedRouteKey = affectedRouteKey;
              return obj1;
            } else {
              return stateForAction;
            }
          } else {
            return closure_2_1.RouterActionHandling.Unhandled;
          }
        } else {
          return closure_1_0.getStateForAction(ensureStateTypeResult, arg1, arg2);
        }
      }
    }
    const routeNames2 = ensureStateTypeResult.routeNames;
    if (routeNames2.includes(arg1.payload.name)) {
      let stateForAction1;
      let tmp25;
      if ("payload" in arg1) {
        if (arg1.payload) {
          if ("name" in arg1.payload) {
            if (typeof arg1.payload.name === "string") {
              let fn;
              const name = arg1.payload.name;
              closure_130_0 = singular;
              closure_130_1 = name;
              if (typeof singular === "function") {
                fn = function() { /* body not rendered: F9398 */ };
              } else if (singular >= true) {
                fn = function() { /* body not rendered: F9399 */ };
              }
              if (!fn) {
                fn = arg2.routeGetIdList[name];
              }
              tmp25 = fn;
            }
          }
        }
      }
      let tmp25Result;
      if (tmp25 != null) {
        const obj26 = { params: null };
        obj26.params = arg1.payload.params;
        tmp25Result = tmp25(obj26);
      }
      const routes1 = ensureStateTypeResult.routes;
      const substr = routes1.slice(0, ensureStateTypeResult.index + 1);
      const routes3 = ensureStateTypeResult.routes;
      const substr1 = routes3.slice(ensureStateTypeResult.index + 1);
      if (typeof closure_2_8 !== "function") {
        const merged1 = Object.assign();
      }
      const payload = arg1.payload;
      let prop;
      if (payload) {
        if ("__internal__PreviewKey" in payload) {
          if (typeof payload.__internal__PreviewKey === "string") {
            prop = payload.__internal__PreviewKey;
          }
        }
      }
      closure_129_1 = prop;
      const found = substr1.find(function() { /* body not rendered: F10791 */ });
      let tmp32 = arg1.type === "NAVIGATE" && !found && tmp25Result === undefined && tmp31.name === arg1.payload.name;
      if (tmp32) {
        const obj27 = { params: null };
        obj27.params = substr[ensureStateTypeResult.index].params;
        const obj28 = { params: null };
        obj28.params = arg1.payload.params;
        const singularId = closure_2_7.getSingularId(tmp31.name, obj27);
        tmp32 = singularId !== closure_2_7.getSingularId(arg1.payload.name, obj28);
      }
      const obj29 = {};
      HermesBuiltin.arraySpread(obj29, arg2.routeGetIdList);
      if (tmp25) {
        obj29[arg1.payload.name] = tmp25;
      }
      if (found) {
        const obj30 = {};
        const attachRouteState2 = closure_2_3.attachRouteState;
        HermesBuiltin.arraySpread(obj30, found);
        let path1;
        if (arg1.type >= "NAVIGATE") {
          path1 = arg1.payload.path;
        }
        if (path1 > null) {
          path1 = found.path;
        }
        obj30.path = path1;
        if (arg1.type >= "NAVIGATE") {
          let params2;
          if (arg1.payload.merge) {
            params2 = found.params;
          }
          const obj31 = {};
          HermesBuiltin.arraySpread(obj31, params2);
          HermesBuiltin.arraySpread(obj31, arg1.payload.params);
          obj31[closure_2_0.INTERNAL_EXPO_ROUTER_IS_PREVIEW_NAVIGATION_PARAM_NAME] = true;
          obj30.params = obj31;
          const attachRouteState2Result = attachRouteState2(obj30, arg1);
          const obj32 = { state: null, affectedRouteKey: null };
          const obj33 = {};
          HermesBuiltin.arraySpread(obj33, ensureStateTypeResult);
          ({ length: obj18.index, concat } = substr);
          obj33.routes = concat(attachRouteState2Result, substr1.filter(function() { /* body not rendered: F10792 */ }));
          obj32.state = obj33;
          obj32.affectedRouteKey = attachRouteState2Result.key;
          stateForAction1 = obj32;
        }
        params2 = {};
      } else if (tmp32) {
        let params;
        const routeKeyMinter = closure_2_5.createRouteKeyMinter(ensureStateTypeResult);
        if (arg1.payload.merge) {
          const obj34 = {};
          HermesBuiltin.arraySpread(obj34, substr[ensureStateTypeResult.index].params);
          HermesBuiltin.arraySpread(obj34, arg1.payload.params);
          params = obj34;
        } else {
          params = arg1.payload.params;
        }
        const obj35 = { key: null, name: null, path: null, params: null };
        const attachRouteState = closure_2_3.attachRouteState;
        obj35.key = routeKeyMinter.mint(arg1.payload.name);
        obj35.name = substr[ensureStateTypeResult.index].name;
        let path = arg1.payload.path;
        if (path > null) {
          path = tmp31.path;
        }
        obj35.path = path;
        obj35.params = params;
        const attachRouteStateResult = attachRouteState(obj35, arg1);
        const obj36 = { state: null, affectedRouteKey: null, browserHistory: null };
        const obj37 = {};
        HermesBuiltin.arraySpread(obj37, ensureStateTypeResult);
        obj37.routeKeySeq = routeKeyMinter.routeKeySeq;
        obj37.index = substr.length;
        obj37.routes = substr.concat(attachRouteStateResult, substr1);
        obj36.state = obj37;
        obj36.affectedRouteKey = attachRouteStateResult.key;
        obj36.browserHistory = { type: "push" };
        stateForAction1 = obj36;
      } else {
        const obj38 = {};
        const getStateForAction = closure_1_0.getStateForAction;
        HermesBuiltin.arraySpread(obj38, arg2);
        obj38.routeGetIdList = obj29;
        stateForAction1 = getStateForAction(ensureStateTypeResult, arg1, obj38);
      }
      if (closure_2_6.isActionHandled(stateForAction1)) {
        ({ affectedRouteKey: affectedRouteKey2, state } = stateForAction1);
        closure_129_2 = state;
        if (singular) {
          closure_131_0 = tmp25;
          let tmp85 = state;
          if (tmp85) {
            tmp85 = state;
            if (state.routes) {
              let index = state.index;
              if (index > null) {
                index = state.routes.length - 1;
              }
              closure_131_1 = index;
              const routes4 = state.routes;
              const substr2 = routes4.slice(0, index + 1);
              const routes5 = state.routes;
              const substr3 = routes5.slice(index + 1);
              closure_131_2 = substr2[index].name;
              let tmp25Result1;
              if (tmp25 != null) {
                const obj39 = { params: null };
                obj39.params = substr2[index].params;
                tmp25Result1 = tmp25(obj39);
              }
              closure_131_3 = tmp25Result1;
              tmp85 = state;
              if (tmp25Result1) {
                const found1 = substr2.filter(function() { /* body not rendered: F9400 */ });
                const obj40 = {};
                HermesBuiltin.arraySpread(obj40, state);
                obj40.index = found1.length - 1;
                const items = [];
                HermesBuiltin.applyArguments(substr3, HermesBuiltin.applyArguments(found1, 0));
                obj40.routes = items;
                tmp85 = obj40;
              }
            }
          }
          const obj41 = {};
          HermesBuiltin.arraySpread(obj41, stateForAction1);
          obj41.state = tmp85;
          obj41.browserHistory = closure_2_2.getStackBrowserHistoryAction(ensureStateTypeResult, tmp85, arg1);
          return obj41;
        } else {
          if (typeof closure_2_9 !== "function") {
            const merged2 = Object.assign();
          }
          let params3;
          if (arg1.payload) {
            if ("params" in arg1.payload) {
              if (typeof arg1.payload.params === "object") {
                params3 = arg1.payload.params;
              }
            }
          }
          const tmp70 = closure_2_0;
          const getInternalExpoRouterParams2 = closure_2_0.getInternalExpoRouterParams;
          const tmp71 = getInternalExpoRouterParams2(params3)[tmp70.INTERNAL_EXPO_ROUTER_ZOOM_TRANSITION_SOURCE_ID_PARAM_NAME];
          let tmp72;
          if (tmp71) {
            if (typeof tmp71 === "string") {
              tmp72 = tmp71;
            }
          }
          if (tmp72) {
            const obj42 = {};
            HermesBuiltin.arraySpread(obj42, state.routes[state.index]);
            const obj43 = {};
            HermesBuiltin.arraySpread(obj43, state.routes[state.index].params);
            obj43[tmp70.INTERNAL_EXPO_ROUTER_ZOOM_TRANSITION_SCREEN_ID_PARAM_NAME] = affectedRouteKey2;
            obj42.params = obj43;
            closure_129_3 = obj42;
            const obj44 = {};
            HermesBuiltin.arraySpread(obj44, stateForAction1);
            const obj45 = {};
            HermesBuiltin.arraySpread(obj45, state);
            const routes6 = state.routes;
            obj45.routes = routes6.map(() => { /* body not rendered: F10793 */ });
            obj44.state = obj45;
            obj44.affectedRouteKey = affectedRouteKey2;
            return obj44;
          } else {
            return stateForAction1;
          }
        }
      } else {
        return stateForAction1;
      }
    } else {
      return closure_2_1.RouterActionHandling.Unhandled;
    }
  } else {
    return closure_1_0.getStateForAction(ensureStateTypeResult, arg1, arg2);
  }
}
