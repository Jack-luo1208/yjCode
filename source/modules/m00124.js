module.exports = function f126(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let obj3;
  let obj5;
  const obj = { enumerable: true, get() {

  return closure_1;

} };
  Object.defineProperty(exports, "default", obj);
  const obj1 = { enumerable: true, get() {

  return closure_0;

} };
  Object.defineProperty(exports, "Commands", obj1);
  const _module = require(59);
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
      obj.get = function get() { /* body not rendered: F10209 */ };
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
  const _module1 = require(111);
  if (!_module1) {
    const obj8 = { default: null };
    obj8.default = _module1;
    obj5 = obj8;
  } else {
    obj5 = _module1;
  }
  const value = obj3.get("RCTView", () => { /* body not rendered: F1979 */ });
  closure_0 = obj5.default({ supportedCommands: ["focus", "blur", "hotspotUpdate", "setPressed"] });
  closure_1 = value;
}
