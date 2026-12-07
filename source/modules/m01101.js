module.exports = function f1103(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  let tmp6;
  const obj = { enumerable: true, get() { /* body not rendered: F7226 */ } };
  Object.defineProperty(exports, "Split", obj);
  const _module = require(1102);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  const _module1 = require(1103);
  if (!_module1) {
    const obj4 = { default: null };
    obj4.default = _module1;
    tmp6 = obj4;
  } else {
    tmp6 = _module1;
  }
  closure_0 = { Host: tmp4.default, Column: tmp6.default.Column, Inspector: tmp6.default.Inspector };
}
