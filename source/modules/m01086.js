module.exports = function f1088(global, require, importDefault, importAll, module, exports, dependencyMap) {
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
      const obj = closure_7(undefined);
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
  closure_4 = function _reactnative() {

  const tmp = closure_0(closure_1[2]);
  closure_129_0 = tmp;
  closure_4 = function _reactnative() {

  return closure_0;

};
  return tmp;

};
  closure_7 = function _getRequireWildcardCache() {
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
    closure_7 = function _getRequireWildcardCache() {
  var arg0;

  return arg0 ? closure_1 : closure_0;

};
    if (arg0) {
      tmp = weakMap1;
    }
    return tmp;
  }

};
  closure_8 = function ExperimentalStackView() {
  var arg0;

  let isPreloaded;
  let state;
  ({ state, emit: closure_0, pop: closure_1, descriptors: closure_2, isPreloaded } = arg0);
  closure_3 = isPreloaded;
  closure_4 = arg0.isRemovalPrevented;
  closure_5 = undefined;
  closure_5 = closure_6.useDismissedRouteError(state, isPreloaded).setNextDismissedKey;
  const jsx = closure_2().jsx;
  const obj = { style: closure_11.container, children: null };
  const View = closure_4().View;
  const obj1 = { children: null };
  const routes = state.routes;
  const jsx2 = closure_2().jsx;
  const Host = closure_5.StackV5.Host;
  obj1.children = routes.map(() => { /* body not rendered: F9781 */ });
  obj.children = jsx2(Host, obj1);
  return jsx(View, obj);

};
  closure_9 = function ScreenView() {
  var arg0;

  let descriptor;
  let isPreloaded;
  let options;
  let preventNativeDismiss;
  let routeKey;
  let routeName;
  try {
  } catch (e) {
    ({ descriptor, options } = arg0);
    ({ routeKey, routeName, isPreloaded, preventNativeDismiss } = arg0);
    const obj = {};
    const arraySpreadResult = HermesBuiltin.arraySpread(obj, arg0, Object.assign({ routeKey: 0, routeName: 0, descriptor: 0, options: 0, isPreloaded: 0, preventNativeDismiss: 0 }));
    const obj2 = closure_3();
    obj2.useRef(false);
    const items = [, ];
    items[0] = options;
    items[1] = routeName;
    const obj3 = closure_3();
    const effect = obj3.useEffect(() => { /* body not rendered: F9782 */ }, items);
    const obj1 = { title: null, hidden: null, transparent: null, backButtonHidden: null };
    obj1.title = options.title;
    let tmp10;
    if (options.headerShown < undefined) {
      tmp10 = !options.headerShown;
    }
    obj1.hidden = tmp10;
    obj1.transparent = options.headerTransparent;
    let tmp11;
    if (options.headerBackVisible < undefined) {
      tmp11 = !options.headerBackVisible;
    }
    obj1.backButtonHidden = tmp11;
    let str = "attached";
    const jsxs = closure_2().jsxs;
    const Screen = closure_5.StackV5.Screen;
    const tmp13 = closure_5;
    if (isPreloaded) {
      str = "detached";
    }
    const obj8 = { activityMode: null, screenKey: null, preventNativeDismiss: null };
    obj8.activityMode = str;
    obj8.screenKey = routeKey;
    obj8.preventNativeDismiss = preventNativeDismiss;
    HermesBuiltin.arraySpread(obj8, arraySpreadResult);
    const jsx = closure_2().jsx;
    const obj9 = { style: null, children: null };
    obj9.style = closure_11.scene;
    const View = closure_4().View;
    obj9.children = descriptor.render();
    const items1 = [, ];
    items1[0] = jsx(View, obj9);
    const obj10 = {};
    const jsx2 = closure_2().jsx;
    const HeaderConfig = tmp13.StackV5.HeaderConfig;
    HermesBuiltin.arraySpread(obj10, obj1);
    items1[1] = jsx2(HeaderConfig, obj10);
    obj8.children = items1;
    return jsxs(Screen, obj8);
  }

};
  closure_10 = function isNoOpOptionValue() { /* body not rendered: F7178 */ };
  const obj = { enumerable: true, get() {

  return closure_8;

} };
  Object.defineProperty(exports, "ExperimentalStackView", obj);
  closure_5 = require(1087);
  closure_6 = require(862);
  new Set(["title", "headerShown", "headerTransparent", "headerBackVisible"]);
  const StyleSheet = closure_4().StyleSheet;
  closure_11 = StyleSheet.create({ container: { flex: 1 }, scene: { flex: 1, backgroundColor: "white" } });
}
