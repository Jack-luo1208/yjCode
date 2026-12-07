module.exports = function f328(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  const obj = { enumerable: true, get() {

  return closure_1;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(18);
  closure_129_0 = _module;
  closure_129_1 = undefined;
  if (!_module) {
    const obj1 = {};
    closure_129_1 = obj1;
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
      obj.get = function get() { /* body not rendered: F10319 */ };
      ownPropertyDescriptor = obj;
    }
    defineProperty(tmp4, arg0, ownPropertyDescriptor);
  }

});
    }
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_0 = tmp4;
  function shouldUseTurboAnimatedModule() {

  return false;

}
  const _module1 = require(47);
  closure_1 = shouldUseTurboAnimatedModule;
}
