module.exports = function f48(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let obj2;
  const obj = { enumerable: true, get() { /* body not rendered: F1590 */ } };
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
      const item = keys.forEach(function() { /* body not rendered: F7718 */ });
    }
    obj1.default = _module;
    obj2 = obj1;
  } else {
    obj2 = _module;
  }
  require(47).default;
  closure_0 = obj2.getEnforcing("ExceptionsManager");
  const obj5 = { reportFatalException() { /* body not rendered: F1591 */ }, reportSoftException() { /* body not rendered: F1592 */ }, dismissRedbox() { /* body not rendered: F1593 */ }, reportException() { /* body not rendered: F1594 */ } };
  closure_1 = obj5;
  closure_2 = obj5;
}
