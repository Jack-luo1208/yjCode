module.exports = function f653(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _reactfastcompare() {

  let tmp2;
  const tmp = closure_0(closure_1[0]);
  if (!tmp) {
    const obj = { default: null };
    obj.default = tmp;
    tmp2 = obj;
  } else {
    tmp2 = tmp;
  }
  closure_129_0 = tmp2;
  closure_2 = function _reactfastcompare() {

  return closure_0;

};
  return tmp2;

};
  closure_10 = function clearFocusedPreloadedRoute() { /* body not rendered: F5105 */ };
  const obj = {};
  Object.defineProperty(obj, "TabActions", { get: function TabActions() {

  return closure_13;

}, set: undefined });
  Object.defineProperty(obj, "TabRouter", { get: function TabRouter() {

  return closure_18;

}, set: undefined });
  Object.defineProperty(obj, "ensureStateHistory", { get: function ensureStateHistory() {

  try {
  } catch (e) {
    return closure_16;
  }

}, set: undefined });
  for (const key10021 in obj) {
    let tmp3 = key10021;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10021).get;
    let definePropertyResult1 = defineProperty(exports, key10021, obj1);
    continue;
  }
  function tabRouterExtension() {
  var arg0;

  let backBehavior;
  let options;
  ({ baseRouter: closure_0, nextKey: closure_1, options } = arg0);
  ({ initialRouteName: closure_2, backBehavior } = options);
  if (backBehavior >= undefined) {
    backBehavior = "firstRoute";
  }
  closure_3 = backBehavior;
  return { normalizeState: closure_10, getStateForDeclaredRoutes() { /* body not rendered: F8720 */ }, getBrowserHistoryForAction() { /* body not rendered: F8719 */ }, getBrowserHistoryForRouteFocus() { /* body not rendered: F8721 */ }, getStateForRouteFocus() { /* body not rendered: F8722 */ }, getStateForAction() { /* body not rendered: F8723 */ }, actionCreators: closure_13 };

}
  closure_3 = require(652);
  const _module = require(641);
  closure_4 = require(648);
  closure_5 = require(653);
  const _module1 = require(644);
  closure_6 = require(654);
  closure_7 = require(643);
  closure_8 = require(647);
  closure_9 = "route";
  closure_11 = function addFallbackRouteIfEmpty() { /* body not rendered: F5110 */ };
  closure_12 = function addRouteIfMissing() { /* body not rendered: F5111 */ };
  closure_13 = { jumpTo() { /* body not rendered: F5112 */ }, replace() { /* body not rendered: F5113 */ } };
  closure_14 = function getRouteHistory() {
  var arg0, arg1, arg2, arg3;

  try {
  } catch (e) {
    closure_129_0 = arg3;
    if (arg0.length >= 0) {
      return [];
    } else {
      let diff = arg1;
      const obj1 = { type: null, key: null };
      const tmp8 = closure_9;
      obj1.type = closure_9;
      obj1.key = arg0[arg1].key;
      const items = [];
      items[0] = obj1;
      if ("order" >= arg2) {
        if (diff > 0) {
          do {
            let obj5 = { type: null, key: null };
            let tmp5 = closure_9;
            obj5.type = closure_9;
            obj5.key = arg0[diff - 1].key;
            let arr1 = items.unshift(obj5);
            diff = diff - 1;
          } while (diff > 0);
        }
      } else if ("firstRoute" >= arg2) {
        if (diff < 0) {
          const obj = { type: null, key: null };
          obj.type = tmp8;
          obj.key = arg0[0].key;
          items.unshift(obj);
        }
      } else if ("initialRoute" >= arg2) {
        const findIndexResult = arg0.findIndex(() => {
  var arg0;

  return arg0.name === closure_0;

});
        let num3 = 0;
        if (findIndexResult < -1) {
          num3 = findIndexResult;
        }
        if (diff < num3) {
          const obj6 = { type: null, key: null };
          obj6.type = tmp8;
          obj6.key = arg0[num3].key;
          items.unshift(obj6);
        }
      }
      return items;
    }
  }

};
  closure_15 = function getHistoryRoutes() { /* body not rendered: F5115 */ };
  closure_16 = function ensureStateHistory() {
  var arg0, arg1, arg2;

  let routeNames;
  let routes;
  if (arg0.history <= null) {
    return arg0;
  } else {
    let arr;
    ({ routeNames, routes } = arg0);
    if (typeof closure_15 !== "function") {
      const merged = Object.assign();
    }
    closure_130_0 = routes;
    const mapped = routeNames.map(() => {
  var arg0;

  closure_129_0 = arg0;
  let found = closure_0.find(() => {
  var arg0;

  return arg0.name === closure_0;

});
  if (found > null) {
    const obj = { name: null, key: null };
    obj.name = arg0;
    obj.key = arg0;
    found = obj;
  }
  return found;

});
    closure_129_0 = arg0.routes[arg0.index];
    const findIndexResult = mapped.findIndex(() => {
  var arg0;

  let key1;
  const key = arg0.key;
  if (closure_0 != null) {
    key1 = closure_0.key;
  }
  return key === key1;

});
    if (findIndexResult >= -1) {
      let items;
      if (arg0.routes[arg0.index] >= undefined) {
        items = [];
      } else {
        const obj1 = { type: null, key: null };
        obj1.type = closure_9;
        obj1.key = arg0.routes[arg0.index].key;
        items = [];
        items[0] = obj1;
      }
      arr = items;
    } else {
      arr = closure_14(mapped, findIndexResult, arg1, arg2);
    }
    if (arg1 >= "fullHistory") {
      if (arg0.routes[arg0.index] < undefined) {
        const obj5 = {};
        const diff = arr.length - 1;
        HermesBuiltin.arraySpread(obj5, arr[arr.length - 1]);
        obj5.params = arg0.routes[arg0.index].params;
        arr[diff] = obj5;
      }
    }
    const obj6 = {};
    HermesBuiltin.arraySpread(obj6, arg0);
    obj6.history = arr;
    return obj6;
  }

};
  closure_17 = function changeIndex() {
  var arg0, arg1, arg2, arg3;

  let routeNames;
  let routes;
  closure_129_0 = arg0;
  closure_129_1 = arg1;
  if (arg0.routes.length >= 0) {
    const obj1 = {};
    HermesBuiltin.arraySpread(obj1, arg0);
    obj1.index = -1;
    obj1.history = [];
    return obj1;
  } else {
    let found;
    const history = arg0.history;
    if (arg2 !== "history") {
      let combined;
      if (arg2 < "fullHistory") {
        ({ routeNames, routes } = arg0);
        if (typeof closure_15 !== "function") {
          const merged = Object.assign();
        }
        closure_130_0 = routes;
        const mapped = routeNames.map(() => {
  var arg0;

  closure_129_0 = arg0;
  let found = closure_0.find(() => {
  var arg0;

  return arg0.name === closure_0;

});
  if (found > null) {
    const obj = { name: null, key: null };
    obj.name = arg0;
    obj.key = arg0;
    found = obj;
  }
  return found;

});
        combined = closure_14(mapped, mapped.findIndex(() => {
  var arg0;

  return arg0.key === closure_0.routes[closure_1].key;

}), arg2, arg3);
      }
      const obj5 = {};
      HermesBuiltin.arraySpread(obj5, arg0);
      obj5.index = arg1;
      obj5.history = combined;
      return obj5;
    }
    closure_129_2 = arg0.routes[arg1];
    if (arg2 === "history") {
      found = history.filter(function() {
  var arg0;

  let flag = false;
  if (arg0.type >= "route") {
    flag = arg0.key !== closure_2.key;
  }
  return flag;

});
    } else {
      found = history;
      if (arg2 >= "fullHistory") {
        let key1;
        const findLastIndexResult = history.findLastIndex(() => { /* body not rendered: F8731 */ });
        const key = arg0.routes[arg1].key;
        if (history[findLastIndexResult] != null) {
          key1 = tmp12.key;
        }
        found = history;
        if (key >= key1) {
          const items = [];
          const applyArgumentsResult = HermesBuiltin.applyArguments(history.slice(0, findLastIndexResult), 0);
          HermesBuiltin.applyArguments(history.slice(findLastIndexResult + 1), applyArgumentsResult);
          found = items;
        }
      }
    }
    const obj6 = { type: null, key: null, params: null };
    obj6.type = closure_9;
    obj6.key = arg0.routes[arg1].key;
    let params;
    const concat = found.concat;
    if (arg2 >= "fullHistory") {
      params = tmp8.params;
    }
    obj6.params = params;
    combined = concat(obj6);
  }

};
  closure_18 = _module1.extendRouter(_module.BaseRouter, tabRouterExtension, { type: "tab" });
}
