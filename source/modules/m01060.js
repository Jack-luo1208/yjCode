module.exports = function f1062(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _expoconstants() {

  let tmp2;
  const tmp = closure_0(closure_1[0]);
  if (!tmp) {
    const obj = { default: null };
    obj.default = tmp;
    tmp2 = obj;
  } else {
    tmp2 = tmp;
  }
  closure_129_0 = tmp2;
  closure_2 = function _expoconstants() {

  return closure_0;

};
  return tmp2;

};
  closure_3 = function _react() {

  const tmp = closure_0(closure_1[1]);
  closure_129_0 = tmp;
  closure_3 = function _react() {

  return closure_0;

};
  return tmp;

};
  closure_4 = function _reactnative() {

  const tmp = closure_0(closure_1[2]);
  closure_129_0 = tmp;
  closure_4 = function _reactnative() {

  return closure_0;

};
  return tmp;

};
  closure_12 = function useRouterConfig() {
  var arg0, arg1, arg2;

  closure_0 = arg0;
  closure_1 = arg1;
  closure_2 = arg2;
  const expoConfig = closure_2().default.expoConfig;
  let router;
  if (expoConfig != null) {
    const extra = expoConfig.extra;
    if (extra != null) {
      router = extra.router;
    }
  }
  closure_3 = router;
  const items = [, , , ];
  items[0] = router;
  items[1] = arg0;
  items[2] = arg1;
  items[3] = arg2;
  const memo = closure_3().useMemo(() => { /* body not rendered: F9695 */ }, items);
  const effect = closure_3().useEffect(() => {

  return closure_10.cancelSplashScreenAnimationFrame;

}, []);
  return memo;

};
  const obj = { enumerable: true, get() {

  return closure_12;

} };
  Object.defineProperty(exports, "useRouterConfig", obj);
  closure_5 = require(671);
  closure_6 = require(1061);
  closure_7 = require(1062);
  closure_8 = require(1063);
  closure_9 = require(894);
  closure_10 = require(940);
  closure_11 = require(672);
}
