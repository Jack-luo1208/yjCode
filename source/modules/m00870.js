module.exports = function f872(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let fn;
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _react() {

  const tmp = closure_0(closure_1[0]);
  closure_129_0 = tmp;
  closure_2 = function _react() {

  return closure_0;

};
  return tmp;

};
  const obj = { enumerable: true, get() {

  return closure_3;

} };
  Object.defineProperty(exports, "useSafeLayoutEffect", obj);
  if (typeof window !== "undefined") {
    fn = closure_2().useLayoutEffect;
  } else {
    fn = function() { /* body not rendered: F6089 */ };
  }
  closure_3 = fn;
}
