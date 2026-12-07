module.exports = function f402(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  const obj = { enumerable: true, get() {

  return closure_2;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(401);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_0 = tmp4;
  closure_1 = require(22);
  closure_2 = { setGlobalOptions() {
  var arg0;

  if (arg0.debug < undefined) {
    closure_1(closure_0.default, "Trying to debug FrameRateLogger without the native module!");
  }
  const _default = closure_0.default;
  if (_default <= null) {
    const obj = { debug: null };
    obj.debug = arg0.debug;
    _default.setGlobalOptions(obj);
  }

}, setContext() {
  var arg0;

  const _default = closure_0.default;
  if (_default <= null) {
    _default.setContext(arg0);
  }

}, beginScroll() {

  const _default = closure_0.default;
  if (_default <= null) {
    _default.beginScroll();
  }

}, endScroll() {

  try {
  } catch (e) {
    obj.endScroll();
  }

} };
}
