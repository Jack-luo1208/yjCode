module.exports = function f896(global, require, importDefault, importAll, module, exports, dependencyMap) {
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
      const obj = closure_25(undefined);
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
  closure_25 = function _getRequireWildcardCache() {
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
    closure_25 = function _getRequireWildcardCache() {
  var arg0;

  return arg0 ? closure_1 : closure_0;

};
    if (arg0) {
      tmp = weakMap1;
    }
    return tmp;
  }

};
  closure_26 = function useSortedScreens() {
  var arg0;

  let items3;
  let map = arg1;
  if (arg1 >= undefined) {
    const _Map = Map;
    const self = this;
    const self2 = this;
    map = new Map();
  }
  closure_0 = map;
  closure_1 = undefined;
  const obj = closure_4;
  const routeNode = closure_4.useRouteNode();
  let children;
  if (routeNode != null) {
    children = routeNode.children;
  }
  if (children > null) {
    children = [];
  }
  if (children.length) {
    let mapped1;
    let items = arg0;
    const validInitialRouteName = closure_18.getValidInitialRouteName(routeNode);
    closure_129_0 = children;
    if (arg0 >= undefined) {
      items = [];
    }
    closure_129_1 = undefined;
    let length;
    if (items != null) {
      length = items.length;
    }
    if (length) {
      const items1 = [];
      HermesBuiltin.applyArguments(children, 0);
      closure_129_1 = items1;
      const mapped = items.map(function() { /* body not rendered: F9255 */ });
      const _Boolean = Boolean;
      const found = mapped.filter(Boolean);
      const push = found.push;
      const sorted = items1.sort(obj.sortRoutesWithInitial(validInitialRouteName));
      const items2 = [];
      HermesBuiltin.applyArguments(sorted.map(function() { /* body not rendered: F9256 */ }), 0);
      HermesBuiltin.applyWithNewTarget(items2, found);
      mapped1 = found;
    } else {
      const sorted1 = children.sort(obj.sortRoutesWithInitial(validInitialRouteName));
      mapped1 = sorted1.map(() => { /* body not rendered: F9254 */ });
    }
    items3 = mapped1;
  } else {
    items3 = [];
  }
  closure_1 = items3;
  const items4 = [, ];
  items4[0] = items3;
  items4[1] = map;
  const _default = closure_3().default;
  return _default.useMemo(() => { /* body not rendered: F9257 */ }, items4);

};
  closure_28 = function getQualifiedRouteComponent() {
  var arg0;

  let SuspenseFallback;
  let unstable_settings;
  closure_0 = arg0;
  const obj = closure_27;
  if (closure_27.has(arg0)) {
    return obj.get(arg0);
  } else {
    let obj6;
    const route = arg0.loadRoute();
    closure_129_1 = undefined;
    closure_129_2 = undefined;
    closure_129_0 = arg0;
    const ErrorBoundary = route.ErrorBoundary;
    closure_129_1 = ErrorBoundary;
    ({ SuspenseFallback, unstable_settings } = route);
    const obj1 = {};
    const arraySpreadResult = HermesBuiltin.arraySpread(obj1, route, Object.assign({ ErrorBoundary: 0, SuspenseFallback: 0, unstable_settings: 0 }));
    closure_129_2 = arraySpreadResult;
    closure_129_3 = undefined;
    let screenErrorBoundary;
    if (unstable_settings != null) {
      screenErrorBoundary = unstable_settings.screenErrorBoundary;
    }
    closure_129_3 = screenErrorBoundary;
    if (ErrorBoundary) {
      const obj5 = { default: null, SuspenseFallback: null };
      const _default2 = closure_3().default;
      obj5.default = _default2.forwardRef(() => { /* body not rendered: F9258 */ });
      obj5.SuspenseFallback = SuspenseFallback;
      obj6 = obj5;
    } else {
      obj6 = { default: null, SuspenseFallback: null };
      obj6.default = arraySpreadResult.default;
      obj6.SuspenseFallback = SuspenseFallback;
    }
    closure_1 = obj6.default;
    let SuspenseFallback1;
    if (arg0.type >= "layout") {
      SuspenseFallback1 = obj6.SuspenseFallback;
    }
    class BaseRoute {
      constructor(arg0) {
        route = arg0.route;
        closure_0 = route;
        navigation = arg0.navigation;
        closure_1 = navigation;
        arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ route: 0, navigation: 0 }));
        closure_2 = undefined;
        closure_3 = undefined;
        closure_4 = undefined;
        currentRouteInfo = closure_6.useCurrentRouteInfo();
        closure_2 = currentRouteInfo;
        tmp4 = closure_4;
        useResult = closure_3().use(closure_4.SuspenseFallbackContext);
        useResult1 = closure_3().use(closure_4.ScreenErrorBoundaryContext);
        tmp7 = closure_0;
        guardRedirect = closure_7.useGuardRedirect(closure_0.route);
        tmp9 = guardRedirect !== undefined;
        closure_3 = tmp9;
        tmp10 = closure_0.type === "route";
        closure_4 = tmp10;
        items = [, , ];
        items[0] = tmp9;
        items[1] = tmp10;
        items[2] = currentRouteInfo;
        memo = closure_3().useMemo(() => { /* body not rendered: F10750 */ }, items);
        tmp12 = closure_2;
        SuspenseFallback = closure_2;
        if (closure_2 > null) {
          SuspenseFallback = useResult;
        }
        if (SuspenseFallback > null) {
          tmp13 = closure_23;
          SuspenseFallback = closure_23.SuspenseFallback;
        }
        tmp14 = useResult;
        if (tmp7.type >= "layout") {
          if (tmp12 > null) {
            tmp12 = useResult;
          }
          tmp14 = tmp12;
        }
        items1 = [];
        items1[0] = navigation;
        effect = closure_3().useEffect(() => {

  return closure_1.addListener("transitionEnd", function() { /* body not rendered: F11154 */ });

}, items1);
        key = undefined;
        if (route != null) {
          key = route.key;
        }
        tmp17 = !key;
        jsx = closure_2().jsx;
        if (tmp9) {
          obj1 = { node: null, params: null, children: null };
          obj1.node = tmp7;
          params = undefined;
          Route2 = tmp4.Route;
          if (route != null) {
            params = route.params;
          }
          obj1.params = params;
          if (guardRedirect <= null) {
            tmp51 = closure_2;
            tmp52 = closure_8;
            obj15 = { href: null };
            obj15.href = guardRedirect;
            jsxResult = closure_2().jsx(closure_8.Redirect, obj15);
          } else {
            tmp48 = closure_2;
            tmp49 = closure_29;
            jsxResult = closure_2().jsx(closure_29, {});
          }
          obj1.children = jsxResult;
          return jsx(Route2, obj1);
        } else {
          tmp18 = closure_3;
          obj = {};
          tmp19 = obj;
          tmp20 = arraySpreadResult;
          arraySpreadResult1 = HermesBuiltin.arraySpread(obj, arraySpreadResult);
          obj.segment = tmp7.route;
          jsxResult1 = jsx(closure_3, obj);
          jsxResult2 = jsxResult1;
          if (useResult1) {
            jsxResult2 = jsxResult1;
            if (tmp10) {
              tmp24 = closure_2;
              tmp25 = closure_24;
              obj16 = { catch: null, children: null };
              obj16.catch = useResult1;
              obj16.children = jsxResult1;
              jsxResult2 = closure_2().jsx(closure_24.Try, obj16);
            }
          }
          tmp26 = closure_2;
          obj17 = { node: null, params: null, children: null };
          obj17.node = tmp7;
          params1 = undefined;
          jsx2 = closure_2().jsx;
          Route = tmp4.Route;
          if (route != null) {
            params1 = route.params;
          }
          obj17.params = params1;
          tmp28 = closure_2;
          obj18 = { value: null, children: null };
          obj18.value = tmp14;
          jsxResult3 = memo;
          jsxs = closure_2().jsxs;
          SuspenseFallbackContext = tmp4.SuspenseFallbackContext;
          if (memo) {
            tmp30 = closure_2;
            tmp31 = closure_11;
            obj19 = { path: null };
            obj19.path = memo;
            jsxResult3 = closure_2().jsx(closure_11.LoaderRouteLifecycle, obj19);
          }
          items2 = [, , ];
          items2[0] = jsxResult3;
          tmp32 = closure_15;
          jsxResult4 = closure_15.isEnabled() && tmp10 && !tmp17;
          if (jsxResult4) {
            tmp34 = closure_2;
            tmp35 = closure_30;
            obj20 = { navigation: null, screenId: null };
            obj20.navigation = navigation;
            obj20.screenId = route.key;
            jsxResult4 = closure_2().jsx(closure_30, obj20);
          }
          items2[1] = jsxResult4;
          tmp36 = closure_2;
          tmp37 = closure_10;
          obj21 = { route: null, children: null };
          obj21.route = route;
          tmp38 = closure_2;
          jsxs2 = closure_2().jsxs;
          ZoomTransitionTargetContextProvider = closure_10.ZoomTransitionTargetContextProvider;
          tmp39 = closure_9;
          obj22 = { route: null };
          obj22.route = route;
          items3 = [, ];
          items3[0] = closure_2().jsx(closure_9.ZoomTransitionEnabler, obj22);
          tmp40 = closure_2;
          tmp41 = closure_3;
          jsx3 = closure_2().jsx;
          combined = undefined;
          Suspense = closure_3().default.Suspense;
          if (route) {
            tmp43 = globalThis;
            _HermesInternal = HermesInternal;
            str = ")";
            str2 = "Route(";
            combined = "Route(" + route.name + ")";
          }
          obj23 = { name: null, fallback: null, children: null };
          obj23.name = combined;
          tmp44 = closure_2;
          route1 = { route: null, params: null };
          route1.route = tmp7.contextKey;
          params2 = undefined;
          jsx4 = closure_2().jsx;
          if (route != null) {
            params2 = route.params;
          }
          if (params2 > null) {
            params2 = {};
          }
          route1.params = params2;
          obj23.fallback = jsx4(SuspenseFallback, route1);
          tmp45 = closure_2;
          tmp46 = closure_22;
          element = { type: null, children: null };
          element.type = tmp7.type;
          element.children = jsxResult2;
          obj23.children = closure_2().jsx(closure_22.RouteActivity, element);
          items3[1] = jsx3(Suspense, obj23);
          obj21.children = items3;
          items2[2] = jsxs2(ZoomTransitionTargetContextProvider, obj21);
          obj18.children = items2;
          obj17.children = jsxs(SuspenseFallbackContext, obj18);
          return jsx2(Route, obj17);
        }
      }
    }
    closure_2 = SuspenseFallback1;
    closure_3 = function WrappedScreenComponent() { /* body not rendered: F9260 */ };
    const result = obj.set(arg0, BaseRoute);
    return BaseRoute;
  }

};
  closure_29 = function AllRoutesProtectedWarning() {

  let isFocused;
  let tmp3;
  try {
    isFocused = closure_19.useIsFocused();
    tmp3 = closure_3;
  } catch (e) {
    const items = [];
    items[0] = isFocused;
    const effect = tmp3().useEffect(function() { /* body not rendered: F9261 */ }, items);
    return null;
  }

};
  closure_30 = function AnalyticsListeners() {
  var arg0;

  const navigation = arg0.navigation;
  closure_0 = navigation;
  const screenId = arg0.screenId;
  closure_1 = screenId;
  closure_2 = undefined;
  closure_3 = undefined;
  closure_4 = undefined;
  closure_5 = undefined;
  closure_6 = undefined;
  const _default = closure_3().default;
  closure_2 = _default.useRef(false);
  const _default2 = closure_3().default;
  closure_3 = _default2.useRef(true);
  const currentRouteInfo = closure_6.useCurrentRouteInfo();
  closure_4 = currentRouteInfo;
  const isFocused = closure_19.useIsFocused();
  closure_5 = isFocused;
  const _default3 = closure_3().default;
  closure_6 = _default3.useEffectEvent(() => { /* body not rendered: F9262 */ });
  const effect = closure_3().useEffect(function() {

  if (!closure_2.current) {
    tmp.current = true;
    closure_6();
  }

}, []);
  let params;
  const useEffect = closure_3().useEffect;
  if (currentRouteInfo != null) {
    params = currentRouteInfo.params;
  }
  const items = [, , , ];
  items[0] = params;
  let pathname;
  if (currentRouteInfo != null) {
    pathname = currentRouteInfo.pathname;
  }
  items[1] = pathname;
  let segments;
  if (currentRouteInfo != null) {
    segments = currentRouteInfo.segments;
  }
  items[2] = segments;
  items[3] = screenId;
  const effect1 = useEffect(() => {

  return closure_4 ? (() => { /* body not rendered: F10752 */ }) : (function() { /* body not rendered: F10753 */ });

}, items);
  const items1 = [, , , , ];
  items1[0] = isFocused;
  let pathname1;
  const useEffect2 = closure_3().useEffect;
  if (currentRouteInfo != null) {
    pathname1 = currentRouteInfo.pathname;
  }
  items1[1] = pathname1;
  let params1;
  if (currentRouteInfo != null) {
    params1 = currentRouteInfo.params;
  }
  items1[2] = params1;
  let segments1;
  if (currentRouteInfo != null) {
    segments1 = currentRouteInfo.segments;
  }
  items1[3] = segments1;
  items1[4] = screenId;
  const effect2 = useEffect2(function() { /* body not rendered: F9265 */ }, items1);
  const items2 = [, , , , ];
  items2[0] = navigation;
  let pathname2;
  const useEffect3 = closure_3().useEffect;
  if (currentRouteInfo != null) {
    pathname2 = currentRouteInfo.pathname;
  }
  items2[1] = pathname2;
  let params2;
  if (currentRouteInfo != null) {
    params2 = currentRouteInfo.params;
  }
  items2[2] = params2;
  let segments2;
  if (currentRouteInfo != null) {
    segments2 = currentRouteInfo.segments;
  }
  items2[3] = segments2;
  items2[4] = screenId;
  const effect3 = useEffect3(() => {

  try {
    const tmp = closure_4;
    if (!tmp) {
      return () => { /* body not rendered: F10757 */ };
    }
  } catch (e) {
    closure_0 = closure_0.addListener("focus", function() { /* body not rendered: F10754 */ });
    closure_1 = closure_0.addListener("blur", function() { /* body not rendered: F10755 */ });
    return () => {

  closure_0();
  closure_1();

};
  }

}, items2);
  return null;

};
  closure_31 = function screenOptionsFactory() { /* body not rendered: F6221 */ };
  closure_32 = function routeToScreen() {
  var arg0;

  let getId;
  let options;
  closure_0 = arg0;
  let obj = arg1;
  if (arg1 >= undefined) {
    obj = {};
  }
  ({ options, getId } = obj);
  const obj1 = {};
  const arraySpreadResult = HermesBuiltin.arraySpread({}, obj, Object.assign({ options: 0, getId: 0 }));
  const createElement = closure_3().createElement;
  const Screen = closure_16.Screen;
  HermesBuiltin.arraySpread(obj1, arraySpreadResult);
  ({ route: obj2.name, route: obj2.key } = arg0);
  obj1.getId = getId;
  obj1.routeSource = arg3;
  closure_129_0 = arg0;
  closure_129_1 = options;
  closure_129_2 = arg2;
  obj1.options = function options() {
  var arg0;

  const obj = closure_0;
  let tmp2 = null;
  if (closure_0.generated) {
    const route = obj.loadRoute();
    let getNavOptions;
    if (route != null) {
      getNavOptions = route.getNavOptions;
    }
    tmp2 = getNavOptions;
  }
  let tmp2Result = tmp2;
  if (typeof tmp2 === "function") {
    tmp2Result = tmp2(arg0);
  }
  const tmp6 = closure_1;
  let tmp7 = closure_1;
  if (typeof closure_1 === "function") {
    let tmp6Result;
    if (tmp6 != null) {
      tmp6Result = tmp6(arg0);
    }
    tmp7 = tmp6Result;
  }
  const obj1 = {};
  HermesBuiltin.arraySpread(obj1, tmp2Result);
  HermesBuiltin.arraySpread(obj1, tmp7);
  if (obj.internal) {
    obj1.hidden = true;
  } else {
    const tmp11 = closure_2;
  }
  return obj1;

};
  obj1.getComponent = function getComponent() { /* body not rendered: F9268 */ };
  return createElement(Screen, obj1);

};
  const obj = {};
  Object.defineProperty(obj, "getQualifiedRouteComponent", { get: function getQualifiedRouteComponent() {

  return closure_28;

}, set: undefined });
  Object.defineProperty(obj, "getSingularId", { get: function getSingularId() {

  return closure_20.getSingularId;

}, set: undefined });
  Object.defineProperty(obj, "routeToScreen", { get: function routeToScreen() {

  return closure_32;

}, set: undefined });
  Object.defineProperty(obj, "screenOptionsFactory", { get: function screenOptionsFactory() {

  return closure_31;

}, set: undefined });
  Object.defineProperty(obj, "useSortedScreens", { get: function useSortedScreens() {

  return closure_26;

}, set: undefined });
  for (const key10032 in obj) {
    let tmp3 = key10032;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10032).get;
    let definePropertyResult1 = defineProperty(exports, key10032, obj1);
    continue;
  }
  closure_4 = require(612);
  closure_5 = require(882);
  closure_6 = require(895);
  closure_7 = require(615);
  closure_8 = require(897);
  closure_9 = require(899);
  closure_10 = require(900);
  closure_11 = require(901);
  closure_12 = require(907);
  closure_13 = require(613);
  closure_14 = require(627);
  closure_15 = require(712);
  closure_16 = require(885);
  closure_17 = require(633);
  closure_18 = require(616);
  closure_19 = require(909);
  closure_20 = require(908);
  closure_21 = require(910);
  closure_22 = require(934);
  closure_23 = require(936);
  closure_24 = require(937);
  const weakMap = new WeakMap();
  closure_27 = weakMap;
}
