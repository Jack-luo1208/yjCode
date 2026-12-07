function f428(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let tmp10;
  let tmp12;
  let tmp4;
  let tmp6;
  let tmp8;
  const obj = { enumerable: true, get() { /* body not rendered: F4181 */ } };
  Object.defineProperty(exports, "default", obj);
  const _module = require(dependencyMap[0]);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_0 = tmp4;
  const _module1 = require(dependencyMap[1]);
  if (!_module1) {
    const obj7 = { default: null };
    obj7.default = _module1;
    tmp6 = obj7;
  } else {
    tmp6 = _module1;
  }
  closure_1 = tmp6;
  const _module2 = require(dependencyMap[2]);
  if (!_module2) {
    const obj8 = { default: null };
    obj8.default = _module2;
    tmp8 = obj8;
  } else {
    tmp8 = _module2;
  }
  closure_2 = tmp8;
  const _module3 = require(dependencyMap[3]);
  if (!_module3) {
    const obj9 = { default: null };
    obj9.default = _module3;
    tmp10 = obj9;
  } else {
    tmp10 = _module3;
  }
  closure_3 = tmp10;
  const _module4 = require(dependencyMap[4]);
  closure_129_0 = _module4;
  closure_129_1 = undefined;
  if (!_module4) {
    const obj10 = {};
    closure_129_1 = obj10;
    if (_module4) {
      const _Object = Object;
      const keys = Object.keys(_module4);
      const item = keys.forEach(() => { /* body not rendered: F8392 */ });
    }
    obj10.default = _module4;
    tmp12 = obj10;
  } else {
    tmp12 = _module4;
  }
  closure_4 = require(dependencyMap[5]);
  const Component = tmp12.Component;
  class ImageBackground extends Component {
    constructor() {
      merged = Object.assign(this, new.target);
      closure_129_0 = merged;
      merged._viewRef = null;
      merged._captureRef = function _captureRef() { /* body not rendered: F8393 */ };
      return merged;
    }
    setNativeProps(arg0) {
      _viewRef = this._viewRef;
      if (_viewRef) {
        tmp = global;
        setNativePropsResult = _viewRef.setNativeProps(global);
      }
      return;
    }
    render() {
      props = this.props;
      ({ style, importantForAccessibility } = props);
      ({ children, imageStyle, imageRef } = props);
      arraySpreadResult = HermesBuiltin.arraySpread({}, props, Object.assign({ children: 0, style: 0, imageStyle: 0, imageRef: 0, importantForAccessibility: 0 }));
      size = closure_1_1.default(style);
      obj = { accessibilityIgnoresInvertColors: true, importantForAccessibility, style, ref: this._captureRef, children: null };
      obj1 = {};
      jsxs = closure_1_4.jsxs;
      _default = closure_1_0.default;
      jsx = closure_1_4.jsx;
      _default2 = closure_1_3.default;
      arraySpreadResult1 = HermesBuiltin.arraySpread(obj1, arraySpreadResult);
      obj1.importantForAccessibility = importantForAccessibility;
      items = [, , ];
      items[0] = closure_1_2.default.absoluteFill;
      width = undefined;
      if (size != null) {
        width = size.width;
      }
      size1 = { width, height: null };
      height = undefined;
      if (size != null) {
        height = size.height;
      }
      size1.height = height;
      items[1] = size1;
      items[2] = imageStyle;
      obj1.style = items;
      obj1.ref = imageRef;
      items1 = [, ];
      items1[0] = jsx(_default2, obj1);
      items1[1] = children;
      obj.children = items1;
      return jsxs(_default, obj);
    }
  }
  const prototype = ImageBackground.prototype;
  closure_6 = ImageBackground;
  closure_5 = ImageBackground;
}
