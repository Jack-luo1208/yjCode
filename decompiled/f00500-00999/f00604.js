function f604(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _jsxruntime() { /* body not rendered: F4800 */ };
  closure_3 = function _react() { /* body not rendered: F4801 */ };
  closure_12 = function _getRequireWildcardCache() { /* body not rendered: F4802 */ };
  class Navigator {
    constructor(arg0) {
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
  function useNavigatorContext() { /* body not rendered: F4804 */ }
  closure_15 = useNavigatorContext;
  closure_17 = function Slot() { /* body not rendered: F4806 */ };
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
  closure_19 = function DefaultNavigator() { /* body not rendered: F4808 */ };
  const obj = {};
  Object.defineProperty(obj, "DefaultNavigator", { get: function DefaultNavigator() { /* body not rendered: F4809 */ }, set: undefined });
  Object.defineProperty(obj, "Navigator", { get: function Navigator() { /* body not rendered: F4810 */ }, set: undefined });
  Object.defineProperty(obj, "NavigatorContext", { get: function NavigatorContext() { /* body not rendered: F4811 */ }, set: undefined });
  Object.defineProperty(obj, "Slot", { get: function Slot() { /* body not rendered: F4812 */ }, set: undefined });
  Object.defineProperty(obj, "useNavigatorContext", { get: function useNavigatorContext() { /* body not rendered: F4813 */ }, set: undefined });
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
    constructor(arg0) {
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
  closure_4 = require(dependencyMap[3]);
  closure_5 = require(dependencyMap[4]);
  const _module = require(dependencyMap[5]);
  closure_6 = _module;
  closure_7 = require(dependencyMap[6]);
  closure_8 = require(dependencyMap[7]);
  closure_9 = require(dependencyMap[8]);
  const _module1 = require(dependencyMap[9]);
  closure_10 = require(dependencyMap[10]);
  const _module2 = require(dependencyMap[11]);
  closure_11 = _module2;
  const obj3 = closure_3();
  closure_13 = obj3.createContext(null);
  closure_16 = _module1.createStandardRouterNavigator(SlotContent, _module.StackRouter, { activityDefaultThreshold: 1 });
  Navigator.Slot = NavigatorSlot;
  Navigator.useContext = useNavigatorContext;
  Navigator.Screen = _module2.Screen;
}
