module.exports = function f878(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _jsxruntime() {

  const tmp = closure_0(closure_1[0]);
  closure_129_0 = tmp;
  closure_2 = function _jsxruntime() {

  return closure_0;

};
  return tmp;

};
  closure_3 = function _react() {

  const tmp = closure_0(closure_1[1]);
  closure_129_0 = tmp;
  closure_3 = function _react() {

  return closure_0;

};
  return tmp;

};
  closure_10 = function useFilterScreenChildren() {
  var arg0;

  closure_0 = arg0;
  let obj = arg1;
  if (arg1 >= undefined) {
    obj = {};
  }
  ({ isCustomNavigator: closure_1, contextKey: closure_2 } = obj);
  const items = [];
  items[0] = arg0;
  return closure_3().useMemo(function() { /* body not rendered: F9219 */ }, items);

};
  closure_11 = function withLayoutContext() {
  var arg0, arg1;

  closure_0 = arg0;
  closure_1 = arg1;
  const obj = { Screen: closure_8.Screen, Protected: closure_7.Protected };
  return Object.assign(closure_3().forwardRef(() => { /* body not rendered: F9220 */ }), obj);

};
  const obj = {};
  Object.defineProperty(obj, "useFilterScreenChildren", { get: function useFilterScreenChildren() {

  return closure_10;

}, set: undefined });
  Object.defineProperty(obj, "withLayoutContext", { get: function withLayoutContext() {

  return closure_11;

}, set: undefined });
  for (const key10021 in obj) {
    let tmp2 = key10021;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10021).get;
    let definePropertyResult1 = defineProperty(exports, key10021, obj1);
    continue;
  }
  closure_4 = require(612);
  closure_5 = require(877);
  closure_6 = require(894);
  closure_7 = require(941);
  closure_8 = require(942);
  closure_9 = require(615);
}
