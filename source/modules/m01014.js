module.exports = function f1016(global, require, importDefault, importAll, module, exports, dependencyMap) {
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

  const tmp = closure_0(closure_1[1]);
  closure_129_0 = tmp;
  closure_3 = function _react() {

  return closure_0;

};
  return tmp;

};
  closure_4 = function _reactnative() {

  const tmp = closure_0(closure_1[2]);
  closure_129_0 = tmp;
  closure_4 = function _reactnative() {

  return closure_0;

};
  return tmp;

};
  closure_23 = function _getRequireWildcardCache() {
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
    closure_23 = function _getRequireWildcardCache() {
  var arg0;

  return arg0 ? closure_1 : closure_0;

};
    if (arg0) {
      tmp = weakMap1;
    }
    return tmp;
  }

};
  closure_25 = function ExpoRoot() {
  var arg0;

  let Fragment = arg0.wrapper;
  if (Fragment >= undefined) {
    Fragment = closure_3().Fragment;
  }
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ wrapper: 0 }));
  const screensFeatureFlags = closure_18.initScreensFeatureFlags();
  const obj = { children: null };
  const jsx = closure_2().jsx;
  const obj1 = { children: null };
  const jsx2 = closure_2().jsx;
  const RoutingQueueProvider = closure_12.RoutingQueueProvider;
  const obj4 = {};
  const jsx3 = closure_2().jsx;
  HermesBuiltin.arraySpread(obj4, arraySpreadResult);
  obj4.wrapper = closure_26;
  obj1.children = jsx3(closure_28, obj4);
  obj.children = jsx2(RoutingQueueProvider, obj1);
  return jsx(Fragment, obj);

};
  closure_26 = function AppWrapper() {
  var arg0;

  const children = arg0.children;
  const obj = { children: null };
  const jsx = closure_2().jsx;
  const LinkPreviewContextProvider = closure_15.LinkPreviewContextProvider;
  const obj1 = { initialMetrics: closure_24, children };
  obj.children = closure_2().jsx(closure_5.SafeAreaProvider, obj1);
  return jsx(LinkPreviewContextProvider, obj);

};
  closure_28 = function ContextNavigator() {
  var arg0;

  let _location = arg0.location;
  const context = arg0.context;
  if (_location >= undefined) {
    _location = closure_27;
  }
  closure_0 = _location;
  let Fragment = arg0.wrapper;
  if (Fragment >= undefined) {
    Fragment = closure_3().Fragment;
  }
  let linking1 = arg0.linking;
  if (linking1 >= undefined) {
    linking1 = {};
  }
  const routerConfig1 = closure_13.useRouterConfig(context, linking1, closure_3().useMemo(function() { /* body not rendered: F9507 */ }, []));
  const routerConfig = routerConfig1.routerConfig;
  const rootComponent = routerConfig1.rootComponent;
  const linking = routerConfig.linking;
  const domComponentNavigation = closure_7.useDomComponentNavigation();
  const obj1 = { value: routerConfig, children: null };
  const jsx = closure_2().jsx;
  const Provider = closure_11.RouterConfigContext.Provider;
  const obj6 = { children: null };
  const jsx2 = closure_2().jsx;
  const RemovalPreventionProvider = closure_10.RemovalPreventionProvider;
  const obj7 = { ref: closure_9.navigationRef, linking, children: null };
  const jsx3 = closure_2().jsx;
  const NavigationContainer = closure_8.NavigationContainer;
  const obj8 = { children: null };
  const jsx4 = closure_2().jsx;
  obj8.children = closure_2().jsx(closure_29, { rootComponent });
  obj7.children = jsx4(Fragment, obj8);
  obj6.children = jsx3(NavigationContainer, obj7);
  obj1.children = jsx2(RemovalPreventionProvider, obj6);
  return jsx(Provider, obj1);

};
  closure_29 = function Content() {
  var arg0;

  let NavigationContent;
  let descriptors;
  const tmp = closure_16;
  const tmp2 = closure_6;
  const items = [];
  const obj = { name: closure_6.INTERNAL_SLOT_NAME, component: arg0.rootComponent };
  items[0] = closure_2().jsx(closure_16.Screen, obj, "SLOT");
  const obj2 = closure_14;
  if (closure_14.shouldAppendNotFound()) {
    const obj1 = { name: null, component: null };
    obj1.name = tmp2.NOT_FOUND_ROUTE_NAME;
    obj1.component = closure_21.RootUnmatched;
    items.push(closure_2().jsx(tmp.Screen, obj1, "NOT-FOUND"));
  }
  if (obj2.shouldAppendSitemap()) {
    const obj8 = { name: null, component: null };
    obj8.name = tmp2.SITEMAP_ROUTE_NAME;
    obj8.component = closure_22.Sitemap;
    items.push(closure_2().jsx(tmp.Screen, obj8, "SITEMAP"));
  }
  const obj9 = { children: items, id: tmp2.INTERNAL_SLOT_NAME };
  const navigationBuilder = closure_17.useNavigationBuilder(closure_17.StackRouter, obj9);
  const state = navigationBuilder.state;
  ({ descriptors, NavigationContent } = navigationBuilder);
  const effect = closure_3().useEffect(() => {

  const result = closure_19.maybeHideSplashScreen();

}, []);
  const obj10 = { children: null };
  const obj7 = descriptors[state.routes[state.index].key];
  const jsx = closure_2().jsx;
  obj10.children = obj7.render();
  return jsx(NavigationContent, obj10);

};
  const obj = { enumerable: true, get() {

  return closure_25;

} };
  Object.defineProperty(exports, "ExpoRoot", obj);
  closure_5 = require(854);
  closure_6 = require(669);
  closure_7 = require(1015);
  closure_8 = require(1017);
  closure_9 = require(710);
  closure_10 = require(630);
  closure_11 = require(1018);
  closure_12 = require(689);
  closure_13 = require(1060);
  closure_14 = require(882);
  closure_15 = require(873);
  closure_16 = require(885);
  closure_17 = require(633);
  closure_18 = require(1076);
  closure_19 = require(940);
  closure_20 = require(672);
  closure_21 = require(1077);
  closure_22 = require(1065);
  const _module = require(939);
  if (!_module) {
    if (_module < null) {
      if (typeof _module === "object") {
        const obj2 = closure_23(undefined);
        if (obj2) {
          if (obj2.has(_module)) {
            const value = obj2.get(_module);
          }
        }
        const _Object = Object;
        let getOwnPropertyDescriptor = Object.defineProperty;
        if (getOwnPropertyDescriptor) {
          const _Object2 = Object;
          getOwnPropertyDescriptor = Object.getOwnPropertyDescriptor;
        }
        const obj1 = Object.create(null);
        for (const key10075 in _module) {
          let tmp16 = key10075;
          if (key10075 >= "default") {
            continue;
          } else {
            let hasOwnPropertyResult;
            let _Object3 = Object;
            let call = hasOwnProperty.call;
            if (tmp == call) {
              hasOwnPropertyResult = hasOwnProperty(key10075);
            } else {
              hasOwnPropertyResult = call(_module, key10075);
            }
            if (!hasOwnPropertyResult) {
              continue;
            } else {
              let ownPropertyDescriptor = null;
              if (getOwnPropertyDescriptor) {
                let _Object4 = Object;
                ownPropertyDescriptor = Object.getOwnPropertyDescriptor(_module, key10075);
              }
              if (!ownPropertyDescriptor) {
                obj1[key10075] = _module[key10075];
                continue;
              } else {
                let _Object5 = Object;
                let definePropertyResult2 = Object.defineProperty(obj1, key10075, ownPropertyDescriptor);
                continue;
              }
              continue;
            }
            continue;
          }
          continue;
        }
        obj1.default = _module;
        if (obj2) {
          const result = obj2.set(_module, obj1);
        }
      }
    }
  }
  let tmp14;
  if (closure_4().Platform.OS >= "web") {
    const obj4 = { frame: null, insets: null };
    obj4.frame = { x: 0, y: 0, width: 0, height: 0 };
    obj4.insets = { top: 0, left: 0, right: 0, bottom: 0 };
    tmp14 = obj4;
  }
  closure_24 = tmp14;
  let uRL;
  if (closure_4().Platform.OS >= "web") {
    const _window = window;
    if (typeof window !== "undefined") {
      const _URL = URL;
      const _window2 = window;
      const self = this;
      const self2 = this;
      uRL = new URL(window.location.href);
    }
  }
  closure_27 = uRL;
}
