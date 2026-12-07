module.exports = function f724(global, require, importDefault, importAll, module, exports, dependencyMap) {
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
  closure_6 = function NavigationActivityProvider() {
  var arg0;

  let activityDisabled;
  let activityThreshold;
  let children;
  ({ activityThreshold, activityDisabled, children } = arg0);
  let tmp3;
  const useResult = closure_3().use(closure_5);
  const jsx = closure_2().jsx;
  const tmp = closure_5;
  if (!activityDisabled) {
    tmp3 = useResult;
  }
  const obj = { value: tmp3, children: closure_2().jsx(closure_4, { value: activityThreshold, children }) };
  return jsx(tmp, obj);

};
  closure_7 = function useActivityThreshold() {

  return closure_3().use(closure_4);

};
  const obj = {};
  Object.defineProperty(obj, "AncestorHiddenContext", { get: function AncestorHiddenContext() {

  return closure_5;

}, set: undefined });
  Object.defineProperty(obj, "NavigationActivityProvider", { get: function NavigationActivityProvider() {

  return closure_6;

}, set: undefined });
  Object.defineProperty(obj, "useActivityThreshold", { get: function useActivityThreshold() {

  return closure_7;

}, set: undefined });
  for (const key10023 in obj) {
    let tmp2 = key10023;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10023).get;
    let definePropertyResult1 = defineProperty(exports, key10023, obj1);
    continue;
  }
  closure_4 = closure_3().createContext(undefined);
  closure_5 = closure_3().createContext(undefined);
}
