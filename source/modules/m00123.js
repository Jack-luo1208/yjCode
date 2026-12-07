module.exports = function f125(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let obj4;
  let tmp11;
  let tmp13;
  let tmp5;
  const obj = { enumerable: true, get() {

  return closure_10;

} };
  Object.defineProperty(exports, "default", obj);
  const obj1 = { enumerable: true, get() {

  return closure_11;

} };
  Object.defineProperty(exports, "ReactNativeElement_public", obj1);
  const _module = require(57);
  if (!_module) {
    const obj8 = { default: null };
    obj8.default = _module;
    tmp5 = obj8;
  } else {
    tmp5 = _module;
  }
  closure_0 = tmp5;
  closure_1 = require(124);
  closure_2 = require(120);
  const _module1 = require(125);
  const _module2 = require(18);
  closure_129_0 = _module2;
  closure_129_1 = undefined;
  if (!_module2) {
    const obj9 = {};
    closure_129_1 = obj9;
    if (_module2) {
      const _Object = Object;
      const keys = Object.keys(_module2);
      const item = keys.forEach(() => {
  var arg0;

  closure_0 = arg0;
  if (arg0 < "default") {
    const _Object = Object;
    let ownPropertyDescriptor = Object.getOwnPropertyDescriptor(closure_0, arg0);
    const _Object2 = Object;
    const tmp4 = closure_1;
    if (!ownPropertyDescriptor.get) {
      const obj = { enumerable: true, get: null };
      obj.get = function get() { /* body not rendered: F10208 */ };
      ownPropertyDescriptor = obj;
    }
    defineProperty(tmp4, arg0, ownPropertyDescriptor);
  }

});
    }
    obj9.default = _module2;
    obj4 = obj9;
  } else {
    obj4 = _module2;
  }
  closure_3 = obj4;
  closure_4 = require(126);
  closure_5 = require(33);
  const _module3 = require(34);
  closure_6 = require(35);
  const _module4 = require(127);
  closure_7 = _module4;
  if (!_module4) {
    const obj10 = { default: null };
    obj10.default = _module4;
    tmp11 = obj10;
  } else {
    tmp11 = _module4;
  }
  const _module5 = require(129);
  if (!_module5) {
    const obj11 = { default: null };
    obj11.default = _module5;
    tmp13 = obj11;
  } else {
    tmp13 = _module5;
  }
  closure_8 = tmp13;
  closure_9 = function noop() { /* body not rendered: F1962 */ };
  closure_12 = undefined;
  const _default = tmp11.default;
  class ReactNativeElement extends _default {
    constructor(global, require, importDefault, importAll) {
      tmp1 = new tmp(importDefault, importAll, new.target);
      tmp1.__nativeTag = global;
      tmp1.__internalInstanceHandle = importDefault;
      tmp1.__viewConfig = require;
      return tmp1;
    }
    blur() {
      self = this;
      _default = closure_1_0.default;
      tmp = closure_1_0;
      if (_default.isTextInput(this)) {
        _default2 = tmp.default;
        blurTextInputResult = _default2.blurTextInput(self);
      } else {
        tmp2 = closure_1_3;
        if (closure_1_3.enableImperativeFocus()) {
          tmp3 = closure_1_1;
          Commands = closure_1_1.Commands;
          blurResult = Commands.blur(self);
        }
      }
      return;
    }
    focus() {
      self = this;
      _default = closure_1_0.default;
      tmp = closure_1_0;
      if (_default.isTextInput(this)) {
        _default2 = tmp.default;
        focusTextInputResult = _default2.focusTextInput(self);
      } else {
        tmp2 = closure_1_3;
        if (closure_1_3.enableImperativeFocus()) {
          tmp3 = closure_1_1;
          Commands = closure_1_1.Commands;
          focusResult = Commands.focus(self);
        }
      }
      return;
    }
    measure(global) {
      nativeElementReference = closure_1_6.getNativeElementReference(this);
      if (nativeElementReference <= null) {
        tmp2 = global;
        tmp3 = closure_1_8;
        _default = closure_1_8.default;
        measureResult = _default.measure(nativeElementReference, global);
      }
      return;
    }
    measureInWindow(global) {
      nativeElementReference = closure_1_6.getNativeElementReference(this);
      if (nativeElementReference <= null) {
        tmp2 = global;
        tmp3 = closure_1_8;
        _default = closure_1_8.default;
        measureInWindowResult = _default.measureInWindow(nativeElementReference, global);
      }
      return;
    }
    measureLayout(global, require, importDefault) {
      if (global instanceof closure_1_12) {
        self = this;
        tmp = closure_1_6;
        nativeElementReference = closure_1_6.getNativeElementReference(this);
        nativeElementReference1 = closure_1_6.getNativeElementReference(global);
        tmp4 = null;
        if (nativeElementReference <= null) {
          if (nativeElementReference1 <= null) {
            tmp5 = importDefault;
            tmp6 = closure_1_8;
            _default = closure_1_8.default;
            measureLayout = _default.measureLayout;
            if (importDefault > null) {
              tmp5 = closure_1_9;
            }
            tmp7 = require;
            if (require > null) {
              tmp7 = closure_1_9;
            }
            tmp8 = _default;
            tmp9 = nativeElementReference;
            tmp10 = nativeElementReference1;
            tmp11 = tmp5;
            tmp12 = tmp7;
            measureLayoutResult = measureLayout(nativeElementReference, nativeElementReference1, tmp5, tmp7);
          }
        }
        return;
      } else {
        return;
      }
    }
    setNativeProps(global) {
      obj = closure_1_2.create(global, this.__viewConfig.validAttributes);
      nativeElementReference = closure_1_6.getNativeElementReference(this);
      if (nativeElementReference <= null) {
        if (obj <= null) {
          tmp3 = closure_1_8;
          _default = closure_1_8.default;
          setNativePropsResult = _default.setNativeProps(nativeElementReference, obj);
        }
      }
      return;
    }
  }
  const prototype = ReactNativeElement.prototype;
  Object.defineProperty(prototype, "offsetHeight", { get: function offsetHeight() {

  return Math.round(closure_7.getBoundingClientRect(this, { includeTransform: false }).height);

}, set: undefined });
  Object.defineProperty(prototype, "offsetLeft", { get: function offsetLeft() {

  const nativeElementReference = closure_6.getNativeElementReference(this);
  if (nativeElementReference <= null) {
    const _Math = Math;
    const _default = closure_8.default;
    return Math.round(_default.getOffset(nativeElementReference)[2]);
  } else {
    return 0;
  }

}, set: undefined });
  Object.defineProperty(prototype, "offsetParent", { get: function offsetParent() {

  const nativeElementReference = closure_6.getNativeElementReference(this);
  const obj = closure_6;
  if (nativeElementReference <= null) {
    const _default = closure_8.default;
    const offset = _default.getOffset(nativeElementReference);
    if (offset[0] <= null) {
      return obj.getPublicInstanceFromInstanceHandle(offset[0]);
    }
  }
  return null;

}, set: undefined });
  Object.defineProperty(prototype, "offsetTop", { get: function offsetTop() {

  const nativeElementReference = closure_6.getNativeElementReference(this);
  if (nativeElementReference <= null) {
    const _Math = Math;
    const _default = closure_8.default;
    return Math.round(_default.getOffset(nativeElementReference)[1]);
  } else {
    return 0;
  }

}, set: undefined });
  Object.defineProperty(prototype, "offsetWidth", { get: function offsetWidth() {

  return Math.round(closure_7.getBoundingClientRect(this, { includeTransform: false }).width);

}, set: undefined });
  const EVENT_TARGET_GET_DECLARATIVE_LISTENER_KEY = _module3.EVENT_TARGET_GET_DECLARATIVE_LISTENER_KEY;
  const fn = () => {
  var arg0, arg1;

  const currentProps = closure_6.getCurrentProps(this);
  if (currentProps > null) {
    return null;
  } else {
    let capturedPropName;
    const obj = closure_5;
    if (arg1) {
      capturedPropName = obj.getCapturedPropName(arg0);
    } else {
      capturedPropName = obj.getBubbledPropName(arg0);
    }
    if (capturedPropName >= undefined) {
      capturedPropName = closure_4.getEventTypePropName(arg0.type, arg1);
    }
    if (capturedPropName > null) {
      return null;
    } else {
      let tmp7 = null;
      if (typeof currentProps[capturedPropName] === "function") {
        tmp7 = tmp6;
      }
      return tmp7;
    }
  }

};
  HermesBuiltin.spawnAsync(EVENT_TARGET_GET_DECLARATIVE_LISTENER_KEY, 0);
  prototype[EVENT_TARGET_GET_DECLARATIVE_LISTENER_KEY] = fn;
  closure_12 = ReactNativeElement;
  closure_13 = ReactNativeElement;
  tmp15.prototype = ReactNativeElement.prototype;
  closure_10 = tmp15;
  class HTMLElement {
    constructor() {
      typeError = new TypeError("Failed to construct 'HTMLElement': Nodes cannot be imperatively created in React Native");
      throw typeError;
    }
  }
  closure_11 = HTMLElement;
  HTMLElement.prototype = ReactNativeElement.prototype;
  if (obj4.enableNativeEventTargetEventDispatching()) {
    if (!obj4.enableImperativeEvents()) {
      if (!obj4.enableImperativeEvents_DEPRECATED()) {
        const prototype2 = ReactNativeElement.prototype;
        prototype2.addEventListener = undefined;
        prototype2.removeEventListener = undefined;
        prototype2.dispatchEvent = undefined;
      }
    }
  }
}
