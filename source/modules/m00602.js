module.exports = function f604(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _jsxruntime() {

  const tmp = closure_0(closure_1[0]);
  closure_129_0 = tmp;
  closure_2 = function _jsxruntime() {

  return closure_0;

};
  return tmp;

};
  closure_3 = function _react() {

  let value;
  const tmp2 = closure_0(closure_1[1]);
  if (!tmp2) {
    if (tmp2 < null) {
      const obj = closure_12(undefined);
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
  closure_12 = function _getRequireWildcardCache() {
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
    closure_12 = function _getRequireWildcardCache() {
  var arg0;

  let tmp;
  try {
    tmp = arg0;
    if (tmp) {
      tmp = closure_1;
    } else {
      tmp = closure_0;
    }
  } catch (e) {
    return tmp;
  }

};
    if (arg0) {
      tmp = weakMap1;
    }
    return tmp;
  }

};
  class Navigator {
    constructor(global) {
      num = global.activityDefaultThreshold;
      ({ screenOptions, children, activityEnabled } = global);
      if (num >= undefined) {
        num = 2;
      }
      ({ router, routerOptions, unstable_screenErrorBoundary } = global);
      tmp2 = closure_1_4;
      contextKey = closure_1_4.useContextKey();
      routeNode = closure_1_4.useRouteNode();
      filterScreenChildren = closure_1_7.useFilterScreenChildren(children, { isCustomNavigator: true, contextKey });
      ({ screens, guardedRedirects } = filterScreenChildren);
      children2 = filterScreenChildren.children;
      useSortedScreens = closure_1_10.useSortedScreens;
      if (screens > null) {
        screens = [];
      }
      sortedScreens = useSortedScreens(screens, guardedRedirects);
      if (!router) {
        tmp6 = closure_1_6;
        router = closure_1_6.StackRouter;
      }
      obj = {};
      useNavigationBuilder = closure_1_8.useNavigationBuilder;
      arraySpreadResult = HermesBuiltin.arraySpread(obj, routerOptions);
      obj.id = contextKey;
      tmp8 = sortedScreens;
      if (!tmp8) {
        tmp9 = closure_1_2;
        tmp10 = closure_1_11;
        str = "default";
        items = [];
        items[0] = closure_1_2().jsx(closure_1_11.Screen, {}, "default");
        tmp8 = items;
      }
      obj.children = tmp8;
      obj.activityEnabled = activityEnabled;
      obj.screenOptions = screenOptions;
      obj.initialRouteName = closure_1_9.getValidInitialRouteName(routeNode);
      navigationBuilder = useNavigationBuilder(router, obj, { activityDefaultThreshold: num });
      if (sortedScreens.length) {
        tmp14 = closure_1_2;
        tmp15 = closure_1_5;
        obj1 = { node: null, guardedRedirects: null, children: null };
        obj1.node = routeNode;
        obj1.guardedRedirects = guardedRedirects;
        obj1.children = children2;
        jsxResult = closure_1_2().jsx(closure_1_5.GuardContextProvider, obj1);
        tmp17 = closure_1_2;
        tmp18 = closure_1_13;
        obj6 = { value: null, children: null };
        obj7 = {};
        tmp19 = obj7;
        tmp20 = navigationBuilder;
        jsx = closure_1_2().jsx;
        Provider = closure_1_13.Provider;
        arraySpreadResult1 = HermesBuiltin.arraySpread(obj7, navigationBuilder);
        obj7.contextKey = contextKey;
        obj7.router = router;
        obj6.value = obj7;
        jsxResult1 = jsxResult;
        if (unstable_screenErrorBoundary) {
          tmp23 = closure_1_2;
          obj8 = { value: null, children: null };
          obj8.value = unstable_screenErrorBoundary;
          obj8.children = jsxResult;
          jsxResult1 = closure_1_2().jsx(tmp2.ScreenErrorBoundaryContext, obj8);
        }
        obj6.children = jsxResult1;
        return jsx(Provider, obj6);
      } else {
        tmp12 = globalThis;
        _console = console;
        _HermesInternal = HermesInternal;
        str2 = "\" has no children.";
        str3 = "Navigator at \"";
        warnResult = console.warn("Navigator at \"" + contextKey + "\" has no children.");
        return null;
      }
    }
  }
  closure_14 = Navigator;
  function useNavigatorContext() {

  const obj = closure_3();
  const useResult = obj.use(closure_13);
  if (useResult) {
    return useResult;
  } else {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("useNavigatorContext must be used within a <Navigator />");
    throw error;
  }

}
  closure_15 = useNavigatorContext;
  closure_17 = function Slot() {
  var arg0;

  const contextKey = closure_4.useContextKey();
  const obj = closure_3();
  const useResult = obj.use(closure_13);
  let contextKey1;
  if (useResult != null) {
    contextKey1 = useResult.contextKey;
  }
  if (contextKey1 < contextKey) {
    const obj1 = {};
    const jsx = closure_2().jsx;
    HermesBuiltin.arraySpread(obj1, arg0);
    return jsx(closure_16, obj1);
  } else {
    return closure_2().jsx(closure_18, {});
  }

};
  class NavigatorSlot {
    constructor() {
      obj = closure_1_3();
      useResult = obj.use(closure_1_13);
      if (useResult) {
        state = useResult.state;
        tmp5 = state.routes[state.index];
        tmp6 = null;
        key = undefined;
        descriptors = useResult.descriptors;
        if (tmp5 != null) {
          key = tmp5.key;
        }
        tmp8 = null;
        if (key) {
          obj2 = descriptors[key];
          renderResult = undefined;
          if (obj2 != null) {
            renderResult = obj2.render();
          }
          if (renderResult > null) {
            renderResult = null;
          }
          tmp8 = renderResult;
        }
        return tmp8;
      } else {
        tmp2 = globalThis;
        _Error = Error;
        self = this;
        str = "useNavigatorContext must be used within a <Navigator />";
        self2 = this;
        error = new Error("useNavigatorContext must be used within a <Navigator />");
        tmp4 = error;
        throw error;
      }
    }
  }
  closure_18 = NavigatorSlot;
  closure_19 = function DefaultNavigator() {

  return closure_2().jsx(closure_16, {});

};
  const obj = {};
  Object.defineProperty(obj, "DefaultNavigator", { get: function DefaultNavigator() {

  return closure_19;

}, set: undefined });
  Object.defineProperty(obj, "Navigator", { get: function Navigator() {

  return closure_14;

}, set: undefined });
  Object.defineProperty(obj, "NavigatorContext", { get: function NavigatorContext() {

  return closure_13;

}, set: undefined });
  Object.defineProperty(obj, "Slot", { get: function Slot() {

  return closure_17;

}, set: undefined });
  Object.defineProperty(obj, "useNavigatorContext", { get: function useNavigatorContext() {

  return closure_15;

}, set: undefined });
  for (const key10031 in obj) {
    let tmp4 = key10031;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10031).get;
    let definePropertyResult1 = defineProperty(exports, key10031, obj1);
    continue;
  }
  class SlotContent {
    constructor(global) {
      state = global.state;
      tmp = state.routes[state.index];
      key = undefined;
      descriptors = global.descriptors;
      if (tmp != null) {
        key = tmp.key;
      }
      tmp3 = null;
      if (key) {
        obj = descriptors[key];
        renderResult = undefined;
        if (obj != null) {
          renderResult = obj.render();
        }
        if (renderResult > null) {
          renderResult = null;
        }
        tmp3 = renderResult;
      }
      return tmp3;
    }
  }
  closure_4 = require(612);
  closure_5 = require(615);
  const _module = require(618);
  closure_6 = _module;
  closure_7 = require(876);
  closure_8 = require(633);
  closure_9 = require(616);
  const _module1 = require(875);
  closure_10 = require(894);
  const _module2 = require(942);
  closure_11 = _module2;
  const obj3 = closure_3();
  closure_13 = obj3.createContext(null);
  closure_16 = _module1.createStandardRouterNavigator(SlotContent, _module.StackRouter, { activityDefaultThreshold: 1 });
  Navigator.Slot = NavigatorSlot;
  Navigator.useContext = useNavigatorContext;
  Navigator.Screen = _module2.Screen;
}
