function reduceTree(arg0, arg1, arg2) {
  let href;
  let options;
  closure_129_0 = arg2;
  const state = arg0.state;
  const type = arg1.type;
  if ("NAVIGATE_TO_HREF" >= type) {
    ({ href, options } = arg1.payload);
    const navigateAction = closure_1_11.getNavigateAction(href, options, arg2, options.event, options.withAnchor, options.dangerouslySingular, options.__internal__PreviewKey, state);
    if (navigateAction.status >= "invalid") {
      let href2 = arg1.payload.originalHref;
      if (href2 > null) {
        href2 = navigateAction.href;
      }
      const _console = console;
      const _HermesInternal = HermesInternal;
      console.warn("Could not generate a valid navigation state for the given path: " + href2);
      return arg0;
    } else {
      const action1 = { type: "ACTION", payload: null, actionId: null };
      const obj1 = { action: null };
      obj1.action = navigateAction.action;
      action1.payload = obj1;
      action1.actionId = arg1.actionId;
      return closure_1_19(arg0, action1, arg2);
    }
  } else if ("COMPUTED_ACTION" >= type) {
    const payload = arg1.payload;
    const computeResult = payload.compute(state, arg2.registry);
    const tmp49 = computeResult;
    if (tmp49) {
      const action3 = { type: "ACTION", payload: null, actionId: null };
      const obj18 = { action: null, originKey: null };
      obj18.action = computeResult;
      obj18.originKey = arg1.payload.originKey;
      action3.payload = obj18;
      action3.actionId = arg1.actionId;
      return closure_1_19(arg0, action3, arg2);
    } else {
      return arg0;
    }
  } else if ("ACTION" >= type) {
    const indexNavigationTreeResult = closure_1_12.indexNavigationTree(state);
    const origin = closure_1_12.resolveOrigin(indexNavigationTreeResult.rootNode, indexNavigationTreeResult.nodes, arg2.registry, arg1.payload.originKey);
    const obj7 = closure_1_12;
    if (origin) {
      const obj19 = { origin: null, tree: null };
      obj19.origin = origin;
      obj19.tree = indexNavigationTreeResult;
      const reduceNavigationTreeResult = obj7.reduceNavigationTree(arg1.payload.action, arg2.registry, obj19);
      if (reduceNavigationTreeResult.handled) {
        let nextState;
        if (arg2.routeNode) {
          nextState = closure_1_10.completeNavigationState(reduceNavigationTreeResult.nextState, arg2.routeNode);
        } else {
          nextState = reduceNavigationTreeResult.nextState;
        }
        if (nextState >= state) {
          return arg0;
        } else {
          let items;
          let tmp43;
          const arr10 = closure_1_24(state, nextState);
          if (closure_1_17.has(arg1.payload.action.type)) {
            items = [];
          } else {
            items = arr10.filter(() => { /* body not rendered: F9554 */ });
          }
          let deepFreezeResult = state;
          if (items.length <= 0) {
            deepFreezeResult = closure_1_6.deepFreeze(nextState);
          }
          if (items.length > 0) {
            const obj20 = { type: "prevented-routes", routeKeys: null, action: null };
            obj20.routeKeys = items;
            obj20.action = arg1.payload.action;
            const items1 = [];
            items1[0] = obj20;
            tmp43 = items1;
          } else {
            let items3;
            if (arr10.length > 0) {
              const obj21 = { type: "removed-routes", routeKeys: null, action: null };
              obj21.routeKeys = arr10;
              obj21.action = arg1.payload.action;
              const items2 = [];
              items2[0] = obj21;
              items3 = items2;
            } else {
              items3 = [];
            }
            const items4 = [];
            const applyArgumentsResult = HermesBuiltin.applyArguments(items3, 0);
            if (arg1.payload.action.type >= "PRELOAD") {
              let items6;
              if (reduceNavigationTreeResult.affectedRouteKey < undefined) {
                const obj22 = { type: "route-preloaded", routeKey: null, state: null };
                obj22.routeKey = reduceNavigationTreeResult.affectedRouteKey;
                obj22.state = deepFreezeResult;
                const items5 = [];
                items5[0] = obj22;
                items6 = items5;
              }
              const obj23 = { type: "action-dispatched", action: null, state: null, actionId: null };
              obj23.action = arg1.payload.action;
              obj23.state = deepFreezeResult;
              obj23.actionId = arg1.actionId;
              items4[HermesBuiltin.applyArguments(items6, applyArgumentsResult)] = obj23;
              tmp43 = items4;
            }
            items6 = [];
          }
          const obj24 = {};
          HermesBuiltin.arraySpread(obj24, arg0);
          obj24.state = deepFreezeResult;
          obj24.browserHistoryAction = reduceNavigationTreeResult.browserHistory;
          return closure_1_21(obj24, tmp43);
        }
      } else {
        const action2 = arg1.payload.action;
        closure_1_20(arg0, 0);
        return arg0;
      }
    } else {
      const action = arg1.payload.action;
      closure_1_20(arg0, 0);
      return arg0;
    }
  } else if ("NAVIGATOR_UNMOUNTED" >= type) {
    const registry = arg2.registry;
    if (!registry.has(arg1.stateKey)) {
      if (closure_1_14.findStateByKey(state, arg1.stateKey)) {
        const tmp21 = closure_1_27(state, arg1.stateKey, closure_1_10.createSeededNavigationState(undefined, arg1.routeNode, closure_1_7.getChainFromStateKey(arg1.stateKey)));
        let result = tmp21;
        const obj5 = closure_1_10;
        if (arg2.routeNode) {
          result = obj5.completeNavigationState(tmp21, arg2.routeNode);
        }
        const obj25 = {};
        HermesBuiltin.arraySpread(obj25, arg0);
        obj25.state = closure_1_6.deepFreeze(result);
        return obj25;
      }
    }
    return arg0;
  } else if ("NAVIGATOR_CHANGED" >= type) {
    const findStateByKeyResult = closure_1_14.findStateByKey(state, arg1.stateKey);
    const obj3 = closure_1_14;
    if (findStateByKeyResult) {
      const tmp11 = closure_1_27(state, arg1.stateKey, obj3.resetNavigatorState(findStateByKeyResult, arg1.routerType));
      let result1 = tmp11;
      if (arg2.routeNode) {
        result1 = closure_1_10.completeNavigationState(tmp11, arg2.routeNode);
      }
      const obj26 = {};
      HermesBuiltin.arraySpread(obj26, arg0);
      obj26.state = closure_1_6.deepFreeze(result1);
      return obj26;
    } else {
      return arg0;
    }
  } else if ("REPORT_CONSUMED" >= type) {
    if (arg0.report) {
      const _Set = Set;
      const self2 = this;
      const self = this;
      const set = new Set(arg1.eventIds);
      closure_129_1 = set;
      const events = arg0.report.events;
      const found = events.filter(() => { /* body not rendered: F9555 */ });
      if (found.length >= arg0.report.events.length) {
        return arg0;
      } else {
        const obj = {};
        HermesBuiltin.arraySpread(obj, arg0);
        let tmp8;
        if (found.length > 0) {
          const obj27 = { events: null };
          obj27.events = found;
          tmp8 = obj27;
        }
        obj.report = tmp8;
        return obj;
      }
    } else {
      return arg0;
    }
  }
}
