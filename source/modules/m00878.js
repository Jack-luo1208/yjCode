module.exports = function f880(global, require, importDefault, importAll, module, exports, dependencyMap) {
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
  closure_4 = function usePreviewInfo() {

  const useResult = closure_2().use(closure_3);
  const obj = { isPreview: useResult };
  HermesBuiltin.arraySpread(obj, useResult);
  return obj;

};
  closure_5 = function useIsPreview() {

  const useResult = closure_2().use(closure_3);
  const obj = { isPreview: useResult };
  HermesBuiltin.arraySpread(obj, useResult);
  return obj.isPreview;

};
  const obj = {};
  Object.defineProperty(obj, "PreviewRouteContext", { get: function PreviewRouteContext() {

  return closure_3;

}, set: undefined });
  Object.defineProperty(obj, "useIsPreview", { get: function useIsPreview() {

  return closure_5;

}, set: undefined });
  Object.defineProperty(obj, "usePreviewInfo", { get: function usePreviewInfo() {

  return closure_4;

}, set: undefined });
  for (const key10022 in obj) {
    let tmp2 = key10022;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10022).get;
    let definePropertyResult1 = defineProperty(exports, key10022, obj1);
    continue;
  }
  closure_3 = closure_2().createContext(undefined);
}
