module.exports = function f335(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let defineProperty;
  try {
    const _Object = Object;
    defineProperty = Object.defineProperty;
  } catch (e) {
    let obj2;
    let size;
    let obj12;
    defineProperty(exports, "__esModule", { value: true });
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() {

  return closure_4;

};
    Object.defineProperty(exports, "default", obj);
    exports.allowInterpolationParam = function allowInterpolationParam() {
  var arg0;

  try {
  } catch (e) {
    closure_3[arg0] = true;
  }

};
    exports.allowStyleProp = function allowStyleProp() {
  var arg0;

  try {
  } catch (e) {
    closure_1[arg0] = true;
  }

};
    exports.allowTransformProp = function allowTransformProp() {
  var arg0;

  closure_2[arg0] = true;

};
    exports.isSupportedColorStyleProp = function isSupportedColorStyleProp() {
  var arg0;

  let hasOwnProperty;
  try {
    hasOwnProperty = closure_0.hasOwnProperty;
  } catch (e) {
    return hasOwnProperty(arg0);
  }

};
    exports.isSupportedInterpolationParam = function isSupportedInterpolationParam() {
  var arg0;

  let hasOwnProperty;
  try {
    hasOwnProperty = closure_3.hasOwnProperty;
  } catch (e) {
    return hasOwnProperty(arg0);
  }

};
    exports.isSupportedStyleProp = function isSupportedStyleProp() {
  var arg0;

  return closure_1.hasOwnProperty(arg0);

};
    exports.isSupportedTransformProp = function isSupportedTransformProp() {
  var arg0;

  return closure_2.hasOwnProperty(arg0);

};
    const _module = require(18);
    closure_129_0 = _module;
    closure_129_1 = undefined;
    if (!_module) {
      const obj1 = {};
      closure_129_1 = obj1;
      if (_module) {
        const _Object3 = Object;
        const keys = Object.keys(_module);
        const item = keys.forEach(() => {
  var arg0;

  try {
    closure_0 = arg0;
  } catch (e) {
    if (arg0 < "default") {
      const _Object = Object;
      let ownPropertyDescriptor = Object.getOwnPropertyDescriptor(closure_0, arg0);
      const _Object2 = Object;
      const tmp5 = closure_1;
      if (!ownPropertyDescriptor.get) {
        const obj = { enumerable: true, get: null };
        obj.get = function get() { /* body not rendered: F10331 */ };
        ownPropertyDescriptor = obj;
      }
      defineProperty(tmp5, arg0, ownPropertyDescriptor);
    }
  }

});
      }
      obj1.default = _module;
      obj2 = obj1;
    } else {
      obj2 = _module;
    }
    const obj10 = { backgroundColor: true, borderBottomColor: true, borderColor: true, borderEndColor: true, borderLeftColor: true, borderRightColor: true, borderStartColor: true, borderTopColor: true, color: true, tintColor: true };
    closure_0 = obj10;
    const obj11 = {};
    HermesBuiltin.arraySpread(obj11, obj10);
    obj11.borderBottomEndRadius = true;
    obj11.borderBottomLeftRadius = true;
    obj11.borderBottomRightRadius = true;
    obj11.borderBottomStartRadius = true;
    obj11.borderEndEndRadius = true;
    obj11.borderEndStartRadius = true;
    obj11.borderRadius = true;
    obj11.borderTopEndRadius = true;
    obj11.borderTopLeftRadius = true;
    obj11.borderTopRightRadius = true;
    obj11.borderTopStartRadius = true;
    obj11.borderStartEndRadius = true;
    obj11.borderStartStartRadius = true;
    obj11.elevation = true;
    obj11.opacity = true;
    obj11.filter = true;
    obj11.transform = true;
    obj11.zIndex = true;
    obj11.shadowOpacity = true;
    obj11.shadowRadius = true;
    obj11.scaleX = true;
    obj11.scaleY = true;
    obj11.translateX = true;
    obj11.translateY = true;
    if (obj2.useSharedAnimatedBackend()) {
      size = { height: true, maxHeight: true, maxWidth: true, minHeight: true, minWidth: true, width: true, bottom: true, end: true, left: true, right: true, start: true, top: true, flex: true, flexGrow: true, flexShrink: true, flexBasis: true, aspectRatio: true, margin: true, marginLeft: true, marginRight: true, marginTop: true, marginBottom: true, marginStart: true, marginEnd: true, marginHorizontal: true, marginVertical: true, padding: true, paddingLeft: true, paddingRight: true, paddingTop: true, paddingBottom: true, paddingStart: true, paddingEnd: true, paddingHorizontal: true, paddingVertical: true, borderWidth: true, borderLeftWidth: true, borderRightWidth: true, borderTopWidth: true, borderBottomWidth: true, borderStartWidth: true, borderEndWidth: true, gap: true, rowGap: true, columnGap: true };
    } else {
      size = {};
    }
    HermesBuiltin.arraySpread(obj11, size);
    closure_1 = obj11;
    if (obj2.shouldUseAnimatedObjectForTransform()) {
      obj12 = { matrix: true };
    } else {
      obj12 = {};
    }
    const obj13 = { translateX: true, translateY: true, scale: true, scaleX: true, scaleY: true, rotate: true, rotateX: true, rotateY: true, rotateZ: true, perspective: true, skewX: true, skewY: true };
    HermesBuiltin.arraySpread(obj13, obj12);
    closure_2 = obj13;
    closure_3 = { inputRange: true, outputRange: true, extrapolate: true, extrapolateRight: true, extrapolateLeft: true, easing: true };
    const obj14 = { style: null };
    obj14.style = obj11;
    closure_4 = obj14;
  }
}
