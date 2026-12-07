module.exports = function f353(global, require, importDefault, importAll, module, exports, dependencyMap) {
  try {
    closure_5 = function createAnimatedComponent() {
  var arg0;

  closure_0 = arg0;
  closure_1 = closure_0.default(null);
  const tmp = arg0.displayName || "Anonymous";
  class AnimatedComponent {
    constructor(arg0) {
      ref = arg0.ref;
      closure_129_0 = undefined;
      closure_129_1 = undefined;
      tmp2 = closure_1(HermesBuiltin.arraySpread({}, arg0, Object.assign({ ref: 0 })));
      [tmp3, tmp4] = tmp2;
      ({ passthroughAnimatedPropExplicitValues, style } = tmp3);
      closure_129_0 = style;
      style1 = undefined;
      defaultResult = closure_2_2.default(tmp4, ref);
      if (passthroughAnimatedPropExplicitValues != null) {
        style1 = passthroughAnimatedPropExplicitValues.style;
      }
      closure_129_1 = style1;
      items = [, ];
      items[0] = style1;
      items[1] = style;
      obj = {};
      memo = closure_2_3.useMemo(function() { /* body not rendered: F10341 */ }, items);
      jsx = closure_2_4.jsx;
      arraySpreadResult = HermesBuiltin.arraySpread(obj, tmp3);
      arraySpreadResult1 = HermesBuiltin.arraySpread(obj, passthroughAnimatedPropExplicitValues);
      obj.style = memo;
      obj.ref = defaultResult;
      return jsx(closure_0, obj);
    }
  }
  AnimatedComponent.displayName = "Animated(" + tmp + ")";
  return AnimatedComponent;

};
  } catch (e) {
    let tmp8;
    let tmp10;
    let tmp12;
    const _Object = Object;
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() {

  return closure_5;

};
    Object.defineProperty(exports, "default", obj);
    exports.unstable_createAnimatedComponentWithAllowlist = function unstable_createAnimatedComponentWithAllowlist() {
  var arg0, arg1;

  closure_0 = arg0;
  closure_1 = closure_0.default(arg1);
  const tmp = arg0.displayName || "Anonymous";
  class AnimatedComponent {
    constructor(arg0) {
      ref = arg0.ref;
      closure_129_0 = undefined;
      closure_129_1 = undefined;
      tmp2 = closure_1(HermesBuiltin.arraySpread({}, arg0, Object.assign({ ref: 0 })));
      [tmp3, tmp4] = tmp2;
      ({ passthroughAnimatedPropExplicitValues, style } = tmp3);
      closure_129_0 = style;
      style1 = undefined;
      defaultResult = closure_2_2.default(tmp4, ref);
      if (passthroughAnimatedPropExplicitValues != null) {
        style1 = passthroughAnimatedPropExplicitValues.style;
      }
      closure_129_1 = style1;
      items = [, ];
      items[0] = style1;
      items[1] = style;
      obj = {};
      memo = closure_2_3.useMemo(function() { /* body not rendered: F10341 */ }, items);
      jsx = closure_2_4.jsx;
      arraySpreadResult = HermesBuiltin.arraySpread(obj, tmp3);
      arraySpreadResult1 = HermesBuiltin.arraySpread(obj, passthroughAnimatedPropExplicitValues);
      obj.style = memo;
      obj.ref = defaultResult;
      return jsx(closure_0, obj);
    }
  }
  AnimatedComponent.displayName = "Animated(" + tmp + ")";
  return AnimatedComponent;

};
    const _module = require(352);
    if (!_module) {
      const obj1 = { default: null };
      obj1.default = _module;
      tmp8 = obj1;
    } else {
      tmp8 = _module;
    }
    closure_0 = tmp8;
    const _module1 = require(231);
    if (!_module1) {
      const obj5 = { default: null };
      obj5.default = _module1;
      tmp10 = obj5;
    } else {
      tmp10 = _module1;
    }
    closure_1 = tmp10;
    const _module2 = require(356);
    if (!_module2) {
      const obj6 = { default: null };
      obj6.default = _module2;
      tmp12 = obj6;
    } else {
      tmp12 = _module2;
    }
    closure_2 = tmp12;
    closure_3 = require(50);
    closure_4 = require(227);
  }
}
