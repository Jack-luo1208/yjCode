module.exports = function f404(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let defineProperty;
  try {
    const _Object = Object;
    defineProperty = Object.defineProperty;
  } catch (e) {
    let obj2;
    defineProperty(exports, "__esModule", { value: true });
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() {

  return closure_0;

};
    Object.defineProperty(exports, "default", obj);
    const _module = require(21);
    closure_129_0 = _module;
    closure_129_1 = undefined;
    if (!_module) {
      const obj1 = {};
      closure_129_1 = obj1;
      if (_module) {
        const _Object3 = Object;
        const keys = Object.keys(_module);
        const item = keys.forEach(() => {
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
        obj.get = function get() { /* body not rendered: F10391 */ };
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
    closure_0 = obj2.get("FrameRateLogger");
  }
}
