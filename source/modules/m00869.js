module.exports = function f871(global, require, importDefault, importAll, module, exports, dependencyMap) {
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
  closure_6 = function registryReducer() { /* body not rendered: F6080 */ };
  closure_7 = function useCompositionRegistry() {

  let tmp2;
  const reducer = closure_2().useReducer(closure_6, {});
  [tmp2, ] = reducer;
  const callback = closure_2().useCallback(function() {
  var arg0, arg1;

  const obj = { type: "set", routeKey: arg0, options: arg1 };
  closure_0(obj);

}, []);
  closure_129_1 = callback;
  const callback1 = closure_2().useCallback(function() {
  var arg0, arg1;

  const obj = { type: "unset", routeKey: arg0, options: arg1 };
  closure_0(obj);

}, []);
  closure_129_2 = callback1;
  const items = [, ];
  items[0] = callback;
  items[1] = callback1;
  const obj = { registry: tmp2, contextValue: closure_2().useMemo(function() {

  return { set: closure_1, unset: closure_2 };

}, items) };
  return obj;

};
  closure_8 = function useCompositionOption() {
  var arg0;

  closure_129_0 = arg0;
  const useResult = closure_2().use(closure_5);
  if (useResult) {
    const route = closure_3.useRoute();
    closure_129_1 = route;
    closure_129_2 = useResult.set;
    const unset = useResult.unset;
    closure_129_3 = unset;
    const items = [, , , ];
    items[0] = route.key;
    items[1] = useResult.set;
    items[2] = unset;
    items[3] = arg0;
    const safeLayoutEffect = closure_4.useSafeLayoutEffect(() => {

  closure_2(closure_1.key, closure_0);
  return () => {

  try {
  } catch (e) {
    closure_3(closure_1.key, closure_0);
  }

};

}, items);
  } else {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("useCompositionOption must be used within a RouterCompositionOptionsProvider. This is likely a bug in Expo Router.");
    throw error;
  }

};
  const obj = {};
  Object.defineProperty(obj, "CompositionContext", { get: function CompositionContext() {

  return closure_5;

}, set: undefined });
  Object.defineProperty(obj, "registryReducer", { get: function registryReducer() {

  return closure_6;

}, set: undefined });
  Object.defineProperty(obj, "useCompositionOption", { get: function useCompositionOption() {

  return closure_8;

}, set: undefined });
  Object.defineProperty(obj, "useCompositionRegistry", { get: function useCompositionRegistry() {

  return closure_7;

}, set: undefined });
  for (const key10025 in obj) {
    let tmp2 = key10025;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10025).get;
    let definePropertyResult1 = defineProperty(exports, key10025, obj1);
    continue;
  }
  closure_3 = require(633);
  closure_4 = require(870);
  closure_5 = closure_2().createContext(null);
}
