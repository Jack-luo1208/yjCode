module.exports = function f1004(global, require, importDefault, importAll, module, exports, dependencyMap) {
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
  closure_4 = function useRootNavigation() {

  let useResult = closure_2().use(closure_3.NavigationContainerRefContext);
  if (useResult > null) {
    useResult = null;
  }
  return useResult;

};
  const obj = { enumerable: true, get() {

  return closure_4;

} };
  Object.defineProperty(exports, "useRootNavigation", obj);
  closure_3 = require(633);
}
