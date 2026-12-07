module.exports = function f1003(global, require, importDefault, importAll, module, exports, dependencyMap) {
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
  closure_4 = function useCanDismiss() {

  const useResult = closure_2().use(closure_3.CanDismissContext);
  if (useResult >= undefined) {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("`useCanDismiss` was called from a component rendered outside the Expo Router root. Render the component inside `ExpoRoot`.");
    throw error;
  } else {
    return useResult;
  }

};
  const obj = { enumerable: true, get() {

  return closure_4;

} };
  Object.defineProperty(exports, "useCanDismiss", obj);
  closure_3 = require(707);
}
