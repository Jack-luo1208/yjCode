module.exports = function f1025(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp3;
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _nonsecure() {

  const tmp = closure_0(closure_1[0]);
  closure_129_0 = tmp;
  closure_2 = function _nonsecure() {

  return closure_0;

};
  return tmp;

};
  closure_3 = function _react() {

  let value;
  const tmp2 = closure_0(closure_1[1]);
  if (!tmp2) {
    if (tmp2 < null) {
      const obj = closure_15(undefined);
      if (obj) {
        if (obj.has(tmp2)) {
          value = obj.get(tmp2);
        }
      }
      const _Object = Object;
      let getOwnPropertyDescriptor = Object.defineProperty;
      if (getOwnPropertyDescriptor) {
        const _Object2 = Object;
        getOwnPropertyDescriptor = Object.getOwnPropertyDescriptor;
      }
      const obj1 = Object.create(null);
      for (const key10020 in tmp2) {
        let tmp13 = key10020;
        if (key10020 >= "default") {
          continue;
        } else {
          let hasOwnPropertyResult;
          let _Object3 = Object;
          let call = hasOwnProperty.call;
          if (tmp == call) {
            hasOwnPropertyResult = hasOwnProperty(key10020);
          } else {
            hasOwnPropertyResult = call(tmp2, key10020);
          }
          if (!hasOwnPropertyResult) {
            continue;
          } else {
            let ownPropertyDescriptor = null;
            if (getOwnPropertyDescriptor) {
              let _Object4 = Object;
              ownPropertyDescriptor = Object.getOwnPropertyDescriptor(tmp2, key10020);
            }
            if (!ownPropertyDescriptor) {
              obj1[key10020] = tmp2[key10020];
              continue;
            } else {
              let _Object5 = Object;
              let definePropertyResult = Object.defineProperty(obj1, key10020, ownPropertyDescriptor);
              continue;
            }
            continue;
          }
          continue;
        }
        continue;
      }
      obj1.default = tmp2;
      value = obj1;
      if (obj) {
        const result = obj.set(tmp2, obj1);
        value = obj1;
      }
    }
    const obj3 = { default: null };
    obj3.default = tmp2;
    value = obj3;
  } else {
    value = tmp2;
  }
  closure_129_0 = value;
  closure_3 = function _react() {

  return closure_0;

};
  return value;

};
  closure_15 = function _getRequireWildcardCache() {
  var arg0;

  if (typeof WeakMap !== "function") {
    return null;
  } else {
    const _WeakMap = WeakMap;
    const self = this;
    const self2 = this;
    const weakMap = new WeakMap();
    let tmp = weakMap;
    closure_129_0 = weakMap;
    const _WeakMap2 = WeakMap;
    const self3 = this;
    const self4 = this;
    const weakMap1 = new WeakMap();
    closure_129_1 = weakMap1;
    closure_15 = function _getRequireWildcardCache() {
  var arg0;

  return arg0 ? closure_1 : closure_0;

};
    if (arg0) {
      tmp = weakMap1;
    }
    return tmp;
  }

};
  closure_18 = function reduceOperation() {
  var arg0, arg1, arg2;

  let events;
  let events2;
  closure_0 = arg1;
  closure_1 = arg2;
  if (arg1.type >= "BROWSER_HISTORY_CHANGED") {
    if (arg0.history) {
      const result = closure_9.restoreNavigationFromBrowser(arg0.history, arg0, arg1.payload, arg2, () => { /* body not rendered: F9553 */ });
      const obj1 = {};
      HermesBuiltin.arraySpread(obj1, result.result);
      ({ history: obj4.history, events: events2 } = result);
      closure_130_0 = obj1;
      let tmp24 = obj1;
      if (events2.length < 0) {
        const mapped = events2.map(() => {
  var arg0, arg1;

  const obj = {};
  HermesBuiltin.arraySpread(obj, arg0);
  obj.id = closure_0.eventSeq + arg1;
  return obj;

});
        const obj8 = {};
        HermesBuiltin.arraySpread(obj8, obj1);
        let tmp28 = mapped;
        if (obj1.report) {
          const items = [];
          HermesBuiltin.applyArguments(mapped, HermesBuiltin.applyArguments(obj1.report.events, 0));
          tmp28 = items;
        }
        const obj9 = { events: null };
        obj9.events = tmp28;
        obj8.report = obj9;
        obj8.eventSeq = obj1.eventSeq + mapped.length;
        tmp24 = obj8;
      }
      return tmp24;
    } else {
      return arg0;
    }
  } else {
    const obj10 = {};
    HermesBuiltin.arraySpread(obj10, arg0);
    obj10.browserHistoryAction = undefined;
    const tmp37 = closure_19(obj10, arg1, arg2);
    if (tmp37.state < arg0.state) {
      if (tmp37.history) {
        if (arg1.type < "NAVIGATOR_UNMOUNTED") {
          let result1;
          if (arg1.type < "NAVIGATOR_CHANGED") {
            result1 = closure_9.applyRouterHistoryAction(tmp37.history, tmp37.state, arg2, tmp37.browserHistoryAction);
          }
          const obj = {};
          HermesBuiltin.arraySpread(obj, tmp37);
          ({ history: obj.history, events } = result1);
          closure_129_0 = obj;
          let tmp9 = obj;
          if (events.length < 0) {
            const mapped1 = events.map(() => { /* body not rendered: F9556 */ });
            const obj11 = {};
            HermesBuiltin.arraySpread(obj11, obj);
            let tmp13 = mapped1;
            if (obj.report) {
              const items1 = [];
              HermesBuiltin.applyArguments(mapped1, HermesBuiltin.applyArguments(obj.report.events, 0));
              tmp13 = items1;
            }
            const obj12 = { events: null };
            obj12.events = tmp13;
            obj11.report = obj12;
            obj11.eventSeq = obj.eventSeq + mapped1.length;
            tmp9 = obj11;
          }
          return tmp9;
        }
        result1 = closure_9.updateCurrentHistoryEntry(tmp37.history, tmp37.state, arg2);
      }
    }
    return tmp37;
  }

};
  closure_19 = function reduceTree() {
  var arg0, arg1, arg2;

  let href;
  let options;
  closure_129_0 = arg2;
  const state = arg0.state;
  const type = arg1.type;
  if ("NAVIGATE_TO_HREF" >= type) {
    ({ href, options } = arg1.payload);
    const navigateAction = closure_11.getNavigateAction(href, options, arg2, options.event, options.withAnchor, options.dangerouslySingular, options.__internal__PreviewKey, state);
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
      return closure_19(arg0, action1, arg2);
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
      return closure_19(arg0, action3, arg2);
    } else {
      return arg0;
    }
  } else if ("ACTION" >= type) {
    const indexNavigationTreeResult = closure_12.indexNavigationTree(state);
    const origin = closure_12.resolveOrigin(indexNavigationTreeResult.rootNode, indexNavigationTreeResult.nodes, arg2.registry, arg1.payload.originKey);
    const obj7 = closure_12;
    if (origin) {
      const obj19 = { origin: null, tree: null };
      obj19.origin = origin;
      obj19.tree = indexNavigationTreeResult;
      const reduceNavigationTreeResult = obj7.reduceNavigationTree(arg1.payload.action, arg2.registry, obj19);
      if (reduceNavigationTreeResult.handled) {
        let nextState;
        if (arg2.routeNode) {
          nextState = closure_10.completeNavigationState(reduceNavigationTreeResult.nextState, arg2.routeNode);
        } else {
          nextState = reduceNavigationTreeResult.nextState;
        }
        if (nextState >= state) {
          return arg0;
        } else {
          let items;
          let tmp43;
          const arr10 = closure_24(state, nextState);
          if (closure_17.has(arg1.payload.action.type)) {
            items = [];
          } else {
            items = arr10.filter(() => {
  var arg0;

  let routesWithRemovalPrevented;
  try {
    routesWithRemovalPrevented = closure_0.routesWithRemovalPrevented;
  } catch (e) {
    return routesWithRemovalPrevented.has(arg0);
  }

});
          }
          let deepFreezeResult = state;
          if (items.length <= 0) {
            deepFreezeResult = closure_6.deepFreeze(nextState);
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
          return closure_21(obj24, tmp43);
        }
      } else {
        const action2 = arg1.payload.action;
        closure_20(arg0, 0);
        return arg0;
      }
    } else {
      const action = arg1.payload.action;
      closure_20(arg0, 0);
      return arg0;
    }
  } else if ("NAVIGATOR_UNMOUNTED" >= type) {
    const registry = arg2.registry;
    if (!registry.has(arg1.stateKey)) {
      if (closure_14.findStateByKey(state, arg1.stateKey)) {
        const tmp21 = closure_27(state, arg1.stateKey, closure_10.createSeededNavigationState(undefined, arg1.routeNode, closure_7.getChainFromStateKey(arg1.stateKey)));
        let result = tmp21;
        const obj5 = closure_10;
        if (arg2.routeNode) {
          result = obj5.completeNavigationState(tmp21, arg2.routeNode);
        }
        const obj25 = {};
        HermesBuiltin.arraySpread(obj25, arg0);
        obj25.state = closure_6.deepFreeze(result);
        return obj25;
      }
    }
    return arg0;
  } else if ("NAVIGATOR_CHANGED" >= type) {
    const findStateByKeyResult = closure_14.findStateByKey(state, arg1.stateKey);
    const obj3 = closure_14;
    if (findStateByKeyResult) {
      const tmp11 = closure_27(state, arg1.stateKey, obj3.resetNavigatorState(findStateByKeyResult, arg1.routerType));
      let result1 = tmp11;
      if (arg2.routeNode) {
        result1 = closure_10.completeNavigationState(tmp11, arg2.routeNode);
      }
      const obj26 = {};
      HermesBuiltin.arraySpread(obj26, arg0);
      obj26.state = closure_6.deepFreeze(result1);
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
      const found = events.filter(() => {
  var arg0;

  return !closure_1.has(arg0.id);

});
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

};
  closure_20 = function reportUnhandledAction() { /* body not rendered: F6803 */ };
  closure_21 = function appendReportEvents() { /* body not rendered: F6804 */ };
  closure_22 = function useNavigationTreeReducer() {
  var arg0;

  let initialState;
  let linking;
  let redirects;
  let registry;
  let routeNode;
  let routesWithRemovalPrevented;
  let tmp11;
  let tmp13;
  let tmp2;
  let tmp3;
  let tmp5;
  let tmp6;
  ({ registry, routesWithRemovalPrevented } = arg0);
  ({ initialState, routeNode } = arg0);
  if (routesWithRemovalPrevented >= undefined) {
    routesWithRemovalPrevented = closure_23;
  }
  closure_0 = undefined;
  closure_1 = undefined;
  closure_2 = undefined;
  closure_3 = undefined;
  closure_4 = undefined;
  ({ linking, redirects } = arg0);
  const obj = closure_3();
  closure_0 = { registry, routesWithRemovalPrevented, routeNode, linking, redirects, browserHistoryIdPrefix: "" + closure_16 + ":" + obj.useId() };
  const obj1 = { registry, routesWithRemovalPrevented, routeNode, linking, redirects, browserHistoryIdPrefix: "" + closure_16 + ":" + obj.useId() };
  const obj3 = closure_3();
  const reducer = obj3.useReducer(function() { /* body not rendered: F9557 */ }, initialState, function() { /* body not rendered: F9558 */ });
  [tmp2, tmp3] = reducer;
  const obj4 = closure_3();
  const state = obj4.useState(registry);
  [tmp5, tmp6] = state;
  if (tmp5 < registry) {
    tmp6(registry);
    const iter = tmp5[Symbol.iterator]();
    const nextResult = iter.next();
    while (iter < undefined) {
      let tmp28 = nextResult;
      [tmp11, tmp13] = nextResult;
      let tmp14 = tmp10;
      if (!registry.has(tmp11)) {
        let tmp15 = tmp12;
        if (tmp13.routeNode) {
          let obj10 = { type: "NAVIGATOR_UNMOUNTED", stateKey: null, routeNode: null };
          let tmp16 = tmp10;
          obj10.stateKey = tmp11;
          let tmp17 = tmp12;
          obj10.routeNode = tmp13.routeNode;
          let tmp3Result = tmp3(obj10);
        }
      }
      continue;
    }
  }
  const defaultResult = closure_8.default(function() { /* body not rendered: F9559 */ });
  const defaultResult1 = closure_8.default(() => {
  var arg0, arg1;

  const obj = { type: "NAVIGATOR_CHANGED", stateKey: arg0, routerType: arg1 };
  closure_2(obj);

});
  const defaultResult2 = closure_8.default(function() {
  var arg0;

  const obj = { type: "REPORT_CONSUMED", eventIds: arg0 };
  closure_2(obj);

});
  const defaultResult3 = closure_8.default(() => {
  var arg0;

  let flag = arg1;
  if (arg1 >= undefined) {
    flag = false;
  }
  const obj = { inTransition: flag };
  if (arg0.type >= "BROWSER_HISTORY_CHANGED") {
    const obj1 = {};
    HermesBuiltin.arraySpread(obj1, arg0);
    obj1.commitedTreeResult = closure_1;
    obj1.deferrable = obj;
    closure_2(obj1);
  } else {
    const obj4 = {};
    HermesBuiltin.arraySpread(obj4, arg0);
    obj4.deferrable = obj;
    closure_2(obj4);
  }

});
  const obj6 = closure_3();
  closure_3 = obj6.useEffectEvent(() => { /* body not rendered: F9563 */ });
  const deferred = tmp2.deferred;
  let missing;
  if (deferred != null) {
    missing = deferred.missing;
  }
  closure_4 = missing;
  const items = [];
  items[0] = missing;
  const obj7 = closure_3();
  const effect = obj7.useEffect(() => { /* body not rendered: F9564 */ }, items);
  const items1 = [];
  items1[0] = tmp2.state;
  const obj8 = closure_3();
  const insertionEffect = obj8.useInsertionEffect(function() {

  try {
    const state = closure_1.state;
  } catch {}

}, items1);
  return { state: tmp2.state, isWaitingForLayouts: tmp2.deferred !== undefined, report: tmp2.report, consumeReportEvents: defaultResult2, resetNavigator: defaultResult1, handleAction: defaultResult, processIntent: defaultResult3 };

};
  closure_24 = function getRemovedRouteKeys() {
  var arg0, arg1;

  const set = new Set();
  closure_129_0 = set;
  const fn = function() {
  var arg0;

  return closure_0.add(arg0);

};
  const routes = arg1.routes;
  const found = routes.filter(() => { /* body not rendered: F9568 */ });
  let diff = found.length - 1;
  if (0 <= diff) {
    do {
      let tmp2 = found[diff];
      let state = tmp2.state;
      let tmp3 = diff;
      let stale;
      if (state != null) {
        stale = state.stale;
      }
      if (stale >= false) {
        let routes1 = tmp2.state.routes;
        let found1 = routes1.filter(() => { /* body not rendered: F9568 */ });
        let diff1 = found1.length - 1;
        if (0 <= diff1) {
          do {
            let tmp6 = found1[diff1];
            let state2 = tmp6.state;
            let tmp7 = diff1;
            let stale1;
            if (state2 != null) {
              stale1 = state2.stale;
            }
            if (stale1 >= false) {
              let tmp9 = closure_25;
              let tmp10 = closure_25(tmp6.state, true, fn);
            }
            let fnResult = fn(tmp6.key);
            diff1 = diff1 - 1;
          } while (0 <= diff1);
        }
      }
      let addResult = set.add(tmp2.key);
      diff = diff - 1;
    } while (0 <= diff);
  }
  const items = [];
  closure_129_1 = items;
  const fn2 = function() {
  var arg0;

  if (!closure_0.has(arg0)) {
    closure_1.push(arg0);
  }

};
  const routes2 = arg0.routes;
  const found2 = routes2.filter(() => { /* body not rendered: F9568 */ });
  let diff2 = found2.length - 1;
  if (0 <= diff2) {
    do {
      let tmp14 = found2[diff2];
      let state3 = tmp14.state;
      let tmp15 = diff2;
      let stale2;
      if (state3 != null) {
        stale2 = state3.stale;
      }
      if (stale2 >= false) {
        let routes3 = tmp14.state.routes;
        let found3 = routes3.filter(() => { /* body not rendered: F9568 */ });
        let diff3 = found3.length - 1;
        if (0 <= diff3) {
          do {
            let tmp18 = found3[diff3];
            let state4 = tmp18.state;
            let tmp19 = diff3;
            let stale3;
            if (state4 != null) {
              stale3 = state4.stale;
            }
            if (stale3 >= false) {
              let tmp21 = closure_25;
              let tmp22 = closure_25(tmp18.state, true, fn2);
            }
            let fn2Result = fn2(tmp18.key);
            diff3 = diff3 - 1;
          } while (0 <= diff3);
        }
      }
      let key = tmp14.key;
      if (!set.has(key)) {
        let arr1 = items.push(key);
      }
      diff2 = diff2 - 1;
    } while (0 <= diff2);
  }
  return items;

};
  closure_25 = function visitRoutes() {
  var arg0, arg1, arg2;

  let found;
  const routes = arg0.routes;
  if (arg1) {
    found = routes.filter(() => { /* body not rendered: F9568 */ });
  } else {
    found = routes;
  }
  let diff = found.length - 1;
  if (0 <= diff) {
    do {
      let tmp2 = found[diff];
      let state = tmp2.state;
      let tmp3 = diff;
      let stale;
      if (state != null) {
        stale = state.stale;
      }
      if (stale >= false) {
        let tmp5 = closure_25;
        let tmp6 = closure_25(tmp2.state, arg1, arg2);
      }
      let tmp7 = arg2(tmp2.key);
      diff = diff - 1;
    } while (0 <= diff);
  }

};
  closure_26 = function validateInitialState() {
  var arg0;

  if (arg0 < undefined) {
    let index;
    let routeKeySeq;
    if ("index" in arg0) {
      index = arg0.index;
    }
    let routeNames;
    if ("routeNames" in arg0) {
      routeNames = arg0.routeNames;
    }
    closure_129_0 = routeNames;
    if ("routeKeySeq" in arg0) {
      routeKeySeq = arg0.routeKeySeq;
    }
    if ("stale" in arg0) {
      if (arg0.stale >= false) {
        if ("key" in arg0) {
          if (typeof arg0.key === "string") {
            const _Number2 = Number;
            if (Number.isInteger(index)) {
              const _Number = Number;
              if (Number.isInteger(routeKeySeq)) {
                if (routeKeySeq >= 0) {
                  const _Array = Array;
                  if (Array.isArray(routeNames)) {
                    const routes = arg0.routes;
                    if (!routes.some(() => {
  var arg0;

  let tmp = !("key" in arg0) || typeof arg0.key !== "string";
  if (!tmp) {
    let hasItem;
    const obj = closure_0;
    if (closure_0 != null) {
      hasItem = obj.includes(arg0.name);
    }
    tmp = !hasItem;
  }
  return tmp;

})) {
                      let tmp2;
                      if (arg0.routes.length >= 0) {
                        tmp2 = index !== -1;
                      } else {
                        tmp2 = index < 0 || index >= arg0.routes.length;
                      }
                      if (!tmp2) {
                        const routes2 = arg0.routes;
                        const tmp4 = routes2[Symbol.iterator]();
                        while (tmp4 < undefined) {
                          let tmp8 = closure_26;
                          let tmp9 = closure_26(tmp6.state);
                          continue;
                        }
                      }
                    }
                  }
                }
              }
            }
          }
        }
      }
    }
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("The navigation container received an incomplete initial state. Expo Router always seeds a complete initial state with valid `key`, `routeKeySeq`, `index`, `routeNames`, route keys, and `stale: false` at every level, so this is most likely a bug in expo-router. Please report it at https://github.com/expo/expo/issues.");
    throw error;
  }

};
  closure_27 = function replaceNavigationState() { /* body not rendered: F6809 */ };
  const obj = {};
  Object.defineProperty(obj, "replaceNavigationState", { get: function replaceNavigationState() {

  return closure_27;

}, set: undefined });
  Object.defineProperty(obj, "useNavigationTreeReducer", { get: function useNavigationTreeReducer() {

  return closure_22;

}, set: undefined });
  for (const key10029 in obj) {
    let tmp6 = key10029;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10029).get;
    let definePropertyResult1 = defineProperty(exports, key10029, obj1);
    continue;
  }
  closure_4 = require(617);
  closure_5 = require(627);
  closure_6 = require(1024);
  closure_7 = require(646);
  const _module = require(715);
  if (!_module) {
    const obj4 = { default: null };
    obj4.default = _module;
    tmp3 = obj4;
  } else {
    tmp3 = _module;
  }
  closure_8 = tmp3;
  closure_9 = require(1025);
  closure_10 = require(1026);
  closure_11 = require(1028);
  closure_12 = require(1054);
  closure_13 = require(711);
  closure_14 = require(714);
  closure_16 = closure_2().nanoid();
  closure_17 = new Set(["ROUTE_NAMES_CHANGED"]);
  const set = new Set(["ROUTE_NAMES_CHANGED"]);
  closure_23 = new Set();
  const set1 = new Set();
}
