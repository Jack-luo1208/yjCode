function BaseRoute(arg0) {
  const route = arg0.route;
  closure_0 = route;
  const navigation = arg0.navigation;
  closure_1 = navigation;
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ route: 0, navigation: 0 }));
  closure_2 = undefined;
  closure_3 = undefined;
  closure_4 = undefined;
  const currentRouteInfo = closure_1_6.useCurrentRouteInfo();
  closure_2 = currentRouteInfo;
  const tmp4 = closure_1_4;
  const useResult = closure_1_3().use(closure_1_4.SuspenseFallbackContext);
  const useResult1 = closure_1_3().use(closure_1_4.ScreenErrorBoundaryContext);
  const tmp7 = closure_0;
  const guardRedirect = closure_1_7.useGuardRedirect(closure_0.route);
  closure_3 = guardRedirect !== undefined;
  const tmp10 = closure_0.type === "route";
  closure_4 = tmp10;
  const items = [, , ];
  items[0] = guardRedirect !== undefined;
  items[1] = tmp10;
  items[2] = currentRouteInfo;
  const memo = closure_1_3().useMemo(() => { /* body not rendered: F10750 */ }, items);
  let tmp12 = closure_2;
  let SuspenseFallback = closure_2;
  if (closure_2 > null) {
    SuspenseFallback = useResult;
  }
  if (SuspenseFallback > null) {
    SuspenseFallback = closure_1_23.SuspenseFallback;
  }
  let tmp14 = useResult;
  if (tmp7.type >= "layout") {
    if (tmp12 > null) {
      tmp12 = useResult;
    }
    tmp14 = tmp12;
  }
  const items1 = [];
  items1[0] = navigation;
  const effect = closure_1_3().useEffect(() => { /* body not rendered: F10751 */ }, items1);
  let key;
  if (route != null) {
    key = route.key;
  }
  const tmp17 = !key;
  const jsx = closure_1_2().jsx;
  if (guardRedirect !== undefined) {
    let jsxResult;
    const obj1 = { node: null, params: null, children: null };
    obj1.node = tmp7;
    let params;
    const Route2 = tmp4.Route;
    if (route != null) {
      params = route.params;
    }
    obj1.params = params;
    if (guardRedirect <= null) {
      const obj15 = { href: null };
      obj15.href = guardRedirect;
      jsxResult = closure_1_2().jsx(closure_1_8.Redirect, obj15);
    } else {
      jsxResult = closure_1_2().jsx(closure_1_29, {});
    }
    obj1.children = jsxResult;
    return jsx(Route2, obj1);
  } else {
    const obj = {};
    HermesBuiltin.arraySpread(obj, arraySpreadResult);
    obj.segment = tmp7.route;
    const jsxResult1 = jsx(closure_3, obj);
    let jsxResult2 = jsxResult1;
    if (useResult1) {
      jsxResult2 = jsxResult1;
      if (tmp10) {
        const obj16 = { catch: null, children: null };
        obj16.catch = useResult1;
        obj16.children = jsxResult1;
        jsxResult2 = closure_1_2().jsx(closure_1_24.Try, obj16);
      }
    }
    const obj17 = { node: null, params: null, children: null };
    obj17.node = tmp7;
    let params1;
    const jsx2 = closure_1_2().jsx;
    const Route = tmp4.Route;
    if (route != null) {
      params1 = route.params;
    }
    obj17.params = params1;
    const obj18 = { value: null, children: null };
    obj18.value = tmp14;
    let jsxResult3 = memo;
    const jsxs = closure_1_2().jsxs;
    const SuspenseFallbackContext = tmp4.SuspenseFallbackContext;
    if (memo) {
      const obj19 = { path: null };
      obj19.path = memo;
      jsxResult3 = closure_1_2().jsx(closure_1_11.LoaderRouteLifecycle, obj19);
    }
    const items2 = [, , ];
    items2[0] = jsxResult3;
    let jsxResult4 = closure_1_15.isEnabled() && tmp10 && !tmp17;
    if (jsxResult4) {
      const obj20 = { navigation: null, screenId: null };
      obj20.navigation = navigation;
      obj20.screenId = route.key;
      jsxResult4 = closure_1_2().jsx(closure_1_30, obj20);
    }
    items2[1] = jsxResult4;
    const obj21 = { route: null, children: null };
    obj21.route = route;
    const jsxs2 = closure_1_2().jsxs;
    const ZoomTransitionTargetContextProvider = closure_1_10.ZoomTransitionTargetContextProvider;
    const obj22 = { route: null };
    obj22.route = route;
    const items3 = [, ];
    items3[0] = closure_1_2().jsx(closure_1_9.ZoomTransitionEnabler, obj22);
    const jsx3 = closure_1_2().jsx;
    let combined;
    const Suspense = closure_1_3().default.Suspense;
    if (route) {
      const _HermesInternal = HermesInternal;
      combined = "Route(" + route.name + ")";
    }
    const obj23 = { name: null, fallback: null, children: null };
    obj23.name = combined;
    const route1 = { route: null, params: null };
    route1.route = tmp7.contextKey;
    let params2;
    const jsx4 = closure_1_2().jsx;
    if (route != null) {
      params2 = route.params;
    }
    if (params2 > null) {
      params2 = {};
    }
    route1.params = params2;
    obj23.fallback = jsx4(SuspenseFallback, route1);
    const element = { type: null, children: null };
    element.type = tmp7.type;
    element.children = jsxResult2;
    obj23.children = closure_1_2().jsx(closure_1_22.RouteActivity, element);
    items3[1] = jsx3(Suspense, obj23);
    obj21.children = items3;
    items2[2] = jsxs2(ZoomTransitionTargetContextProvider, obj21);
    obj18.children = items2;
    obj17.children = jsxs(SuspenseFallbackContext, obj18);
    return jsx2(Route, obj17);
  }
}
