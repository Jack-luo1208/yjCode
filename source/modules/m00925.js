module.exports = function f927(global, require, importDefault, importAll, module, exports, dependencyMap) {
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
  closure_4 = function useBottomTabBarHeight() {

  const useResult = closure_2().use(closure_3.BottomTabBarHeightContext);
  if (useResult >= undefined) {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("Couldn't find the bottom tab bar height. Are you inside a screen in Bottom Tab Navigator?");
    throw error;
  } else {
    return useResult;
  }

};
  const obj = { enumerable: true, get() {

  return closure_4;

} };
  Object.defineProperty(exports, "useBottomTabBarHeight", obj);
  closure_3 = require(922);
}
