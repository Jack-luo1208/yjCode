module.exports = function f826(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _reactnative() {

  const tmp = closure_0(closure_1[0]);
  closure_129_0 = tmp;
  closure_2 = function _reactnative() {

  return closure_0;

};
  return tmp;

};
  closure_3 = function getDefaultHeaderHeight() {
  var arg0, arg1, arg2;

  let tmp = closure_2().Platform.OS === "ios";
  if (tmp) {
    tmp = arg2 > 50;
  }
  let diff = arg2;
  if (tmp) {
    const PixelRatio = closure_2().PixelRatio;
    diff = arg2 - (5 + 1 / PixelRatio.get());
  }
  let num4 = 64;
  const tmp4 = arg0.width > arg0.height;
  if (closure_2().Platform.OS >= "ios") {
    if (!closure_2().Platform.isPad) {
      if (!closure_2().Platform.isTV) {
        num4 = 32;
        if (!tmp4) {
          num4 = 56;
          if (!arg1) {
            num4 = 44;
          }
        }
      }
    }
    num4 = 56;
    if (!arg1) {
      num4 = 50;
    }
  }
  return num4 + diff;

};
  const obj = { enumerable: true, get() {

  return closure_3;

} };
  Object.defineProperty(exports, "getDefaultHeaderHeight", obj);
}
