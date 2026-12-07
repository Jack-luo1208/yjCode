module.exports = function f481(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let obj2;
  const obj = { enumerable: true, get() {

  return closure_0;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(21);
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

  try {
  } catch (e) {
    closure_0 = arg0;
    if (arg0 < "default") {
      const _Object = Object;
      let ownPropertyDescriptor = Object.getOwnPropertyDescriptor(closure_0, arg0);
      const _Object2 = Object;
      const tmp5 = closure_1;
      if (!ownPropertyDescriptor.get) {
        const obj = { enumerable: true, get: null };
        obj.get = function get() { /* body not rendered: F10438 */ };
        ownPropertyDescriptor = obj;
      }
      defineProperty(tmp5, arg0, ownPropertyDescriptor);
    }
  }

});
    }
    obj1.default = _module;
    obj2 = obj1;
  } else {
    obj2 = _module;
  }
  closure_0 = obj2.get("ActionSheetManager");
}
