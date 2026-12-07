function f124(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let tmp11;
  let tmp5;
  let tmp7;
  let tmp9;
  const obj = { enumerable: true, get() { /* body not rendered: F1946 */ } };
  Object.defineProperty(exports, "default", obj);
  exports.createReactNativeDocument = function createReactNativeDocument() { /* body not rendered: F1945 */ };
  const obj1 = { enumerable: true, get() { /* body not rendered: F1947 */ } };
  Object.defineProperty(exports, "ReactNativeDocument_public", obj1);
  closure_0 = require(dependencyMap[0]);
  closure_1 = require(dependencyMap[1]);
  closure_2 = require(dependencyMap[2]);
  closure_3 = require(dependencyMap[3]);
  const _module = require(dependencyMap[4]);
  if (!_module) {
    const obj7 = { default: null };
    obj7.default = _module;
    tmp5 = obj7;
  } else {
    tmp5 = _module;
  }
  closure_4 = tmp5;
  const _module1 = require(dependencyMap[5]);
  if (!_module1) {
    const obj8 = { default: null };
    obj8.default = _module1;
    tmp7 = obj8;
  } else {
    tmp7 = _module1;
  }
  closure_5 = tmp7;
  const _module2 = require(dependencyMap[6]);
  if (!_module2) {
    const obj9 = { default: null };
    obj9.default = _module2;
    tmp9 = obj9;
  } else {
    tmp9 = _module2;
  }
  closure_6 = tmp9;
  const _module3 = require(dependencyMap[7]);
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
    constructor(arg0, arg1) {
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
    getElementById(arg0) {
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
  Object.defineProperty(prototype, "children", { get: function children() { /* body not rendered: F1950 */ }, set: undefined });
  Object.defineProperty(prototype, "documentElement", { get: function documentElement() { /* body not rendered: F1951 */ }, set: undefined });
  Object.defineProperty(prototype, "firstElementChild", { get: function firstElementChild() { /* body not rendered: F1952 */ }, set: undefined });
  Object.defineProperty(prototype, "lastElementChild", { get: function lastElementChild() { /* body not rendered: F1953 */ }, set: undefined });
  Object.defineProperty(prototype, "nodeName", { get: function nodeName() { /* body not rendered: F1954 */ }, set: undefined });
  Object.defineProperty(prototype, "nodeType", { get: function nodeType() { /* body not rendered: F1955 */ }, set: undefined });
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
