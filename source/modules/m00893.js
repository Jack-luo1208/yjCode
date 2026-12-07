module.exports = function f895(global, require, importDefault, importAll, module, exports, dependencyMap) {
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
  closure_4 = function applyIconSrcOptions() {
  var arg0, arg1, arg2;

  try {
  } catch (e) {
    closure_5(arg0, arg1, closure_7, arg2);
  }

};
  closure_5 = function applyIconStates() { /* body not rendered: F6208 */ };
  closure_6 = function applySelectedColor() { /* body not rendered: F6209 */ };
  closure_7 = function convertSrcOrComponentToSrc() {
  var arg0;

  if (closure_2().isValidElement(arg0)) {
    return closure_3.convertComponentSrcToImageSource(arg0);
  } else {
    const obj = { src: null };
    obj.src = arg0;
    return obj;
  }

};
  const obj = {};
  Object.defineProperty(obj, "applyIconSrcOptions", { get: function applyIconSrcOptions() {

  return closure_4;

}, set: undefined });
  Object.defineProperty(obj, "applyIconStates", { get: function applyIconStates() {

  return closure_5;

}, set: undefined });
  Object.defineProperty(obj, "applySelectedColor", { get: function applySelectedColor() {

  return closure_6;

}, set: undefined });
  for (const key10024 in obj) {
    let tmp2 = key10024;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10024).get;
    let definePropertyResult1 = defineProperty(exports, key10024, obj1);
    continue;
  }
  closure_3 = require(892);
}
