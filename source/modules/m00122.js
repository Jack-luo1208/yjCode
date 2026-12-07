module.exports = function f124(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp11;
  let tmp5;
  let tmp7;
  let tmp9;
  const obj = { enumerable: true, get() {

  return closure_8;

} };
  Object.defineProperty(exports, "default", obj);
  exports.createReactNativeDocument = function createReactNativeDocument() {
  var arg0;

  const reactNativeDocumentInstanceHandle = closure_3.createReactNativeDocumentInstanceHandle(arg0);
  if (typeof closure_8 !== "function") {
    const merged = Object.assign();
  }
  const tmp3 = new closure_10(reactNativeDocumentInstanceHandle, null, tmp);
  tmp3._rootTag = arg0;
  const reactNativeDocumentElementInstanceHandle = closure_2.createReactNativeDocumentElementInstanceHandle();
  const _default1 = new closure_4.default(arg0, null, reactNativeDocumentElementInstanceHandle, tmp3);
  const _default = closure_7.default;
  const result = closure_2.setNativeElementReferenceForReactNativeDocumentElementInstanceHandle(reactNativeDocumentElementInstanceHandle, _default.linkRootNode(arg0, reactNativeDocumentElementInstanceHandle));
  const result1 = closure_2.setPublicInstanceForReactNativeDocumentElementInstanceHandle(reactNativeDocumentElementInstanceHandle, _default1);
  tmp3._documentElement = _default1;
  return tmp3;

};
  const obj1 = { enumerable: true, get() {

  return closure_9;

} };
  Object.defineProperty(exports, "ReactNativeDocument_public", obj1);
  closure_0 = require(15);
  closure_1 = require(35);
  closure_2 = require(36);
  closure_3 = require(37);
  const _module = require(123);
  if (!_module) {
    const obj7 = { default: null };
    obj7.default = _module;
    tmp5 = obj7;
  } else {
    tmp5 = _module;
  }
  closure_4 = tmp5;
  const _module1 = require(127);
  if (!_module1) {
    const obj8 = { default: null };
    obj8.default = _module1;
    tmp7 = obj8;
  } else {
    tmp7 = _module1;
  }
  closure_5 = tmp7;
  const _module2 = require(17);
  if (!_module2) {
    const obj9 = { default: null };
    obj9.default = _module2;
    tmp9 = obj9;
  } else {
    tmp9 = _module2;
  }
  closure_6 = tmp9;
  const _module3 = require(129);
  if (!_module3) {
    const obj10 = { default: null };
    obj10.default = _module3;
    tmp11 = obj10;
  } else {
    tmp11 = _module3;
  }
  closure_7 = tmp11;
  const _default = tmp9.default;
  class ReactNativeDocument extends _default {
    constructor(global, require) {
      tmp1 = new tmp(require, null, tmp3, tmp2);
      tmp1._rootTag = global;
      reactNativeDocumentElementInstanceHandle = closure_1_2.createReactNativeDocumentElementInstanceHandle();
      _default1 = new closure_1_4.default(global, null, reactNativeDocumentElementInstanceHandle, tmp1);
      _default = closure_1_7.default;
      result = closure_1_2.setNativeElementReferenceForReactNativeDocumentElementInstanceHandle(reactNativeDocumentElementInstanceHandle, _default.linkRootNode(global, reactNativeDocumentElementInstanceHandle));
      result1 = closure_1_2.setPublicInstanceForReactNativeDocumentElementInstanceHandle(reactNativeDocumentElementInstanceHandle, _default1);
      tmp1._documentElement = _default1;
      return tmp1;
    }
    getElementById(global) {
      _default = closure_1_7.default;
      element = _default.getElementById(this._rootTag, global);
      if (element > null) {
        return null;
      } else {
        tmp2 = closure_1_1;
        publicInstanceFromInstanceHandle = closure_1_1.getPublicInstanceFromInstanceHandle(element);
        tmp4 = closure_1_5;
        tmp5 = null;
        if (publicInstanceFromInstanceHandle instanceof closure_1_5.default) {
          tmp5 = publicInstanceFromInstanceHandle;
        }
        return tmp5;
      }
    }
  }
  const prototype = ReactNativeDocument.prototype;
  Object.defineProperty(prototype, "childElementCount", { get: function childElementCount() { /* body not rendered: F1949 */ }, set: undefined });
  Object.defineProperty(prototype, "children", { get: function children() {

  const items = [];
  items[0] = this.documentElement;
  return closure_0.createHTMLCollection(items);

}, set: undefined });
  Object.defineProperty(prototype, "documentElement", { get: function documentElement() { /* body not rendered: F1951 */ }, set: undefined });
  Object.defineProperty(prototype, "firstElementChild", { get: function firstElementChild() { /* body not rendered: F1952 */ }, set: undefined });
  Object.defineProperty(prototype, "lastElementChild", { get: function lastElementChild() { /* body not rendered: F1953 */ }, set: undefined });
  Object.defineProperty(prototype, "nodeName", { get: function nodeName() { /* body not rendered: F1954 */ }, set: undefined });
  Object.defineProperty(prototype, "nodeType", { get: function nodeType() {

  return closure_6.default.DOCUMENT_NODE;

}, set: undefined });
  Object.defineProperty(prototype, "nodeValue", { get: function nodeValue() { /* body not rendered: F1956 */ }, set: undefined });
  Object.defineProperty(prototype, "textContent", { get: function textContent() { /* body not rendered: F1957 */ }, set: undefined });
  closure_10 = ReactNativeDocument;
  closure_8 = ReactNativeDocument;
  class Document {
    constructor() {
      typeError = new TypeError("Failed to construct 'Document': Nodes cannot be imperatively created in React Native");
      throw typeError;
    }
  }
  closure_9 = Document;
  Document.prototype = ReactNativeDocument.prototype;
}
