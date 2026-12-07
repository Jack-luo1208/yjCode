module.exports = function f872(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let fn;
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _react() { /* body not rendered: F6087 */ };
  const obj = { enumerable: true, get() { /* body not rendered: F6088 */ } };
  Object.defineProperty(exports, "useSafeLayoutEffect", obj);
  if (typeof window !== "undefined") {
    fn = closure_2().useLayoutEffect;
  } else {
    fn = function() { /* body not rendered: F6089 */ };
  }
  closure_3 = fn;
}
