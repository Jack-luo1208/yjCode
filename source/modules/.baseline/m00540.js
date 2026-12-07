module.exports = function f542(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  const obj = { enumerable: true, get() { /* body not rendered: F4564 */ } };
  Object.defineProperty(exports, "default", obj);
  const _module = require(541);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_0 = tmp4;
  function uuidv4() { /* body not rendered: F4562 */ }
  function uuidv5() { /* body not rendered: F4563 */ }
  closure_1 = { v4: uuidv4, v5: uuidv5, namespace: require(542).Uuidv5Namespace };
  const obj4 = { v4: uuidv4, v5: uuidv5, namespace: require(542).Uuidv5Namespace };
}
