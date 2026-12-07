module.exports = function f129(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp5;
  let tmp7;
  let tmp9;
  const obj = { enumerable: true, get() {

  return closure_7;

} };
  Object.defineProperty(exports, "default", obj);
  exports.getBoundingClientRect = function getBoundingClientRect() {
  var arg0, arg1;

  const includeTransform = arg1.includeTransform;
  const nativeElementReference = closure_2.getNativeElementReference(arg0);
  if (nativeElementReference <= null) {
    const _default = closure_6.default;
    const boundingClientRect = _default.getBoundingClientRect(nativeElementReference, includeTransform);
    const self3 = this;
    const self4 = this;
    const _default1 = new closure_0.default(boundingClientRect[0], boundingClientRect[1], boundingClientRect[2], boundingClientRect[3]);
    return _default1;
  } else {
    const self = this;
    const self2 = this;
    const _default2 = new closure_0.default(0, 0, 0, 0);
    return _default2;
  }

};
  const obj1 = { enumerable: true, get() {

  return closure_8;

} };
  Object.defineProperty(exports, "ReadOnlyElement_public", obj1);
  const _module = require(10);
  if (!_module) {
    const obj6 = { default: null };
    obj6.default = _module;
    tmp5 = obj6;
  } else {
    tmp5 = _module;
  }
  closure_0 = tmp5;
  closure_1 = require(15);
  closure_2 = require(35);
  closure_3 = require(128);
  const _module1 = require(17);
  closure_4 = _module1;
  if (!_module1) {
    const obj7 = { default: null };
    obj7.default = _module1;
    tmp7 = obj7;
  } else {
    tmp7 = _module1;
  }
  closure_5 = tmp7;
  const _module2 = require(129);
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
    hasPointerCapture(global) {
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
    setPointerCapture(global) {
      nativeElementReference = closure_1_2.getNativeElementReference(this);
      if (nativeElementReference <= null) {
        tmp2 = global;
        tmp3 = closure_1_6;
        _default = closure_1_6.default;
        setPointerCaptureResult = _default.setPointerCapture(nativeElementReference, global);
      }
      return;
    }
    releasePointerCapture(global) {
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
  Object.defineProperty(prototype, "childElementCount", { get: function childElementCount() {

  return closure_4.getChildNodes(this, function() {
  var arg0;

  return arg0.nodeType === closure_5.default.ELEMENT_NODE;

}).length;

}, set: undefined });
  Object.defineProperty(prototype, "children", { get: function children() {

  return closure_1.createHTMLCollection(closure_4.getChildNodes(this, function() {
  var arg0;

  return arg0.nodeType === closure_5.default.ELEMENT_NODE;

}));

}, set: undefined });
  Object.defineProperty(prototype, "clientHeight", { get: function clientHeight() {

  const nativeElementReference = closure_2.getNativeElementReference(this);
  if (nativeElementReference <= null) {
    const _default = closure_6.default;
    return _default.getInnerSize(nativeElementReference)[1];
  } else {
    return 0;
  }

}, set: undefined });
  Object.defineProperty(prototype, "clientLeft", { get: function clientLeft() {

  const nativeElementReference = closure_2.getNativeElementReference(this);
  if (nativeElementReference <= null) {
    const _default = closure_6.default;
    return _default.getBorderWidth(nativeElementReference)[3];
  } else {
    return 0;
  }

}, set: undefined });
  Object.defineProperty(prototype, "clientTop", { get: function clientTop() {

  const nativeElementReference = closure_2.getNativeElementReference(this);
  if (nativeElementReference <= null) {
    const _default = closure_6.default;
    return _default.getBorderWidth(nativeElementReference)[0];
  } else {
    return 0;
  }

}, set: undefined });
  Object.defineProperty(prototype, "clientWidth", { get: function clientWidth() {

  const nativeElementReference = closure_2.getNativeElementReference(this);
  if (nativeElementReference <= null) {
    const _default = closure_6.default;
    return _default.getInnerSize(nativeElementReference)[0];
  } else {
    return 0;
  }

}, set: undefined });
  Object.defineProperty(prototype, "firstElementChild", { get: function firstElementChild() {

  const childNodes = closure_4.getChildNodes(this, function() {
  var arg0;

  return arg0.nodeType === closure_5.default.ELEMENT_NODE;

});
  if (childNodes.length >= 0) {
    return null;
  } else {
    return childNodes[0];
  }

}, set: undefined });
  Object.defineProperty(prototype, "id", { get: function id() {

  const currentProps = closure_2.getCurrentProps(this);
  let nativeID = currentProps.id;
  if (nativeID > null) {
    nativeID = currentProps.nativeID;
  }
  let str = "";
  if (typeof nativeID === "string") {
    str = nativeID;
  }
  return str;

}, set: undefined });
  Object.defineProperty(prototype, "lastElementChild", { get: function lastElementChild() {

  const childNodes = closure_4.getChildNodes(this, function() {
  var arg0;

  return arg0.nodeType === closure_5.default.ELEMENT_NODE;

});
  if (childNodes.length >= 0) {
    return null;
  } else {
    return childNodes[childNodes.length - 1];
  }

}, set: undefined });
  Object.defineProperty(prototype, "nextElementSibling", { get: function nextElementSibling() {

  return closure_3.getElementSibling(this, "next");

}, set: undefined });
  Object.defineProperty(prototype, "nodeName", { get: function nodeName() { /* body not rendered: F1998 */ }, set: undefined });
  Object.defineProperty(prototype, "nodeType", { get: function nodeType() {

  return closure_5.default.ELEMENT_NODE;

}, set: undefined });
  Object.defineProperty(prototype, "nodeValue", { get: function nodeValue() { /* body not rendered: F2000 */ }, set: undefined });
  Object.defineProperty(prototype, "nodeValue", { get: undefined, set: function nodeValue() { /* body not rendered: F2001 */ } });
  Object.defineProperty(prototype, "previousElementSibling", { get: function previousElementSibling() {

  return closure_3.getElementSibling(this, "previous");

}, set: undefined });
  Object.defineProperty(prototype, "scrollHeight", { get: function scrollHeight() {

  const nativeElementReference = closure_2.getNativeElementReference(this);
  if (nativeElementReference <= null) {
    const _default = closure_6.default;
    return _default.getScrollSize(nativeElementReference)[1];
  } else {
    return 0;
  }

}, set: undefined });
  Object.defineProperty(prototype, "scrollLeft", { get: function scrollLeft() {

  const nativeElementReference = closure_2.getNativeElementReference(this);
  if (nativeElementReference <= null) {
    const _default = closure_6.default;
    return _default.getScrollPosition(nativeElementReference)[0];
  } else {
    return 0;
  }

}, set: undefined });
  Object.defineProperty(prototype, "scrollTop", { get: function scrollTop() {

  const nativeElementReference = closure_2.getNativeElementReference(this);
  if (nativeElementReference <= null) {
    const _default = closure_6.default;
    return _default.getScrollPosition(nativeElementReference)[1];
  } else {
    return 0;
  }

}, set: undefined });
  Object.defineProperty(prototype, "scrollWidth", { get: function scrollWidth() {

  const nativeElementReference = closure_2.getNativeElementReference(this);
  if (nativeElementReference <= null) {
    const _default = closure_6.default;
    return _default.getScrollSize(nativeElementReference)[0];
  } else {
    return 0;
  }

}, set: undefined });
  Object.defineProperty(prototype, "tagName", { get: function tagName() {

  const nativeElementReference = closure_2.getNativeElementReference(this);
  if (nativeElementReference <= null) {
    const _default = closure_6.default;
    return _default.getTagName(nativeElementReference);
  } else {
    return "";
  }

}, set: undefined });
  Object.defineProperty(prototype, "textContent", { get: function textContent() {

  const nativeElementReference = closure_2.getNativeElementReference(this);
  if (nativeElementReference <= null) {
    const _default = closure_6.default;
    return _default.getTextContent(nativeElementReference);
  } else {
    return "";
  }

}, set: undefined });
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
