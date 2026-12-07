module.exports = function f1019(global, require, importDefault, importAll, module, exports, dependencyMap) {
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

  let tmp2;
  const tmp = closure_0(closure_1[1]);
  if (!tmp) {
    const obj = { default: null };
    obj.default = tmp;
    tmp2 = obj;
  } else {
    tmp2 = tmp;
  }
  closure_129_0 = tmp2;
  closure_3 = function _react() {

  return closure_0;

};
  return tmp2;

};
  closure_4 = function _reactnative() {

  const tmp = closure_0(closure_1[2]);
  closure_129_0 = tmp;
  closure_4 = function _reactnative() {

  return closure_0;

};
  return tmp;

};
  closure_13 = function InitialStateNavigationContainer() {
  var arg0;

  let containerRef;
  let initialState;
  let ref;
  let routeNode;
  ({ initialState, linking: closure_0, containerRef } = arg0);
  closure_1 = containerRef;
  ({ routeNode, ref } = arg0);
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ initialState: 0, linking: 0, routeNode: 0, containerRef: 0, ref: 0 }));
  let tmp3 = typeof initialState === "object";
  if (typeof initialState === "object") {
    tmp3 = initialState !== null;
  }
  if (tmp3) {
    tmp3 = "then" in initialState;
  }
  if (tmp3) {
    tmp3 = typeof initialState.then === "function";
  }
  let useResult = initialState;
  if (tmp3) {
    const _default = closure_3().default;
    useResult = _default.use(initialState);
  }
  const _default2 = closure_3().default;
  const imperativeHandle = _default2.useImperativeHandle(ref, function() {

  return closure_1.current;

});
  const _default3 = closure_3().default;
  const effect = _default3.useEffect(() => {

  if (closure_1.current) {
    const obj = {};
    const current = tmp.current;
    const set = globalThis.REACT_NAVIGATION_DEVTOOLS.set;
    Object.defineProperty(obj, "linking", { get: function linking() { /* body not rendered: F10806 */ }, set: undefined });
    const result = set(current, obj);
  }

});
  if (useResult >= undefined) {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("Linking did not produce an initial navigation state. Expo Router always seeds a complete initial state before rendering the navigation container, so this is most likely a bug in expo-router. Please report it at https://github.com/expo/expo/issues.");
    throw error;
  } else {
    const obj = {};
    const jsx = closure_2().jsx;
    const BaseNavigationContainer = closure_6.BaseNavigationContainer;
    HermesBuiltin.arraySpread(obj, arraySpreadResult);
    obj.initialState = useResult;
    obj.UNSTABLE_routeNode = routeNode;
    obj.ref = containerRef;
    return jsx(BaseNavigationContainer, obj);
  }

};
  const obj = { enumerable: true, get() {

  return closure_14;

} };
  Object.defineProperty(exports, "NavigationContainer", obj);
  closure_5 = require(1018);
  closure_6 = require(1019);
  closure_7 = require(633);
  closure_8 = require(664);
  closure_9 = require(668);
  closure_10 = require(1058);
  closure_11 = require(1059);
  closure_12 = require(667);
  const weakMap = new WeakMap();
  globalThis.REACT_NAVIGATION_DEVTOOLS = weakMap;
  closure_14 = function NavigationContainerInner() {
  var arg0;

  let tmp15;
  let direction = arg0.direction;
  if (direction >= undefined) {
    const I18nManager = closure_4().I18nManager;
    let str = "ltr";
    if (I18nManager.getConstants().isRTL) {
      str = "rtl";
    }
    direction = str;
  }
  let DefaultTheme = arg0.theme;
  if (DefaultTheme >= undefined) {
    DefaultTheme = closure_7.DefaultTheme;
  }
  const linking = arg0.linking;
  closure_129_0 = linking;
  let fallback = arg0.fallback;
  if (fallback >= undefined) {
    fallback = null;
  }
  const ref = arg0.ref;
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ direction: 0, theme: 0, linking: 0, fallback: 0, ref: 0 }));
  const _default = closure_3().default;
  const useResult = _default.use(closure_5.RouterConfigContext);
  let config;
  if (linking != null) {
    config = linking.config;
  }
  if (config) {
    closure_12.validatePathConfig(linking.config);
  }
  const _default2 = closure_3().default;
  const ref1 = _default2.useRef(null);
  const backButton = closure_10.useBackButton(ref1);
  const obj = { prefixes: [] };
  const useLinking = closure_11.useLinking;
  HermesBuiltin.arraySpread(obj, linking);
  const getInitialState = useLinking(ref1, obj).getInitialState;
  const items = [];
  items[0] = linking;
  const _default3 = closure_3().default;
  const memo = _default3.useMemo(() => {

  return { options: closure_0 };

}, items);
  const _default4 = closure_3().default;
  const state = _default4.useState(getInitialState);
  [tmp15] = state;
  const jsx = closure_2().jsx;
  const obj1 = { fallback: null, children: null };
  const Suspense = closure_3().default.Suspense;
  obj1.fallback = closure_2().jsx(closure_7.ThemeProvider, { value: DefaultTheme, children: fallback });
  const obj6 = { value: direction, children: null };
  const jsx2 = closure_2().jsx;
  const Provider = closure_7.LocaleDirContext.Provider;
  const obj7 = { value: memo, children: null };
  const jsx3 = closure_2().jsx;
  const Provider2 = closure_7.LinkingContext.Provider;
  const obj8 = {};
  const jsx4 = closure_2().jsx;
  HermesBuiltin.arraySpread(obj8, arraySpreadResult);
  obj8.initialState = tmp15;
  obj8.linking = linking;
  obj8.theme = DefaultTheme;
  let routeNode;
  const tmp16 = closure_13;
  if (useResult != null) {
    routeNode = useResult.routeNode;
  }
  obj8.routeNode = routeNode;
  obj8.containerRef = ref1;
  obj8.ref = ref;
  obj7.children = jsx4(tmp16, obj8);
  obj6.children = jsx3(Provider2, obj7);
  obj1.children = jsx2(Provider, obj6);
  return jsx(Suspense, obj1);

};
}
