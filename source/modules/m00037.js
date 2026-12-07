module.exports = function f39(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp3;
  exports.createReactNativeDocumentInstanceHandle = function createReactNativeDocumentInstanceHandle() { /* body not rendered: F1554 */ };
  exports.getNativeNodeReferenceFromReactNativeDocumentInstanceHandle = function getNativeNodeReferenceFromReactNativeDocumentInstanceHandle() { /* body not rendered: F1555 */ };
  exports.getPublicInstanceFromReactNativeDocumentInstanceHandle = function getPublicInstanceFromReactNativeDocumentInstanceHandle() {
  var arg0;

  return closure_0.getPublicInstanceFromRootTag(Number(arg0));

};
  exports.isReactNativeDocumentInstanceHandle = function isReactNativeDocumentInstanceHandle() { /* body not rendered: F1557 */ };
  const _module = require(38);
  closure_129_0 = _module;
  closure_129_1 = undefined;
  if (!_module) {
    const obj = {};
    closure_129_1 = obj;
    if (_module) {
      const _Object = Object;
      const keys = Object.keys(_module);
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
      obj.get = function get() { /* body not rendered: F10190 */ };
      ownPropertyDescriptor = obj;
    }
    defineProperty(tmp4, arg0, ownPropertyDescriptor);
  }

});
    }
    obj.default = _module;
    tmp3 = obj;
  } else {
    tmp3 = _module;
  }
  closure_0 = tmp3;
}
