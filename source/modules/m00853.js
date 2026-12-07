module.exports = function f855(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let height;
  let size1;
  let width;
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
      const obj = closure_8(undefined);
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
  closure_8 = function _getRequireWildcardCache() {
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
    closure_8 = function _getRequireWildcardCache() {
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
  const obj = { enumerable: true, get() {

  return closure_10;

} };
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
