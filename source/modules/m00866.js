module.exports = function f868(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _ReactNativeStyleAttributes() {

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
  closure_2 = function _ReactNativeStyleAttributes() {

  return closure_0;

};
  return tmp2;

};
  closure_3 = function processFonts() {
  var arg0;

  const fontFamily = closure_2().default.fontFamily;
  let _process;
  if (fontFamily != null) {
    _process = fontFamily.process;
  }
  if (typeof _process === "function") {
    return arg0.map(_process);
  } else {
    return arg0;
  }

};
  const obj = { enumerable: true, get() {

  return closure_3;

} };
  Object.defineProperty(exports, "processFonts", obj);
}
