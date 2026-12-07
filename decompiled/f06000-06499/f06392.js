function BottomTabNavigatorContent(arg0) {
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
  const nonStackAnchorWarning = closure_1_4.useNonStackAnchorWarning(backBehavior);
  const reconcileTabHistory = closure_1_6.useReconcileTabHistory();
  const obj = { routes: state.routes, routeNames, focusedRouteKey: null, descriptors: null };
  let key;
  const useVisibleTabsWithRedirect = closure_1_7.useVisibleTabsWithRedirect;
  if (state.routes[state.index] != null) {
    key = tmp5.key;
  }
  obj.focusedRouteKey = key;
  obj.descriptors = descriptors;
  const visibleTabsWithRedirect = useVisibleTabsWithRedirect(obj);
  ({ visibleRoutes, focusedIndex, focusedFallbackRoute } = visibleTabsWithRedirect);
  const preloadPlaceholderRoutes = closure_1_5.usePreloadPlaceholderRoutes({ routes: visibleRoutes, descriptors, preload, lazyByDefault: true });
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
        function navigateToTab() { /* body not rendered: F9350 */ }
        const obj1 = {};
        const jsx = closure_1_2().jsx;
        const BottomTabView = closure_1_8.BottomTabView;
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
}
