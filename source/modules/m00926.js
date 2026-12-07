module.exports = function f928(global, require, importDefault, importAll, module, exports, dependencyMap) {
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
  closure_3 = function _standardnavigation() {

  const tmp = closure_0(closure_1[1]);
  closure_129_0 = tmp;
  closure_3 = function _standardnavigation() {

  return closure_0;

};
  return tmp;

};
  const obj = { enumerable: true, get() {

  return closure_9;

} };
  Object.defineProperty(exports, "createStandardBottomTabNavigator", obj);
  closure_4 = require(927);
  closure_5 = require(928);
  closure_6 = require(929);
  closure_7 = require(931);
  closure_8 = require(921);
  closure_9 = closure_3().createStandardNavigator(function BottomTabNavigatorContent() {
  var arg0;

  let backBehavior;
  let descriptors;
  let emitter;
  let focusedFallbackRoute;
  let focusedIndex;
  let isPreloaded;
  let isRemovalPrevented;
  let popNestedStackToTop;
  let preload;
  let routeNames;
  let visibleRoutes;
  const state = arg0.state;
  closure_129_0 = state;
  ({ descriptors, actions: closure_129_1, isPreloaded, isRemovalPrevented } = arg0);
  ({ emitter, routeNames, popNestedStackToTop, preload, backBehavior } = arg0);
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ state: 0, descriptors: 0, actions: 0, emitter: 0, isPreloaded: 0, isRemovalPrevented: 0, routeNames: 0, popNestedStackToTop: 0, preload: 0, backBehavior: 0 }));
  const nonStackAnchorWarning = closure_4.useNonStackAnchorWarning(backBehavior);
  const reconcileTabHistory = closure_6.useReconcileTabHistory();
  const obj = { routes: state.routes, routeNames, focusedRouteKey: null, descriptors: null };
  let key;
  const useVisibleTabsWithRedirect = closure_7.useVisibleTabsWithRedirect;
  if (state.routes[state.index] != null) {
    key = tmp5.key;
  }
  obj.focusedRouteKey = key;
  obj.descriptors = descriptors;
  const visibleTabsWithRedirect = useVisibleTabsWithRedirect(obj);
  ({ visibleRoutes, focusedIndex, focusedFallbackRoute } = visibleTabsWithRedirect);
  const preloadPlaceholderRoutes = closure_5.usePreloadPlaceholderRoutes({ routes: visibleRoutes, descriptors, preload, lazyByDefault: true });
  if (focusedFallbackRoute) {
    let renderResult;
    if (descriptors[focusedFallbackRoute.key] != null) {
      renderResult = obj4.render();
    }
    if (renderResult > null) {
      renderResult = null;
    }
    return renderResult;
  } else {
    if (visibleRoutes.length < 0) {
      if (focusedIndex >= 0) {
        function navigateToTab() {
  var arg0;

  closure_129_0 = arg0;
  const routes = closure_0.routes;
  const found = routes.find(() => {
  var arg0;

  return arg0.key === closure_0;

});
  if (found) {
    closure_1.navigate(found.name, found.params);
  }

}
        const obj1 = {};
        const jsx = closure_2().jsx;
        const BottomTabView = closure_8.BottomTabView;
        HermesBuiltin.arraySpread(obj1, arraySpreadResult);
        const obj5 = {};
        HermesBuiltin.arraySpread(obj5, state);
        obj5.routes = visibleRoutes;
        obj5.index = focusedIndex;
        obj1.state = obj5;
        obj1.descriptors = descriptors;
        obj1.emitter = emitter;
        obj1.navigateToTab = navigateToTab;
        obj1.popNestedStackToTop = popNestedStackToTop;
        return jsx(BottomTabView, obj1);
      }
    }
    return null;
  }

});
}
