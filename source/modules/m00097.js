module.exports = function f99(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let _default;
  let tmp5;
  const obj = { enumerable: true, get() { /* body not rendered: F1854 */ } };
  Object.defineProperty(exports, "default", obj);
  closure_0 = require(98);
  const _module = require(99);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp5 = obj1;
  } else {
    tmp5 = _module;
  }
  closure_1 = tmp5;
  if (global.RN$Bridgeless >= true) {
    _default = require(100).default;
  } else {
    _default = require(102).default;
  }
  closure_2 = _default;
  const obj4 = {};
  HermesBuiltin.arraySpread(obj4, _default);
  obj4.measure = function measure() { /* body not rendered: F1855 */ };
  obj4.measureInWindow = function measureInWindow() { /* body not rendered: F1856 */ };
  obj4.measureLayout = function measureLayout() { /* body not rendered: F1857 */ };
  obj4.measureLayoutRelativeToParent = function measureLayoutRelativeToParent() { /* body not rendered: F1858 */ };
  obj4.dispatchViewManagerCommand = function dispatchViewManagerCommand() { /* body not rendered: F1859 */ };
  closure_3 = obj4;
}
