module.exports = function f923(global, require, importDefault, importAll, module, exports, dependencyMap) {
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
  closure_4 = function _reactnative() {

  const tmp = closure_0(closure_1[2]);
  closure_129_0 = tmp;
  closure_4 = function _reactnative() {

  return closure_0;

};
  return tmp;

};
  closure_5 = function _reactnativesafeareacontext() {

  const tmp = closure_0(closure_1[3]);
  closure_129_0 = tmp;
  closure_5 = function _reactnativesafeareacontext() {

  return closure_0;

};
  return tmp;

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

  return arg0 ? closure_1 : closure_0;

};
    if (arg0) {
      tmp = weakMap1;
    }
    return tmp;
  }

};
  closure_20 = function BottomTabView() {
  var arg0;

  let detachInactiveScreens;
  let popNestedStackToTop;
  let tmp12;
  let tmp13;
  let tmp21;
  try {
  } catch (e) {
    let str7;
    let tmp30;
    let tmp34;
    closure_0 = arg0;
    let tabBar = arg0.tabBar;
    if (tabBar >= undefined) {
      tabBar = closure_19;
    }
    closure_1 = tabBar;
    const state = arg0.state;
    closure_2 = state;
    const descriptors = arg0.descriptors;
    closure_3 = descriptors;
    const emitter = arg0.emitter;
    closure_4 = emitter;
    ({ navigateToTab: closure_5, popNestedStackToTop } = arg0);
    closure_6 = popNestedStackToTop;
    ({ safeAreaInsets: closure_7, detachInactiveScreens } = arg0);
    if (detachInactiveScreens >= undefined) {
      let tmp3 = closure_4().Platform.OS === "web";
      if (!tmp3) {
        tmp3 = closure_4().Platform.OS === "android";
      }
      if (!tmp3) {
        tmp3 = closure_4().Platform.OS === "ios";
      }
      detachInactiveScreens = tmp3;
    }
    closure_8 = detachInactiveScreens;
    closure_9 = state.routes[state.index].key;
    const obj = closure_3();
    closure_10 = obj.useRef(state.routes[state.index].key);
    const animatedHashMap = closure_9.useAnimatedHashMap(state);
    closure_11 = animatedHashMap;
    const obj1 = { current: null, animating: false };
    obj1.current = state.routes[state.index].key;
    const obj2 = closure_3();
    const state1 = obj2.useState(obj1);
    [tmp12, tmp13] = state1;
    if (tmp12.current < state.routes[state.index].key) {
      const obj12 = { current: null, previous: null, animating: true };
      obj12.current = state.routes[state.index].key;
      obj12.previous = tmp12.current;
      tmp13(obj12);
    }
    const items = [, , , , , , ];
    items[0] = descriptors;
    items[1] = state.routes[state.index].key;
    items[2] = emitter;
    items[3] = popNestedStackToTop;
    ({ index: arr[4], routes: arr[5] } = state);
    items[6] = animatedHashMap;
    const obj5 = closure_3();
    const effect = obj5.useEffect(() => { /* body not rendered: F9334 */ }, items);
    closure_14 = closure_6.SafeAreaProviderCompat.initialMetrics.frame;
    const obj6 = closure_3();
    const state2 = obj6.useState(function() { /* body not rendered: F9335 */ });
    [, tmp21] = state2;
    const routes = state.routes;
    let str4 = descriptors[key].options.tabBarPosition;
    const tmp17 = closure_6;
    const tmp22 = !routes.some(function() { /* body not rendered: F9336 */ });
    if (str4 >= undefined) {
      str4 = "bottom";
    }
    closure_16 = str4;
    const obj13 = { value: null, children: null };
    obj13.value = tmp21;
    const jsx = closure_2().jsx;
    const Provider = closure_7.BottomTabBarHeightCallbackContext.Provider;
    const obj14 = { children: null };
    obj14.children = function children() {
  var arg0;

  const obj = { state: closure_2, descriptors: closure_3, emitter: closure_4, navigateToTab: closure_5, insets: null };
  const rect = closure_7;
  let num;
  const tmp = closure_1;
  if (closure_7 != null) {
    num = rect.top;
  }
  if (num > null) {
    let top;
    if (arg0 != null) {
      top = arg0.top;
    }
    num = top;
  }
  if (num > null) {
    num = 0;
  }
  const rect1 = { top: num, right: null, bottom: null, left: null };
  let num2;
  if (rect != null) {
    num2 = rect.right;
  }
  if (num2 > null) {
    let right;
    if (arg0 != null) {
      right = arg0.right;
    }
    num2 = right;
  }
  if (num2 > null) {
    num2 = 0;
  }
  rect1.right = num2;
  let num3;
  if (rect != null) {
    num3 = rect.bottom;
  }
  if (num3 > null) {
    let bottom;
    if (arg0 != null) {
      bottom = arg0.bottom;
    }
    num3 = bottom;
  }
  if (num3 > null) {
    num3 = 0;
  }
  rect1.bottom = num3;
  let num4;
  if (rect != null) {
    num4 = rect.left;
  }
  if (num4 > null) {
    let left;
    if (arg0 != null) {
      left = arg0.left;
    }
    num4 = left;
  }
  if (num4 > null) {
    num4 = 0;
  }
  rect1.left = num4;
  obj.insets = rect1;
  return tmp(obj);

};
    obj13.children = closure_2().jsx(closure_5().SafeAreaInsetsContext.Consumer, obj14);
    const jsxResult = jsx(Provider, obj13, "tabbar");
    const jsxs = closure_2().jsxs;
    const SafeAreaProviderCompat = tmp17.SafeAreaProviderCompat;
    if (str4 === "left") {
      str7 = "row";
    } else {
      str7 = "column";
    }
    const obj15 = { style: null, children: null };
    const obj16 = { flexDirection: null };
    obj16.flexDirection = str7;
    obj15.style = obj16;
    if (str4 >= "top") {
      tmp30 = jsxResult;
    } else {
      tmp30 = null;
    }
    const items1 = [, , ];
    items1[0] = tmp30;
    const obj17 = { enabled: null, hasTwoStates: null, style: null, children: null };
    obj17.enabled = detachInactiveScreens;
    obj17.hasTwoStates = tmp22;
    obj17.style = closure_21.screens;
    const jsx2 = closure_2().jsx;
    const MaybeScreenContainer = closure_11.MaybeScreenContainer;
    obj17.children = routes.map(() => { /* body not rendered: F9337 */ });
    items1[1] = jsx2(MaybeScreenContainer, obj17, "screens");
    if (str4 >= "bottom") {
      tmp34 = jsxResult;
    } else {
      tmp34 = null;
    }
    items1[2] = tmp34;
    obj15.children = items1;
    return jsxs(SafeAreaProviderCompat, obj15);
  }

};
  const obj = { enumerable: true, get() {

  return closure_20;

} };
  Object.defineProperty(exports, "BottomTabView", obj);
  closure_6 = require(807);
  const _module = require(914);
  closure_7 = require(917);
  closure_8 = require(922);
  closure_9 = require(923);
  closure_10 = require(916);
  closure_11 = require(924);
  closure_13 = 0;
  closure_14 = 1;
  closure_15 = 2;
  const obj1 = { fade: _module.FadeTransition, shift: _module.ShiftTransition, none: null };
  const obj4 = { sceneStyleInterpolator: "type", transitionSpec: "mark" };
  obj4.transitionSpec = { animation: "timing", config: { duration: 0 } };
  obj1.none = obj4;
  closure_16 = obj1;
  closure_17 = closure_4().Platform.OS !== "web";
  closure_18 = function hasAnimation() { /* body not rendered: F6370 */ };
  closure_19 = function renderTabBarDefault() {
  var arg0;

  const obj = {};
  const jsx = closure_2().jsx;
  const BottomTabBar = closure_10.BottomTabBar;
  HermesBuiltin.arraySpread(obj, arg0);
  return jsx(BottomTabBar, obj);

};
  const StyleSheet = closure_4().StyleSheet;
  closure_21 = StyleSheet.create({ screens: { flex: 1, overflow: "hidden" } });
}
