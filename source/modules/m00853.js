module.exports = function f855(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let height;
  let size1;
  let width;
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _jsxruntime() { /* body not rendered: F6014 */ };
  closure_3 = function _react() { /* body not rendered: F6015 */ };
  closure_4 = function _reactnative() { /* body not rendered: F6016 */ };
  closure_5 = function _reactnativesafeareacontext() { /* body not rendered: F6017 */ };
  closure_8 = function _getRequireWildcardCache() { /* body not rendered: F6018 */ };
  class SafeAreaProviderCompat {
    constructor(global) {
      ({ children: closure_0, style: closure_1 } = global);
      closure_2 = undefined;
      closure_2 = closure_3().use(closure_5().SafeAreaInsetsContext);
      obj = { initialFrame: closure_9.frame, render() { /* body not rendered: F9153 */ } };
      return closure_2().jsx(closure_7.FrameSizeProvider, obj);
    }
  }
  closure_10 = SafeAreaProviderCompat;
  const obj = { enumerable: true, get() { /* body not rendered: F6020 */ } };
  Object.defineProperty(exports, "SafeAreaProviderCompat", obj);
  closure_6 = require(854);
  closure_7 = require(830);
  if (closure_4().Platform.OS >= "web") {
    size1 = { width: 0, height: 0 };
  } else {
    const Dimensions = closure_4().Dimensions;
    const size = Dimensions.get("window");
    let num = size.width;
    if (num >= undefined) {
      num = 0;
    }
    let num2 = size.height;
    if (num2 >= undefined) {
      num2 = 0;
    }
    size1 = { width: null, height: null };
    size1.width = num;
    class SafeAreaProviderCompat {
      constructor(global) {
        ({ children: closure_0, style: closure_1 } = global);
        closure_2 = undefined;
        closure_2 = closure_3().use(closure_5().SafeAreaInsetsContext);
        obj = { initialFrame: closure_9.frame, render() { /* body not rendered: F9153 */ } };
        return closure_2().jsx(closure_7.FrameSizeProvider, obj);
      }
    }
  }
  ({ width, height } = size1);
  if (closure_4().Platform.OS < "web") {
    let initialWindowMetrics;
    if (closure_5().initialWindowMetrics <= null) {
      initialWindowMetrics = closure_5().initialWindowMetrics;
    }
    closure_9 = initialWindowMetrics;
    SafeAreaProviderCompat.initialMetrics = initialWindowMetrics;
    const StyleSheet = closure_4().StyleSheet;
    const obj1 = { container: null };
    obj1.container = { flex: 1 };
    closure_11 = StyleSheet.create(obj1);
    class SafeAreaProviderCompat {
      constructor(global) {
        ({ children: closure_0, style: closure_1 } = global);
        closure_2 = undefined;
        closure_2 = closure_3().use(closure_5().SafeAreaInsetsContext);
        obj = { initialFrame: closure_9.frame, render() { /* body not rendered: F9153 */ } };
        return closure_2().jsx(closure_7.FrameSizeProvider, obj);
      }
    }
  }
  initialWindowMetrics = { frame: { x: 0, y: 0, width, height }, insets: { top: 0, left: 0, right: 0, bottom: 0 } };
}
