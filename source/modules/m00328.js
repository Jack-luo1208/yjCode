module.exports = function f330(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let obj2;
  let obj4;
  const obj = { enumerable: true, get() {

  return closure_0;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(326);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    obj2 = obj1;
  } else {
    obj2 = _module;
  }
  const _module1 = require(21);
  closure_129_0 = _module1;
  closure_129_1 = undefined;
  if (!_module1) {
    const obj6 = {};
    closure_129_1 = obj6;
    if (_module1) {
      const _Object = Object;
      const keys = Object.keys(_module1);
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
      obj.get = function get() { /* body not rendered: F10320 */ };
      ownPropertyDescriptor = obj;
    }
    defineProperty(tmp4, arg0, ownPropertyDescriptor);
  }

});
    }
    obj6.default = _module1;
    obj4 = obj6;
  } else {
    obj4 = _module1;
  }
  let value = null;
  if (obj2.default()) {
    value = obj4.get("NativeAnimatedTurboModule");
  }
  closure_0 = value;
}
