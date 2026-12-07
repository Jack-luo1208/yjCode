module.exports = function f1012(global, require, importDefault, importAll, module, exports, dependencyMap) {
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
    closure_10 = function useLoaderData() {

  try {
  } catch (e) {
    const useResult = closure_2().use(closure_4.LoaderContext);
    const useResult1 = closure_2().use(closure_5.ServerDataLoaderContext);
    const client = useResult.client;
    closure_0 = client;
    const store = useResult.store;
    closure_1 = store;
    const currentRouteInfo = closure_9.useCurrentRouteInfo();
    closure_2 = currentRouteInfo;
    const contextKey = closure_3.useContextKey();
    closure_3 = contextKey;
    const items = [, ];
    items[0] = contextKey;
    items[1] = currentRouteInfo;
    const memo = closure_2().useMemo(() => { /* body not rendered: F9496 */ }, items);
    closure_4 = memo;
    const state = closure_2().useState(0);
    const iter = state[Symbol.iterator]();
    iter.next();
    let tmp19 = iter === undefined;
    let nextResult1;
    if (!tmp19) {
      tmp19 = tmp22;
      if (!tmp19) {
        nextResult1 = iter.next();
        tmp19 = tmp22;
      }
    }
    closure_5 = nextResult1;
    if (!tmp19) {
      iter.return();
    }
    if (!useResult1) {
      const _globalThis = globalThis;
      if (__EXPO_ROUTER_LOADER_DATA__) {
        if (memo in __EXPO_ROUTER_LOADER_DATA__) {
          store.seed(memo, __EXPO_ROUTER_LOADER_DATA__[memo]);
          delete __EXPO_ROUTER_LOADER_DATA__[tmp12];
        }
      }
    }
    closure_6 = store.get(memo);
    const items1 = [, , ];
    items1[0] = client;
    items1[1] = memo;
    items1[2] = store;
    const effect = closure_2().useEffect(() => { /* body not rendered: F9497 */ }, items1);
    if (useResult1) {
      return useResult1[memo];
    } else {
      const loaderData = closure_6.readLoaderData(useResult, memo, closure_8.fetchLoader);
      let tmp33 = loaderData;
      const use = closure_2().use;
      if (!(loaderData instanceof Promise)) {
        tmp33 = closure_11(loaderData);
      }
      return use(tmp33);
    }
  }

};
    closure_11 = function fulfilled() { /* body not rendered: F6749 */ };
    const _Object = Object;
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() {

  return closure_10;

};
    Object.defineProperty(exports, "useLoaderData", obj);
    closure_3 = require(612);
    closure_4 = require(902);
    closure_5 = require(1011);
    closure_6 = require(1012);
    closure_7 = require(907);
    closure_8 = require(905);
    closure_9 = require(895);
  }
}
