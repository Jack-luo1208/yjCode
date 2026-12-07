function f129(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let tmp5;
  let tmp7;
  let tmp9;
  const obj = { enumerable: true, get() { /* body not rendered: F1985 */ } };
  Object.defineProperty(exports, "default", obj);
  exports.getBoundingClientRect = function getBoundingClientRect() { /* body not rendered: F1984 */ };
  const obj1 = { enumerable: true, get() { /* body not rendered: F1986 */ } };
  Object.defineProperty(exports, "ReadOnlyElement_public", obj1);
  const _module = require(dependencyMap[0]);
  if (!_module) {
    const obj6 = { default: null };
    obj6.default = _module;
    tmp5 = obj6;
  } else {
    tmp5 = _module;
  }
  closure_0 = tmp5;
  closure_1 = require(dependencyMap[1]);
  closure_2 = require(dependencyMap[2]);
  closure_3 = require(dependencyMap[3]);
  const _module1 = require(dependencyMap[4]);
  closure_4 = _module1;
  if (!_module1) {
    const obj7 = { default: null };
    obj7.default = _module1;
    tmp7 = obj7;
  } else {
    tmp7 = _module1;
  }
  closure_5 = tmp7;
  const _module2 = require(dependencyMap[5]);
  if (!_module2) {
    const obj8 = { default: null };
    obj8.default = _module2;
    tmp9 = obj8;
  } else {
    tmp9 = _module2;
  }
  closure_6 = tmp9;
  const _default = tmp7.default;
  class ReadOnlyElement extends _default {
    constructor() {
      return Object.assign(this, new.target);
    }
    getBoundingClientRect() {
      nativeElementReference = closure_1_2.getNativeElementReference(this);
      if (nativeElementReference <= null) {
        tmp4 = closure_1_6;
        _default = closure_1_6.default;
        flag = true;
        boundingClientRect = _default.getBoundingClientRect(nativeElementReference, true);
        tmp6 = closure_1_0;
        self3 = this;
        self4 = this;
        _default1 = new closure_1_0.default(boundingClientRect[0], boundingClientRect[1], boundingClientRect[2], boundingClientRect[3]);
      } else {
        tmp2 = closure_1_0;
        self = this;
        self2 = this;
        num = 0;
        num2 = 0;
        num3 = 0;
        num4 = 0;
        _default1 = new closure_1_0.default(0, 0, 0, 0);
      }
      return _default1;
    }
    hasPointerCapture(arg0) {
      nativeElementReference = closure_1_2.getNativeElementReference(this);
      if (nativeElementReference <= null) {
        tmp2 = global;
        tmp3 = closure_1_6;
        _default = closure_1_6.default;
        return _default.hasPointerCapture(nativeElementReference, global);
      } else {
        flag = false;
        return false;
      }
    }
    setPointerCapture(arg0) {
      nativeElementReference = closure_1_2.getNativeElementReference(this);
      if (nativeElementReference <= null) {
        tmp2 = global;
        tmp3 = closure_1_6;
        _default = closure_1_6.default;
        setPointerCaptureResult = _default.setPointerCapture(nativeElementReference, global);
      }
      return;
    }
    releasePointerCapture(arg0) {
      nativeElementReference = closure_1_2.getNativeElementReference(this);
      if (nativeElementReference <= null) {
        tmp2 = global;
        tmp3 = closure_1_6;
        _default = closure_1_6.default;
        result = _default.releasePointerCapture(nativeElementReference, global);
      }
      return;
    }
  }
  const prototype = ReadOnlyElement.prototype;
  Object.defineProperty(prototype, "childElementCount", { get: function childElementCount() { /* body not rendered: F1988 */ }, set: undefined });
  Object.defineProperty(prototype, "children", { get: function children() { /* body not rendered: F1989 */ }, set: undefined });
  Object.defineProperty(prototype, "clientHeight", { get: function clientHeight() { /* body not rendered: F1990 */ }, set: undefined });
  Object.defineProperty(prototype, "clientLeft", { get: function clientLeft() { /* body not rendered: F1991 */ }, set: undefined });
  Object.defineProperty(prototype, "clientTop", { get: function clientTop() { /* body not rendered: F1992 */ }, set: undefined });
  Object.defineProperty(prototype, "clientWidth", { get: function clientWidth() { /* body not rendered: F1993 */ }, set: undefined });
  Object.defineProperty(prototype, "firstElementChild", { get: function firstElementChild() { /* body not rendered: F1994 */ }, set: undefined });
  Object.defineProperty(prototype, "id", { get: function id() { /* body not rendered: F1995 */ }, set: undefined });
  Object.defineProperty(prototype, "lastElementChild", { get: function lastElementChild() { /* body not rendered: F1996 */ }, set: undefined });
  Object.defineProperty(prototype, "nextElementSibling", { get: function nextElementSibling() { /* body not rendered: F1997 */ }, set: undefined });
  Object.defineProperty(prototype, "nodeName", { get: function nodeName() { /* body not rendered: F1998 */ }, set: undefined });
  Object.defineProperty(prototype, "nodeType", { get: function nodeType() { /* body not rendered: F1999 */ }, set: undefined });
  Object.defineProperty(prototype, "nodeValue", { get: function nodeValue() { /* body not rendered: F2000 */ }, set: undefined });
  Object.defineProperty(prototype, "nodeValue", { get: undefined, set: function nodeValue() { /* body not rendered: F2001 */ } });
  Object.defineProperty(prototype, "previousElementSibling", { get: function previousElementSibling() { /* body not rendered: F2002 */ }, set: undefined });
  Object.defineProperty(prototype, "scrollHeight", { get: function scrollHeight() { /* body not rendered: F2003 */ }, set: undefined });
  Object.defineProperty(prototype, "scrollLeft", { get: function scrollLeft() { /* body not rendered: F2004 */ }, set: undefined });
  Object.defineProperty(prototype, "scrollTop", { get: function scrollTop() { /* body not rendered: F2005 */ }, set: undefined });
  Object.defineProperty(prototype, "scrollWidth", { get: function scrollWidth() { /* body not rendered: F2006 */ }, set: undefined });
  Object.defineProperty(prototype, "tagName", { get: function tagName() { /* body not rendered: F2007 */ }, set: undefined });
  Object.defineProperty(prototype, "textContent", { get: function textContent() { /* body not rendered: F2008 */ }, set: undefined });
  closure_9 = ReadOnlyElement;
  closure_7 = ReadOnlyElement;
  class Element {
    constructor() {
      typeError = new TypeError("Failed to construct 'Element': Illegal constructor");
      throw typeError;
    }
  }
  closure_8 = Element;
  Element.prototype = ReadOnlyElement.prototype;
}
