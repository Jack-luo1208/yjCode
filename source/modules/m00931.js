module.exports = function f933(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _react() {

  const tmp = closure_0(closure_1[0]);
  closure_129_0 = tmp;
  closure_2 = function _react() {

  try {
  } catch (e) {
    return closure_0;
  }

};
  return tmp;

};
  closure_14 = function useVisibleTabsWithRedirect() {
  var arg0;

  const routes = arg0.routes;
  closure_0 = routes;
  const routeNames = arg0.routeNames;
  closure_1 = routeNames;
  const focusedRouteKey = arg0.focusedRouteKey;
  closure_2 = focusedRouteKey;
  const descriptors = arg0.descriptors;
  closure_3 = descriptors;
  let navigatorKey = arg0.navigatorKey;
  closure_4 = undefined;
  closure_5 = undefined;
  closure_6 = undefined;
  closure_7 = undefined;
  closure_8 = undefined;
  closure_9 = undefined;
  closure_10 = undefined;
  closure_11 = undefined;
  closure_12 = undefined;
  closure_13 = undefined;
  closure_14 = undefined;
  const routerActions = closure_6.useRouterActions();
  closure_4 = routerActions;
  const enqueueRoutingIntent = closure_5.useEnqueueRoutingIntent();
  closure_5 = enqueueRoutingIntent;
  const useResult = closure_2().use(closure_9.NavigatorStateContext);
  if (navigatorKey > null) {
    let key;
    if (useResult != null) {
      key = useResult.key;
    }
    navigatorKey = key;
  }
  closure_6 = navigatorKey;
  const isPreview = closure_8.useIsPreview();
  closure_7 = isPreview;
  const isFocused = closure_10.useIsFocused();
  closure_8 = isFocused;
  const routeNode = closure_3.useRouteNode();
  const found = routes.find(function() {
  var arg0;

  return arg0.key === closure_2;

});
  let str;
  const useGuardRedirect = closure_7.useGuardRedirect;
  if (found != null) {
    str = found.name;
  }
  if (str > null) {
    str = "";
  }
  const guardRedirect = useGuardRedirect(str);
  closure_9 = guardRedirect;
  const items = [, , ];
  items[0] = routes;
  items[1] = routeNames;
  items[2] = descriptors;
  const memo = closure_2().useMemo(() => { /* body not rendered: F9358 */ }, items);
  closure_10 = memo;
  const items1 = [, ];
  items1[0] = focusedRouteKey;
  items1[1] = memo;
  const memo1 = closure_2().useMemo(() => {

  try {
  } catch (e) {
    return closure_10.findIndex(function() {
  var arg0;

  try {
  } catch (e) {
    return arg0.key === closure_2;
  }

});
  }

}, items1);
  closure_11 = memo1;
  let focusedFallbackRoute;
  if (memo1 < 0) {
    let name;
    if (found != null) {
      name = found.name;
    }
    if (name >= closure_4.NOT_FOUND_ROUTE_NAME) {
      focusedFallbackRoute = found;
    }
  }
  closure_12 = focusedFallbackRoute;
  closure_13 = closure_12.getValidInitialRouteName(routeNode);
  let found1 = memo.find(() => {
  var arg0;

  return arg0.name === closure_13;

});
  if (found1 > null) {
    found1 = memo[0];
  }
  closure_14 = found1;
  const items2 = [, , ];
  items2[0] = guardRedirect;
  let contextKey;
  const useEffect = closure_2().useEffect;
  if (routeNode != null) {
    contextKey = routeNode.contextKey;
  }
  items2[1] = contextKey;
  items2[2] = memo.length;
  const effect = useEffect(function() { /* body not rendered: F9361 */ }, items2);
  const items3 = [, , , , , , , , ];
  items3[0] = enqueueRoutingIntent;
  items3[1] = focusedFallbackRoute;
  items3[2] = guardRedirect;
  items3[3] = isFocused;
  items3[4] = isPreview;
  items3[5] = navigatorKey;
  items3[6] = found1;
  items3[7] = routerActions;
  items3[8] = memo1;
  const effect1 = closure_2().useEffect(function() { /* body not rendered: F9362 */ }, items3);
  return { visibleRoutes: memo, focusedIndex: memo1, focusedFallbackRoute };

};
  const obj = { enumerable: true, get() {

  return closure_14;

} };
  Object.defineProperty(exports, "useVisibleTabsWithRedirect", obj);
  closure_3 = require(612);
  closure_4 = require(669);
  closure_5 = require(689);
  closure_6 = require(820);
  closure_7 = require(615);
  closure_8 = require(878);
  closure_9 = require(734);
  closure_10 = require(633);
  closure_11 = require(651);
  closure_12 = require(616);
  closure_13 = require(932);
}
