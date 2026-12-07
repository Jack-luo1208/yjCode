function f125(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let obj4;
  let tmp11;
  let tmp13;
  let tmp5;
  const obj = { enumerable: true, get() { /* body not rendered: F1960 */ } };
  Object.defineProperty(exports, "default", obj);
  const obj1 = { enumerable: true, get() { /* body not rendered: F1961 */ } };
  Object.defineProperty(exports, "ReactNativeElement_public", obj1);
  const _module = require(dependencyMap[0]);
  if (!_module) {
    const obj8 = { default: null };
    obj8.default = _module;
    tmp5 = obj8;
  } else {
    tmp5 = _module;
  }
  closure_0 = tmp5;
  closure_1 = require(dependencyMap[1]);
  closure_2 = require(dependencyMap[2]);
  const _module1 = require(dependencyMap[3]);
  const _module2 = require(dependencyMap[4]);
  closure_129_0 = _module2;
  closure_129_1 = undefined;
  if (!_module2) {
    const obj9 = {};
    closure_129_1 = obj9;
    if (_module2) {
      const _Object = Object;
      const keys = Object.keys(_module2);
      const item = keys.forEach(() => { /* body not rendered: F7775 */ });
    }
    obj9.default = _module2;
    obj4 = obj9;
  } else {
    obj4 = _module2;
  }
  closure_3 = obj4;
  closure_4 = require(dependencyMap[5]);
  closure_5 = require(dependencyMap[6]);
  const _module3 = require(dependencyMap[7]);
  closure_6 = require(dependencyMap[8]);
  const _module4 = require(dependencyMap[9]);
  closure_7 = _module4;
  if (!_module4) {
    const obj10 = { default: null };
    obj10.default = _module4;
    tmp11 = obj10;
  } else {
    tmp11 = _module4;
  }
  const _module5 = require(dependencyMap[10]);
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
    constructor(arg0, arg1, arg2, arg3) {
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
    measure(arg0) {
      nativeElementReference = closure_1_6.getNativeElementReference(this);
      if (nativeElementReference <= null) {
        tmp2 = global;
        tmp3 = closure_1_8;
        _default = closure_1_8.default;
        measureResult = _default.measure(nativeElementReference, global);
      }
      return;
    }
    measureInWindow(arg0) {
      nativeElementReference = closure_1_6.getNativeElementReference(this);
      if (nativeElementReference <= null) {
        tmp2 = global;
        tmp3 = closure_1_8;
        _default = closure_1_8.default;
        measureInWindowResult = _default.measureInWindow(nativeElementReference, global);
      }
      return;
    }
    measureLayout(arg0, arg1, arg2) {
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
    setNativeProps(arg0) {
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
  Object.defineProperty(prototype, "offsetHeight", { get: function offsetHeight() { /* body not rendered: F1964 */ }, set: undefined });
  Object.defineProperty(prototype, "offsetLeft", { get: function offsetLeft() { /* body not rendered: F1965 */ }, set: undefined });
  Object.defineProperty(prototype, "offsetParent", { get: function offsetParent() { /* body not rendered: F1966 */ }, set: undefined });
  Object.defineProperty(prototype, "offsetTop", { get: function offsetTop() { /* body not rendered: F1967 */ }, set: undefined });
  Object.defineProperty(prototype, "offsetWidth", { get: function offsetWidth() { /* body not rendered: F1968 */ }, set: undefined });
  const EVENT_TARGET_GET_DECLARATIVE_LISTENER_KEY = _module3.EVENT_TARGET_GET_DECLARATIVE_LISTENER_KEY;
  const fn = () => { /* body not rendered: F1975 */ };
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
