module.exports = function f132(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let obj3;
  let tmp7;
  let tmp9;
  const obj = { enumerable: true, get() {

  return closure_1;

} };
  Object.defineProperty(exports, "default", obj);
  const obj1 = { enumerable: true, get() {

  return closure_2;

} };
  Object.defineProperty(exports, "ReadOnlyText_public", obj1);
  const _module = require(18);
  closure_129_0 = _module;
  closure_129_1 = undefined;
  if (!_module) {
    const obj7 = {};
    closure_129_1 = obj7;
    if (_module) {
      const _Object = Object;
      const keys = Object.keys(_module);
      const item = keys.forEach(function() {
  var arg0;

  closure_0 = arg0;
  if (arg0 < "default") {
    const _Object = Object;
    let ownPropertyDescriptor = Object.getOwnPropertyDescriptor(closure_0, arg0);
    const _Object2 = Object;
    const tmp4 = closure_1;
    if (!ownPropertyDescriptor.get) {
      const obj = { enumerable: true, get: null };
      obj.get = function get() { /* body not rendered: F10211 */ };
      ownPropertyDescriptor = obj;
    }
    defineProperty(tmp4, arg0, ownPropertyDescriptor);
  }

});
    }
    obj7.default = _module;
    obj3 = obj7;
  } else {
    obj3 = _module;
  }
  const _module1 = require(131);
  if (!_module1) {
    const obj8 = { default: null };
    obj8.default = _module1;
    tmp7 = obj8;
  } else {
    tmp7 = _module1;
  }
  const _module2 = require(17);
  if (!_module2) {
    const obj9 = { default: null };
    obj9.default = _module2;
    tmp9 = obj9;
  } else {
    tmp9 = _module2;
  }
  closure_0 = tmp9;
  const _default = tmp7.default;
  class ReadOnlyText extends _default {
    constructor() {
      return Object.assign(this, new.target);
    }
  }
  const prototype = ReadOnlyText.prototype;
  Object.defineProperty(prototype, "nodeName", { get: function nodeName() { /* body not rendered: F2019 */ }, set: undefined });
  Object.defineProperty(prototype, "nodeType", { get: function nodeType() {

  return closure_0.default.TEXT_NODE;

}, set: undefined });
  closure_3 = ReadOnlyText;
  closure_1 = ReadOnlyText;
  class Text {
    constructor() {
      typeError = new TypeError("Failed to construct 'Text': Nodes cannot be imperatively created in React Native");
      throw typeError;
    }
  }
  closure_2 = Text;
  Text.prototype = ReadOnlyText.prototype;
  if (obj3.enableNativeEventTargetEventDispatching()) {
    if (!obj3.enableImperativeEvents()) {
      if (!obj3.enableImperativeEvents_DEPRECATED()) {
        const prototype2 = ReadOnlyText.prototype;
        prototype2.addEventListener = undefined;
        prototype2.removeEventListener = undefined;
        prototype2.dispatchEvent = undefined;
      }
    }
  }
}
