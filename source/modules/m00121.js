module.exports = function f123(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp3;
  let tmp5;
  let tmp7;
  exports.createPublicRootInstance = function createPublicRootInstance() {
  var arg0;

  let createReactNativeDocument;
  try {
    createReactNativeDocument = closure_0.createReactNativeDocument;
  } catch (e) {
    return createReactNativeDocument(arg0);
  }

};
  exports.createPublicInstance = function createPublicInstance() {
  var arg0, arg1, arg2, arg3;

  const _default = new closure_1.default(arg0, arg1, arg2, arg3);
  return _default;

};
  exports.createPublicTextInstance = function createPublicTextInstance() {
  var arg0, arg1;

  const _default = new closure_2.default(arg0, arg1);
  return _default;

};
  exports.getNativeTagFromPublicInstance = function getNativeTagFromPublicInstance() { /* body not rendered: F1942 */ };
  exports.getNodeFromPublicInstance = function getNodeFromPublicInstance() {
  var arg0;

  try {
  } catch (e) {
    if (arg0.__internalInstanceHandle > null) {
      return null;
    } else {
      return closure_3.getNodeFromInternalInstanceHandle(arg0.__internalInstanceHandle);
    }
  }

};
  exports.getInternalInstanceHandleFromPublicInstance = function getInternalInstanceHandleFromPublicInstance() { /* body not rendered: F1944 */ };
  closure_0 = require(122);
  const _module = require(123);
  if (!_module) {
    const obj = { default: null };
    obj.default = _module;
    tmp3 = obj;
  } else {
    tmp3 = _module;
  }
  closure_1 = tmp3;
  const _module1 = require(130);
  if (!_module1) {
    const obj1 = { default: null };
    obj1.default = _module1;
    tmp5 = obj1;
  } else {
    tmp5 = _module1;
  }
  closure_2 = tmp5;
  const _module2 = require(38);
  closure_129_0 = _module2;
  closure_129_1 = undefined;
  if (!_module2) {
    const obj4 = {};
    closure_129_1 = obj4;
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
      obj.get = function get() { /* body not rendered: F10207 */ };
      ownPropertyDescriptor = obj;
    }
    defineProperty(tmp4, arg0, ownPropertyDescriptor);
  }

});
    }
    obj4.default = _module2;
    tmp7 = obj4;
  } else {
    tmp7 = _module2;
  }
  closure_3 = tmp7;
}
