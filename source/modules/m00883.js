module.exports = function f885(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _react() {

  let tmp;
  try {
    tmp = closure_0;
  } catch (e) {
    const tmpResult = tmp(closure_1[0]);
    closure_129_0 = tmpResult;
    closure_2 = function _react() {

  return closure_0;

};
    return tmpResult;
  }

};
  closure_3 = function isChildOfType() {
  var arg0, arg1;

  let isValidElementResult = closure_2().isValidElement(arg0);
  if (isValidElementResult) {
    isValidElementResult = arg0.type === arg1;
  }
  return isValidElementResult;

};
  closure_4 = function getFirstChildOfType() {
  var arg0, arg1;

  closure_0 = arg1;
  const Children = closure_2().Children;
  const toArrayResult = Children.toArray(arg0);
  return toArrayResult.find(function() { /* body not rendered: F9239 */ });

};
  closure_5 = function getAllChildrenOfType() {
  var arg0, arg1;

  closure_0 = arg1;
  const Children = closure_2().Children;
  const toArrayResult = Children.toArray(arg0);
  return toArrayResult.filter(() => { /* body not rendered: F9240 */ });

};
  closure_6 = function getAllChildrenNotOfType() {
  var arg0, arg1;

  closure_0 = arg1;
  const Children = closure_2().Children;
  const toArrayResult = Children.toArray(arg0);
  return toArrayResult.filter(function() { /* body not rendered: F9241 */ });

};
  closure_7 = function filterAllowedChildrenElements() {
  var arg0, arg1;

  closure_0 = arg1;
  const Children = closure_2().Children;
  const toArrayResult = Children.toArray(arg0);
  return toArrayResult.filter(function() { /* body not rendered: F9242 */ });

};
  const obj = {};
  Object.defineProperty(obj, "filterAllowedChildrenElements", { get: function filterAllowedChildrenElements() {

  return closure_7;

}, set: undefined });
  Object.defineProperty(obj, "getAllChildrenNotOfType", { get: function getAllChildrenNotOfType() {

  return closure_6;

}, set: undefined });
  Object.defineProperty(obj, "getAllChildrenOfType", { get: function getAllChildrenOfType() {

  return closure_5;

}, set: undefined });
  Object.defineProperty(obj, "getFirstChildOfType", { get: function getFirstChildOfType() {

  return closure_4;

}, set: undefined });
  Object.defineProperty(obj, "isChildOfType", { get: function isChildOfType() {

  return closure_3;

}, set: undefined });
  for (const key10029 in obj) {
    let tmp2 = key10029;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10029).get;
    let definePropertyResult1 = defineProperty(exports, key10029, obj1);
    continue;
  }
}
