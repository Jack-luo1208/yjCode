module.exports = function f961(global, require, importDefault, importAll, module, exports, dependencyMap) {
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
  closure_4 = function useToolbarPlacement() {

  return closure_2().useContext(closure_3);

};
  closure_6 = function useToolbarColors() {

  return closure_2().useContext(closure_5);

};
  const obj = {};
  Object.defineProperty(obj, "ToolbarColorContext", { get: function ToolbarColorContext() {

  return closure_5;

}, set: undefined });
  Object.defineProperty(obj, "ToolbarPlacementContext", { get: function ToolbarPlacementContext() {

  return closure_3;

}, set: undefined });
  Object.defineProperty(obj, "useToolbarColors", { get: function useToolbarColors() {

  return closure_6;

}, set: undefined });
  Object.defineProperty(obj, "useToolbarPlacement", { get: function useToolbarPlacement() {

  return closure_4;

}, set: undefined });
  for (const key10024 in obj) {
    let tmp3 = key10024;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    let _Object = Object;
    obj1.get = _Object2.getOwnPropertyDescriptor(obj, key10024).get;
    let definePropertyResult1 = defineProperty(exports, key10024, obj1);
    continue;
  }
  closure_3 = closure_2().createContext(null);
  closure_5 = closure_2().createContext({});
}
