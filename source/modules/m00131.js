module.exports = function f133(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp5;
  let tmp7;
  const obj = { enumerable: true, get() {

  return closure_3;

} };
  Object.defineProperty(exports, "default", obj);
  const obj1 = { enumerable: true, get() {

  return closure_4;

} };
  Object.defineProperty(exports, "ReadOnlyCharacterData_public", obj1);
  closure_0 = require(35);
  closure_1 = require(128);
  const _module = require(17);
  if (!_module) {
    const obj5 = { default: null };
    obj5.default = _module;
    tmp5 = obj5;
  } else {
    tmp5 = _module;
  }
  const _module1 = require(129);
  if (!_module1) {
    const obj6 = { default: null };
    obj6.default = _module1;
    tmp7 = obj6;
  } else {
    tmp7 = _module1;
  }
  closure_2 = tmp7;
  const _default = tmp5.default;
  class ReadOnlyCharacterData extends _default {
    constructor() {
      return Object.assign(this, new.target);
    }
    substringData(global, require) {
      data = this.data;
      if (global < 0) {
        tmp5 = globalThis;
        _TypeError2 = TypeError;
        _HermesInternal2 = HermesInternal;
        str4 = " is negative.";
        str5 = "Failed to execute 'substringData' on 'CharacterData': The offset ";
        self3 = this;
        self4 = this;
        typeError = new TypeError("Failed to execute 'substringData' on 'CharacterData': The offset " + global + " is negative.");
        tmp7 = typeError;
        throw typeError;
      } else if (global > data.length) {
        tmp = globalThis;
        _TypeError = TypeError;
        _HermesInternal = HermesInternal;
        str = ").";
        str2 = " is greater than the node's length (";
        str3 = "Failed to execute 'substringData' on 'CharacterData': The offset ";
        tmp2 = global;
        self = this;
        self2 = this;
        typeError1 = new TypeError("Failed to execute 'substringData' on 'CharacterData': The offset " + global + " is greater than the node's length (" + data.length + ").");
        tmp4 = typeError1;
        throw typeError1;
      } else {
        length = require;
        if (length < 0) {
          length = data.length;
        }
        return data.slice(global, global + length);
      }
    }
  }
  const prototype = ReadOnlyCharacterData.prototype;
  Object.defineProperty(prototype, "nextElementSibling", { get: function nextElementSibling() {

  return closure_1.getElementSibling(this, "next");

}, set: undefined });
  Object.defineProperty(prototype, "previousElementSibling", { get: function previousElementSibling() {

  return closure_1.getElementSibling(this, "previous");

}, set: undefined });
  Object.defineProperty(prototype, "data", { get: function data() {

  const nativeTextReference = closure_0.getNativeTextReference(this);
  if (nativeTextReference <= null) {
    const _default = closure_2.default;
    return _default.getTextContent(nativeTextReference);
  } else {
    return "";
  }

}, set: undefined });
  Object.defineProperty(prototype, "length", { get: function length() { /* body not rendered: F2028 */ }, set: undefined });
  Object.defineProperty(prototype, "textContent", { get: function textContent() { /* body not rendered: F2029 */ }, set: undefined });
  Object.defineProperty(prototype, "nodeValue", { get: function nodeValue() { /* body not rendered: F2030 */ }, set: undefined });
  closure_5 = ReadOnlyCharacterData;
  closure_3 = ReadOnlyCharacterData;
  class CharacterData {
    constructor() {
      typeError = new TypeError("Failed to construct 'CharacterData': Illegal constructor");
      throw typeError;
    }
  }
  closure_4 = CharacterData;
  CharacterData.prototype = ReadOnlyCharacterData.prototype;
}
