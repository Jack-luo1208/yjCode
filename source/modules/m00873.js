module.exports = function f875(global, require, importDefault, importAll, module, exports, dependencyMap) {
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
  closure_6 = function createOpenPreviewKeyStore() { /* body not rendered: F6098 */ };
  closure_7 = function LinkPreviewContextProvider() {
  var arg0;

  let tmp2;
  closure_0 = undefined;
  closure_1 = undefined;
  const children = arg0.children;
  const state = closure_3().useState(closure_6);
  [tmp2] = state;
  const syncExternalStore = closure_3().useSyncExternalStore(tmp2.subscribe, tmp2.getSnapshot, tmp2.getSnapshot);
  const items = [];
  items[0] = tmp2;
  const callback = closure_3().useCallback(() => {
  var arg0;

  const result = closure_0.set(arg0);

}, items);
  closure_1 = callback;
  const items1 = [, ];
  items1[0] = callback;
  items1[1] = tmp2;
  const effect = closure_3().useEffect(() => { /* body not rendered: F9211 */ }, items1);
  const obj = { value: { isStackAnimationDisabled: syncExternalStore !== undefined, openPreviewKey: syncExternalStore, getOpenPreviewKey: tmp2.getSnapshot, setOpenPreviewKey: callback }, children };
  return closure_2().jsx(closure_5.Provider, obj);

};
  const obj = {};
  Object.defineProperty(obj, "LinkPreviewContextProvider", { get: function LinkPreviewContextProvider() {

  return closure_7;

}, set: undefined });
  Object.defineProperty(obj, "useLinkPreviewContext", { get: function useLinkPreviewContext() {

  return closure_8;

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
  closure_4 = require(874);
  closure_5 = closure_3().createContext(undefined);
  closure_8 = function useLinkPreviewContext() {

  const useResult = closure_3().use(closure_5);
  if (useResult > null) {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("useLinkPreviewContext must be used within a LinkPreviewContextProvider. This is likely a bug in Expo Router.");
    throw error;
  } else {
    return useResult;
  }

};
}
