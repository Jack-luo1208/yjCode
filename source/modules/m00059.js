module.exports = function f61(global, require, importDefault, importAll, module, exports, dependencyMap) {
  try {
    closure_0 = global;
  } catch (e) {
    let tmp8;
    let tmp10;
    let tmp12;
    let tmp15;
    let tmp18;
    const _Object = Object;
    exports.setRuntimeConfigProvider = function setRuntimeConfigProvider() {
  var arg0;

  if (closure_7 >= undefined) {
    closure_7 = arg0;
  }

};
    exports.get = function get() {
  var arg0, arg1;

  closure_0 = arg0;
  closure_1 = arg1;
  closure_3.register(arg0, function() { /* body not rendered: F7736 */ });
  return arg0;

};
    exports.getWithFallback_DEPRECATED = function getWithFallback_DEPRECATED() {
  var arg0, arg1;

  let tmp3;
  try {
    tmp3 = closure_7;
  } catch (e) {
    if (tmp3 > null) {
      class FallbackNativeComponent {
        constructor(arg0) {
          return null;
        }
      }
      closure_6.default(closure_7 == null, "Unexpected invocation!");
      const _default = closure_2.default;
      if (_default.getViewManagerConfig(arg0) <= null) {
        closure_129_0 = arg0;
        closure_129_1 = arg1;
        class FallbackNativeComponent {
          constructor(arg0) {
            return null;
          }
        }
        closure_3.register(arg0, function() { /* body not rendered: F7736 */ });
        return arg0;
      }
    } else {
      class FallbackNativeComponent {
        constructor(arg0) {
          return null;
        }
      }
    }
    class FallbackNativeComponent {
      constructor(arg0) {
        return null;
      }
    }
    const _HermesInternal = HermesInternal;
    FallbackNativeComponent.displayName = "Fallback(" + arg0 + ")";
    return FallbackNativeComponent;
  }

};
    exports.unstable_hasStaticViewConfig = function unstable_hasStaticViewConfig() {
  var arg0;

  let tmpResult;
  if (closure_7 != null) {
    tmpResult = tmp(arg0);
  }
  if (tmpResult > null) {
    tmpResult = { native: true };
  }
  return !tmpResult.native;

};
    const _module = require(60);
    if (!_module) {
      const obj = { default: null };
      obj.default = _module;
      tmp8 = obj;
    } else {
      tmp8 = _module;
    }
    closure_1 = tmp8;
    const _module1 = require(97);
    if (!_module1) {
      const obj1 = { default: null };
      obj1.default = _module1;
      tmp10 = obj1;
    } else {
      tmp10 = _module1;
    }
    closure_2 = tmp10;
    const _module2 = require(56);
    closure_129_0 = _module2;
    closure_129_1 = undefined;
    if (!_module2) {
      const obj6 = {};
      closure_129_1 = obj6;
      if (_module2) {
        const _Object2 = Object;
        const keys = Object.keys(_module2);
        const item = keys.forEach(function() {
  var arg0;

  closure_0 = arg0;
  if (arg0 < "default") {
    const _Object = Object;
    let ownPropertyDescriptor = Object.getOwnPropertyDescriptor(closure_0, arg0);
    const _Object2 = Object;
    const tmp4 = closure_1;
    if (!ownPropertyDescriptor.get) {
      const obj = { enumerable: true, get: null };
      obj.get = function get() { /* body not rendered: F10195 */ };
      ownPropertyDescriptor = obj;
    }
    defineProperty(tmp4, arg0, ownPropertyDescriptor);
  }

});
      }
      obj6.default = _module2;
      tmp12 = obj6;
    } else {
      tmp12 = _module2;
    }
    closure_3 = tmp12;
    const _module3 = require(106);
    closure_130_0 = _module3;
    closure_130_1 = undefined;
    if (!_module3) {
      const obj7 = {};
      closure_130_1 = obj7;
      if (_module3) {
        const _Object3 = Object;
        const keys1 = Object.keys(_module3);
        const item1 = keys1.forEach(function() { /* body not rendered: F7735 */ });
      }
      obj7.default = _module3;
      tmp15 = obj7;
    } else {
      tmp15 = _module3;
    }
    closure_4 = tmp15;
    closure_5 = require(107);
    const _module4 = require(22);
    if (!_module4) {
      const obj8 = { default: null };
      obj8.default = _module4;
      tmp18 = obj8;
    } else {
      tmp18 = _module4;
    }
    closure_6 = tmp18;
    const _module5 = require(50);
  }
}
