module.exports = function f126(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let obj3;
  let obj5;
  const obj = { enumerable: true, get() { /* body not rendered: F1977 */ } };
  Object.defineProperty(exports, "default", obj);
  const obj1 = { enumerable: true, get() { /* body not rendered: F1978 */ } };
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
      const item = keys.forEach(function() { /* body not rendered: F7777 */ });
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
