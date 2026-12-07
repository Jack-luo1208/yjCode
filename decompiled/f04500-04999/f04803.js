function Navigator(arg0) {
  let activityEnabled;
  let children;
  let guardedRedirects;
  let router;
  let routerOptions;
  let screenOptions;
  let screens;
  let unstable_screenErrorBoundary;
  let num = arg0.activityDefaultThreshold;
  ({ screenOptions, children, activityEnabled } = arg0);
  if (num >= undefined) {
    num = 2;
  }
  ({ router, routerOptions, unstable_screenErrorBoundary } = arg0);
  const contextKey = closure_1_4.useContextKey();
  const routeNode = closure_1_4.useRouteNode();
  const filterScreenChildren = closure_1_7.useFilterScreenChildren(children, { isCustomNavigator: true, contextKey });
  ({ screens, guardedRedirects } = filterScreenChildren);
  const children2 = filterScreenChildren.children;
  const useSortedScreens = closure_1_10.useSortedScreens;
  const tmp2 = closure_1_4;
  if (screens > null) {
    screens = [];
  }
  const sortedScreens = useSortedScreens(screens, guardedRedirects);
  if (!router) {
    router = closure_1_6.StackRouter;
  }
  const obj = {};
  const useNavigationBuilder = closure_1_8.useNavigationBuilder;
  HermesBuiltin.arraySpread(obj, routerOptions);
  obj.id = contextKey;
  let tmp8 = sortedScreens;
  if (!tmp8) {
    const items = [];
    items[0] = closure_1_2().jsx(closure_1_11.Screen, {}, "default");
    tmp8 = items;
  }
  obj.children = tmp8;
  obj.activityEnabled = activityEnabled;
  obj.screenOptions = screenOptions;
  obj.initialRouteName = closure_1_9.getValidInitialRouteName(routeNode);
  const navigationBuilder = useNavigationBuilder(router, obj, { activityDefaultThreshold: num });
  if (sortedScreens.length) {
    const obj1 = { node: null, guardedRedirects: null, children: null };
    obj1.node = routeNode;
    obj1.guardedRedirects = guardedRedirects;
    obj1.children = children2;
    const jsxResult = closure_1_2().jsx(closure_1_5.GuardContextProvider, obj1);
    const obj6 = { value: null, children: null };
    const obj7 = {};
    const jsx = closure_1_2().jsx;
    const Provider = closure_1_13.Provider;
    HermesBuiltin.arraySpread(obj7, navigationBuilder);
    obj7.contextKey = contextKey;
    obj7.router = router;
    obj6.value = obj7;
    let jsxResult1 = jsxResult;
    if (unstable_screenErrorBoundary) {
      const obj8 = { value: null, children: null };
      obj8.value = unstable_screenErrorBoundary;
      obj8.children = jsxResult;
      jsxResult1 = closure_1_2().jsx(tmp2.ScreenErrorBoundaryContext, obj8);
    }
    obj6.children = jsxResult1;
    return jsx(Provider, obj6);
  } else {
    const _console = console;
    const _HermesInternal = HermesInternal;
    console.warn("Navigator at \"" + contextKey + "\" has no children.");
    return null;
  }
}
