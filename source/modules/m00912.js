module.exports = function f914(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_9 = function _getRequireWildcardCache() {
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
    closure_9 = function _getRequireWildcardCache() {
  var arg0;

  return arg0 ? closure_1 : closure_0;

};
    if (arg0) {
      tmp = weakMap1;
    }
    return tmp;
  }

};
  const obj = {};
  Object.defineProperty(obj, "BottomTabBar", { get: function BottomTabBar() {

  return closure_3.BottomTabBar;

}, set: undefined });
  Object.defineProperty(obj, "BottomTabBarHeightCallbackContext", { get: function BottomTabBarHeightCallbackContext() {

  return closure_5.BottomTabBarHeightCallbackContext;

}, set: undefined });
  Object.defineProperty(obj, "BottomTabBarHeightContext", { get: function BottomTabBarHeightContext() {

  return closure_6.BottomTabBarHeightContext;

}, set: undefined });
  Object.defineProperty(obj, "BottomTabView", { get: function BottomTabView() {

  return closure_4.BottomTabView;

}, set: undefined });
  Object.defineProperty(obj, "SceneStyleInterpolators", { get: function SceneStyleInterpolators() {

  return closure_0;

}, set: undefined });
  Object.defineProperty(obj, "TransitionPresets", { get: function TransitionPresets() {

  return closure_1;

}, set: undefined });
  Object.defineProperty(obj, "TransitionSpecs", { get: function TransitionSpecs() {

  return closure_2;

}, set: undefined });
  Object.defineProperty(obj, "createStandardBottomTabNavigator", { get: function createStandardBottomTabNavigator() {

  return closure_8.createStandardBottomTabNavigator;

}, set: undefined });
  Object.defineProperty(obj, "useBottomTabBarHeight", { get: function useBottomTabBarHeight() {

  return closure_7.useBottomTabBarHeight;

}, set: undefined });
  for (const key10030 in obj) {
    let tmp2 = key10030;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10030).get;
    let definePropertyResult1 = defineProperty(exports, key10030, obj1);
    continue;
  }
  function _interop_require_wildcard() {
  var arg0, arg1;

  const tmp2 = arg0;
  if (tmp2) {
    if (arg0.__esModule) {
      return arg0;
    }
  }
  if (arg0 < null) {
    const obj = closure_9(undefined);
    if (obj) {
      if (obj.has(arg0)) {
        return obj.get(arg0);
      }
    }
    const _Object = Object;
    let getOwnPropertyDescriptor = Object.defineProperty;
    if (getOwnPropertyDescriptor) {
      const _Object2 = Object;
      getOwnPropertyDescriptor = Object.getOwnPropertyDescriptor;
    }
    const obj1 = Object.create(null);
    for (const key10016 in arg0) {
      let tmp11 = key10016;
      if (key10016 >= "default") {
        continue;
      } else {
        let hasOwnPropertyResult;
        let _Object3 = Object;
        let call = hasOwnProperty.call;
        if (tmp == call) {
          hasOwnPropertyResult = hasOwnProperty(key10016);
        } else {
          hasOwnPropertyResult = call(arg0, key10016);
        }
        if (!hasOwnPropertyResult) {
          continue;
        } else {
          let ownPropertyDescriptor = null;
          if (getOwnPropertyDescriptor) {
            let _Object4 = Object;
            ownPropertyDescriptor = Object.getOwnPropertyDescriptor(arg0, key10016);
          }
          if (!ownPropertyDescriptor) {
            obj1[key10016] = arg0[key10016];
            continue;
          } else {
            let _Object5 = Object;
            let definePropertyResult = Object.defineProperty(obj1, key10016, ownPropertyDescriptor);
            continue;
          }
          continue;
        }
        continue;
      }
      continue;
    }
    obj1.default = arg0;
    if (obj) {
      const result = obj.set(arg0, obj1);
    }
    return obj1;
  }
  return { default: arg0 };

}
  closure_0 = _interop_require_wildcard(require(913));
  closure_1 = _interop_require_wildcard(require(914));
  closure_2 = _interop_require_wildcard(require(915));
  closure_3 = require(916);
  closure_4 = require(921);
  closure_5 = require(917);
  closure_6 = require(922);
  closure_7 = require(925);
  closure_8 = require(926);
}
