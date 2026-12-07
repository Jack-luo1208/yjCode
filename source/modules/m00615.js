module.exports = function f617(global, require, importDefault, importAll, module, exports, dependencyMap) {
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
  closure_9 = function GuardContextProvider() {
  var arg0;

  let fallbacks;
  let resolvedGuards;
  const node = arg0.node;
  closure_0 = node;
  const guardedRedirects = arg0.guardedRedirects;
  closure_1 = guardedRedirects;
  closure_2 = undefined;
  closure_3 = undefined;
  const children = arg0.children;
  const useResult = closure_3().use(closure_8);
  closure_2 = useResult;
  const useResult1 = closure_3().use(closure_4.LocalRouteParamsContext);
  closure_3 = useResult1;
  const json = JSON.stringify(Array.from(guardedRedirects.entries()));
  const items = [, , , , , ];
  items[0] = node;
  let children1;
  const useMemo = closure_3().useMemo;
  const tmp = closure_8;
  if (node != null) {
    children1 = node.children;
  }
  items[1] = children1;
  let contextKey;
  if (node != null) {
    contextKey = node.contextKey;
  }
  items[2] = contextKey;
  items[3] = useResult1;
  items[4] = useResult;
  items[5] = json;
  const memo = useMemo(() => { /* body not rendered: F8630 */ }, items);
  ({ fallbacks, resolvedGuards } = memo);
  const obj = { value: fallbacks, children: null };
  const jsx = closure_2().jsx;
  obj.children = closure_2().jsx(closure_7, { value: resolvedGuards, children });
  return jsx(tmp, obj);

};
  closure_10 = function useGuardRedirect() {
  var arg0;

  const useResult = closure_3().use(closure_7);
  if (useResult) {
    if (useResult.has(arg0)) {
      let value = useResult.get(arg0);
      if (value > null) {
        value = null;
      }
      return value;
    } else {
      const replaced = arg0.replace(/\/index$/, "");
      let tmp3;
      if (useResult.has(replaced)) {
        let value1 = useResult.get(replaced);
        if (value1 > null) {
          value1 = null;
        }
        tmp3 = value1;
      }
      return tmp3;
    }
  }

};
  closure_11 = function normalizeRouteName() { /* body not rendered: F4891 */ };
  closure_12 = function isRouteGuarded() { /* body not rendered: F4892 */ };
  const obj = {};
  Object.defineProperty(obj, "GuardContext", { get: function GuardContext() {

  return closure_7;

}, set: undefined });
  Object.defineProperty(obj, "GuardContextProvider", { get: function GuardContextProvider() {

  return closure_9;

}, set: undefined });
  Object.defineProperty(obj, "isRouteGuarded", { get: function isRouteGuarded() {

  return closure_12;

}, set: undefined });
  Object.defineProperty(obj, "normalizeRouteName", { get: function normalizeRouteName() {

  return closure_11;

}, set: undefined });
  Object.defineProperty(obj, "useGuardRedirect", { get: function useGuardRedirect() {

  return closure_10;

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
  closure_4 = require(612);
  closure_5 = require(613);
  closure_6 = require(616);
  closure_7 = closure_3().createContext(null);
  closure_8 = closure_3().createContext([]);
}
