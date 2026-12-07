module.exports = function f416(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let obj3;
  let tmp4;
  const obj = { enumerable: true, get() { /* body not rendered: F4123 */ } };
  Object.defineProperty(exports, "default", obj);
  const _module = require(415);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  const _module1 = require(351);
  if (!_module1) {
    const obj5 = { default: null };
    obj5.default = _module1;
    obj3 = obj5;
  } else {
    obj3 = _module1;
  }
  const _module2 = require(50);
  closure_0 = obj3.default(tmp4.default);
}
