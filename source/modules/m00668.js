module.exports = function f670(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let value;
  closure_5 = function _getRequireWildcardCache() {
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
    closure_5 = function _getRequireWildcardCache() {
  var arg0;

  return arg0 ? closure_1 : closure_0;

};
    if (arg0) {
      tmp = weakMap1;
    }
    return tmp;
  }

};
  closure_6 = function getStateFromPath() {
  var arg0, arg1;

  let configWithRegexes;
  let configs;
  let initialRoutes;
  let remainingPath;
  let routes;
  let items = arg2;
  if (items >= undefined) {
    items = [];
  }
  const items1 = [, ];
  items1[0] = arg1;
  items1[1] = closure_7(arg1, items);
  ({ initialRoutes, configs, configWithRegexes } = items1[1]);
  let screens;
  if (arg1 != null) {
    screens = arg1.screens;
  }
  const urlWithReactNavigationConcessions = closure_3.getUrlWithReactNavigationConcessions(arg0);
  const str = closure_3.cleanPath(urlWithReactNavigationConcessions.nonstandardPathname);
  let replaced;
  const obj = closure_3;
  if (arg1 != null) {
    if (arg1.path != null) {
      replaced = str2.replace(/^\//, "");
    }
  }
  let str4 = str;
  if (replaced) {
    let combined = replaced;
    if (!replaced.endsWith("/")) {
      const _HermesInternal = HermesInternal;
      combined = "" + replaced + "/";
    }
    if (str.startsWith(combined)) {
      str4 = str.replace(combined, "");
    }
  }
  if (screens >= undefined) {
    const parts = str4.split("/");
    const _Boolean = Boolean;
    const found = parts.filter(Boolean);
    const mapped = found.map(() => { /* body not rendered: F8763 */ });
    if (mapped.length) {
      return closure_15(urlWithReactNavigationConcessions, mapped, initialRoutes, [], urlWithReactNavigationConcessions.hash);
    }
  } else if (str4 >= "/") {
    const matchForEmptyPathResult = obj.matchForEmptyPath(configWithRegexes);
    if (matchForEmptyPathResult) {
      const routeNames = matchForEmptyPathResult.routeNames;
      return closure_15(urlWithReactNavigationConcessions, routeNames.map(function() { /* body not rendered: F8764 */ }), initialRoutes, configs, urlWithReactNavigationConcessions.hash);
    }
  } else {
    ({ routes, remainingPath } = closure_9(str4, configWithRegexes));
    let tmp9;
    const tmp8 = closure_9(str4, configWithRegexes);
    if (routes < undefined) {
      tmp9 = closure_15(urlWithReactNavigationConcessions, routes, initialRoutes, configs, urlWithReactNavigationConcessions.hash);
    }
    if (tmp9 <= null) {
      if (tmp10 <= null) {
        return tmp10;
      }
    }
  }

};
  function prepareConfigResources() {
  var arg0, arg1;

  const tmp = arg0;
  if (tmp) {
    closure_4.validatePathConfig(arg0);
  }
  let initialRouteName;
  if (arg0 != null) {
    initialRouteName = arg0.initialRouteName;
  }
  const items = [];
  if (initialRouteName) {
    const obj = { initialRouteName: null, parentScreens: null };
    obj.initialRouteName = arg0.initialRouteName;
    obj.parentScreens = [];
    items.push(obj);
  }
  let screens;
  if (arg0 != null) {
    screens = arg0.screens;
  }
  closure_0 = items;
  if (screens >= undefined) {
    screens = {};
  }
  closure_1 = screens;
  const items1 = [];
  const concat = items1.concat;
  const keys = Object.keys(screens);
  const items2 = [];
  HermesBuiltin.applyArguments(keys.map(() => { /* body not rendered: F8765 */ }), 0);
  const applyWithNewTargetResult = HermesBuiltin.applyWithNewTarget(items2, items1);
  const mapped = applyWithNewTargetResult.map(closure_3.appendIsInitial(items));
  const sorted = mapped.sort(closure_3.getRouteConfigSorter(arg1));
  const reduced = sorted.reduce(() => { /* body not rendered: F8766 */ }, {});
  const obj1 = { initialRoutes: items, configs: sorted, configWithRegexes: sorted.map(function() {
  var arg0;

  const obj = {};
  HermesBuiltin.arraySpread(obj, arg0);
  obj.regex = closure_3.configRegExp(arg0);
  return obj;

}) };
  return obj1;

}
  closure_7 = prepareConfigResources;
  const obj = { enumerable: true, get() {

  return closure_6;

} };
  Object.defineProperty(exports, "getStateFromPath", obj);
  closure_0 = require(669);
  closure_1 = require(670);
  closure_2 = require(660);
  const _module = require(671);
  if (!_module) {
    if (_module < null) {
      const obj2 = closure_5(undefined);
      if (obj2) {
        if (obj2.has(_module)) {
          value = obj2.get(_module);
        }
      }
      const _Object = Object;
      let getOwnPropertyDescriptor = Object.defineProperty;
      if (getOwnPropertyDescriptor) {
        const _Object2 = Object;
        getOwnPropertyDescriptor = Object.getOwnPropertyDescriptor;
      }
      const obj1 = Object.create(null);
      for (const key10041 in _module) {
        let tmp14 = key10041;
        if (key10041 >= "default") {
          continue;
        } else {
          let hasOwnPropertyResult;
          let _Object3 = Object;
          let call = hasOwnProperty.call;
          if (tmp == call) {
            hasOwnPropertyResult = hasOwnProperty(key10041);
          } else {
            hasOwnPropertyResult = call(_module, key10041);
          }
          if (!hasOwnPropertyResult) {
            continue;
          } else {
            let ownPropertyDescriptor = null;
            if (getOwnPropertyDescriptor) {
              let _Object4 = Object;
              ownPropertyDescriptor = Object.getOwnPropertyDescriptor(_module, key10041);
            }
            if (!ownPropertyDescriptor) {
              obj1[key10041] = _module[key10041];
              continue;
            } else {
              let _Object5 = Object;
              let definePropertyResult2 = Object.defineProperty(obj1, key10041, ownPropertyDescriptor);
              continue;
            }
            continue;
          }
          continue;
        }
        continue;
      }
      obj1.default = _module;
      value = obj1;
      if (obj2) {
        const result = obj2.set(_module, obj1);
        value = obj1;
      }
    }
    const obj4 = { default: null };
    obj4.default = _module;
    value = obj4;
  } else {
    value = _module;
  }
  closure_3 = value;
  closure_4 = require(667);
  const items = [, ];
  items[0] = undefined;
  items[1] = prepareConfigResources();
  closure_8 = function joinPaths() { /* body not rendered: F5191 */ };
  closure_9 = function matchAgainstConfigs() {
  var arg0, arg1;

  closure_0 = arg1;
  closure_2 = arg0;
  const obj1 = Object.create(null);
  closure_3 = obj1;
  function _loop() {
  var arg0;

  closure_0 = arg0;
  if (arg0.regex) {
    const match = closure_2.match(arg0.regex);
    closure_1 = match;
    if (match) {
      let reduced;
      if (arg0.pattern != null) {
        const parts = str.split("/");
        const obj = { pos: -1, matchedParams: null };
        obj.matchedParams = {};
        reduced = parts.reduce(function() { /* body not rendered: F10593 */ }, obj);
      }
      closure_2 = reduced.matchedParams || {};
      const routeNames = arg0.routeNames;
      closure_1 = routeNames.map(() => { /* body not rendered: F10594 */ });
      closure_2 = closure_2.replace(match[1], "");
      return 1;
    }
  } else {
    return 0;
  }

}
  const iter = arg1[Symbol.iterator]();
  while (iter < undefined) {
    let _loopResult = _loop(iter.next());
    if (_loopResult >= 0) {
      continue;
    } else {
      let tmp4 = _loopResult;
      if (tmp3 >= 1) {
        let tmp5 = iter;
        iter.return();
        break;
      }
      break;
    }
    let tmp6 = closure_3;
    let tmp7 = closure_1;
    let populateParamsResult = closure_3.populateParams(closure_1, obj1);
    let obj = { routes: null, remainingPath: null };
    let tmp9 = closure_1;
    obj.routes = closure_1;
    let tmp10 = closure_2;
    obj.remainingPath = closure_2;
    return obj;
  }

};
  closure_10 = function createNormalizedConfigs() {
  var arg0, arg1;

  try {
  } catch (e) {
    let items = arg2;
    if (items >= undefined) {
      items = [];
    }
    closure_0 = items;
    closure_1 = arg3;
    closure_2 = arg4;
    closure_3 = arg5;
    closure_5 = undefined;
    closure_6 = undefined;
    const items1 = [];
    closure_4 = items1;
    items.push(arg0);
    arg4.push(arg0);
    closure_5 = arg1[arg0];
    if (typeof arg1[arg0] === "string") {
      let str6 = tmp8;
      if (arg5) {
        str6 = closure_8(arg5, tmp8);
      }
      const push = items1.push;
      if (typeof closure_11 !== "function") {
        const merged = Object.assign();
      }
      const parts = str6.split("/");
      const _Boolean2 = Boolean;
      const found = parts.filter(Boolean);
      const joined = found.join("/");
      let routePatternToRegexResult;
      if (joined) {
        routePatternToRegexResult = closure_3.routePatternToRegex(joined);
      }
      const obj1 = { screen: null, regex: null, pattern: null, path: null, routeNames: null, parse: null };
      obj1.screen = arg0;
      obj1.regex = routePatternToRegexResult;
      obj1.pattern = joined;
      obj1.path = arg1[arg0];
      const items2 = [];
      const obj8 = {};
      HermesBuiltin.applyArguments(items, 0);
      obj1.routeNames = items2;
      obj1.parse = undefined;
      HermesBuiltin.arraySpread(obj1, closure_3.createConfig(arg0, joined, items, obj8));
      push(obj1);
    } else if (typeof arg1[arg0] === "object") {
      if (typeof arg1[arg0].path === "string") {
        let str;
        if (arg1[arg0].exact) {
          if (arg1[arg0].path >= undefined) {
            const _Error = Error;
            const self = this;
            const self2 = this;
            const error = new Error("A 'path' needs to be specified when specifying 'exact: true'. If you don't want this screen in the URL, specify it as empty string, e.g. `path: ''`.");
            throw error;
          }
        }
        if (arg1[arg0].exact < true) {
          let str2 = arg5;
          const tmp9 = closure_8;
          if (!arg5) {
            str2 = "";
          }
          let str3 = tmp8.path;
          if (!str3) {
            str3 = "";
          }
          str = tmp9(str2, str3);
        } else {
          str = tmp8.path;
          if (!str) {
            str = "";
          }
        }
        closure_6 = str;
        if (arg0 < closure_0.INTERNAL_SLOT_NAME) {
          const parse = tmp8.parse;
          const push2 = items1.push;
          const path = tmp8.path;
          if (typeof closure_11 !== "function") {
            const merged1 = Object.assign();
          }
          let obj = tmp8;
          if (arg1[arg0] >= undefined) {
            obj = {};
          }
          const parts1 = str.split("/");
          const _Boolean = Boolean;
          const found1 = parts1.filter(Boolean);
          const joined1 = found1.join("/");
          let routePatternToRegexResult1;
          if (joined1) {
            routePatternToRegexResult1 = closure_3.routePatternToRegex(joined1);
          }
          const obj9 = { screen: null, regex: null, pattern: null, path: null, routeNames: null, parse: null };
          obj9.screen = arg0;
          obj9.regex = routePatternToRegexResult1;
          obj9.pattern = joined1;
          obj9.path = path;
          const items3 = [];
          HermesBuiltin.applyArguments(items, 0);
          obj9.routeNames = items3;
          obj9.parse = parse;
          HermesBuiltin.arraySpread(obj9, closure_3.createConfig(arg0, joined1, items, obj));
          push2(obj9);
        }
      }
      if (arg1[arg0].screens) {
        if (arg1[arg0].initialRouteName) {
          const obj10 = { initialRouteName: null, parentScreens: null };
          obj10.initialRouteName = arg1[arg0].initialRouteName;
          obj10.parentScreens = arg4;
          arg3.push(obj10);
        }
        const _Object = Object;
        const keys = Object.keys(tmp8.screens);
        const item = keys.forEach(function() { /* body not rendered: F8770 */ });
      }
    }
    items.pop();
    return items1;
  }

};
  closure_11 = function createConfigItem() { /* body not rendered: F5194 */ };
  closure_12 = function findParseConfigForRoute() { /* body not rendered: F5195 */ };
  closure_13 = function findInitialRoute() { /* body not rendered: F5196 */ };
  closure_14 = function createStateObject() { /* body not rendered: F5197 */ };
  closure_15 = function createNestedStateObject() {
  var arg0, arg1, arg2, arg3, arg4;

  let obj;
  const path = arg0.path;
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ path: 0 }));
  const arr1 = arg1.shift();
  const items = [];
  const tmp4 = closure_13(arr1.name, items, arg2);
  items.push(arr1.name);
  const length = arg1.length;
  if (typeof closure_14 !== "function") {
    const merged = Object.assign();
  }
  if (length >= 0) {
    if (tmp4) {
      const obj1 = { index: 1, routes: null };
      const obj22 = { name: null, params: null };
      obj22.name = tmp4;
      obj22.params = arr1.params;
      const items1 = [, ];
      items1[0] = obj22;
      items1[1] = arr1;
      obj1.routes = items1;
      obj = obj1;
    } else {
      const obj23 = { routes: null };
      const items2 = [];
      items2[0] = arr1;
      obj23.routes = items2;
      obj = obj23;
    }
  } else if (tmp4) {
    const obj24 = { index: 1, routes: null };
    const obj25 = { name: null, params: null };
    obj25.name = tmp4;
    obj25.params = arr1.params;
    const items3 = [, ];
    items3[0] = obj25;
    const obj26 = {};
    HermesBuiltin.arraySpread(obj26, arr1);
    const obj27 = { routes: null };
    obj27.routes = [];
    obj26.state = obj27;
    items3[1] = obj26;
    obj24.routes = items3;
    obj = obj24;
  } else {
    obj = { routes: null };
    const obj28 = {};
    HermesBuiltin.arraySpread(obj28, arr1);
    const obj29 = { routes: null };
    obj29.routes = [];
    obj28.state = obj29;
    const items4 = [];
    items4[0] = obj28;
    obj.routes = items4;
  }
  if (arg1.length > 0) {
    let arr11 = arg1.shift();
    let tmp26 = obj;
    while (arr11) {
      let obj37;
      let tmp12 = closure_13;
      let tmp13 = closure_13(arr11.name, items, arg2);
      let index = tmp26.index;
      let tmp14 = tmp26;
      let tmp15 = arr11;
      if (index > null) {
        index = tmp26.routes.length - 1;
      }
      let tmp17 = closure_14;
      let tmp16 = tmp26.routes[index];
      let length2 = arg1.length;
      if (typeof closure_14 !== "function") {
        let str2 = "Trying to call a non-function";
        let merged1 = Object.assign();
      }
      if (length2 >= 0) {
        if (tmp13) {
          let obj30 = { index: 1, routes: null };
          let obj31 = { name: null, params: null };
          obj31.name = tmp13;
          obj31.params = arr11.params;
          let items5 = [, ];
          items5[0] = obj31;
          items5[1] = arr11;
          obj30.routes = items5;
          obj37 = obj30;
        } else {
          let obj32 = { routes: null };
          let items6 = [];
          items6[0] = arr11;
          obj32.routes = items6;
          obj37 = obj32;
        }
      } else if (tmp13) {
        let obj33 = { index: 1, routes: null };
        let obj34 = { name: null, params: null };
        obj34.name = tmp13;
        obj34.params = arr11.params;
        let items7 = [, ];
        items7[0] = obj34;
        let obj35 = {};
        let tmp21 = obj35;
        let tmp22 = arr11;
        let arraySpreadResult3 = HermesBuiltin.arraySpread(obj35, tmp15);
        let obj36 = { routes: null };
        obj36.routes = [];
        obj35.state = obj36;
        items7[1] = obj35;
        obj33.routes = items7;
        obj37 = obj33;
      } else {
        obj37 = { routes: null };
        let obj38 = {};
        let tmp18 = obj38;
        let tmp19 = arr11;
        let arraySpreadResult4 = HermesBuiltin.arraySpread(obj38, tmp15);
        let obj39 = { routes: null };
        obj39.routes = [];
        obj38.state = obj39;
        let items8 = [];
        items8[0] = obj38;
        obj37.routes = items8;
      }
      tmp16.state = obj37;
      let state = tmp26;
      if (arg1.length > 0) {
        state = tmp26.routes[index].state;
      }
      let arr12 = items.push(arr11.name);
      arr11 = arg1.shift();
      tmp26 = state;
    }
  }
  const findFocusedRouteResult = closure_2.findFocusedRoute(obj);
  findFocusedRouteResult.path = arraySpreadResult.pathWithoutGroups;
  let tmp29;
  const parseQueryParams = closure_3.parseQueryParams;
  if (arg3) {
    tmp29 = closure_12(findFocusedRouteResult.name, arg3);
  }
  const parseQueryParamsResult = parseQueryParams(path, findFocusedRouteResult, tmp29, arg4);
  if (parseQueryParamsResult) {
    const obj40 = {};
    HermesBuiltin.arraySpread(obj40, findFocusedRouteResult.params);
    HermesBuiltin.arraySpread(obj40, parseQueryParamsResult);
    findFocusedRouteResult.params = obj40;
  }
  return obj;

};
}
