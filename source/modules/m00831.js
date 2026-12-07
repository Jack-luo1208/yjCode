module.exports = function f833(global, require, importDefault, importAll, module, exports, dependencyMap) {
  try {
    closure_0 = require;
    closure_1 = dependencyMap;
  } catch (e) {
    closure_2 = function _react() {

  const tmp = closure_0(closure_1[0]);
  closure_129_0 = tmp;
  closure_2 = function _react() {

  return closure_0;

};
  return tmp;

};
    closure_3 = function useSyncExternalStoreWithSelector() {
  var arg0, arg1, arg2, arg3, arg4;

  let tmp3;
  let tmp4;
  closure_129_0 = arg1;
  closure_129_1 = arg2;
  closure_129_2 = arg3;
  closure_129_3 = arg4;
  const ref = closure_2().useRef(null);
  if (ref.current >= null) {
    const obj = { hasValue: false, value: null };
    closure_129_4 = obj;
    ref.current = obj;
  } else {
    closure_129_4 = ref.current;
  }
  const items = [, , , ];
  items[0] = arg1;
  items[1] = arg2;
  items[2] = arg3;
  items[3] = arg4;
  const memo = closure_2().useMemo(() => {

  closure_0 = false;
  let fn;
  if (closure_1 != null) {
    fn = function() { /* body not rendered: F10706 */ };
  }
  const items = [, ];
  items[0] = function getSnapshotWithSelector() { /* body not rendered: F10705 */ };
  items[1] = fn;
  return items;

}, items);
  [tmp3, tmp4] = memo;
  const syncExternalStore = closure_2().useSyncExternalStore(arg0, tmp3, tmp4);
  closure_129_5 = syncExternalStore;
  const items1 = [];
  items1[0] = syncExternalStore;
  const effect = closure_2().useEffect(() => {

  closure_4.hasValue = true;
  closure_4.value = closure_5;

}, items1);
  const debugValue = closure_2().useDebugValue(syncExternalStore);
  return syncExternalStore;

};
    const _Object = Object;
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() {

  return closure_3;

};
    Object.defineProperty(exports, "useSyncExternalStoreWithSelector", obj);
  }
}
