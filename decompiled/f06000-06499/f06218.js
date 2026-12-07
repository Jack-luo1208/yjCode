function getQualifiedRouteComponent(arg0) {
  let SuspenseFallback;
  let unstable_settings;
  closure_0 = arg0;
  const obj = closure_27;
  if (closure_27.has(arg0)) {
    return obj.get(arg0);
  } else {
    let obj6;
    const route = arg0.loadRoute();
    closure_129_1 = undefined;
    closure_129_2 = undefined;
    closure_129_0 = arg0;
    const ErrorBoundary = route.ErrorBoundary;
    closure_129_1 = ErrorBoundary;
    ({ SuspenseFallback, unstable_settings } = route);
    const obj1 = {};
    const arraySpreadResult = HermesBuiltin.arraySpread(obj1, route, Object.assign({ ErrorBoundary: 0, SuspenseFallback: 0, unstable_settings: 0 }));
    closure_129_2 = arraySpreadResult;
    closure_129_3 = undefined;
    let screenErrorBoundary;
    if (unstable_settings != null) {
      screenErrorBoundary = unstable_settings.screenErrorBoundary;
    }
    closure_129_3 = screenErrorBoundary;
    if (ErrorBoundary) {
      const obj5 = { default: null, SuspenseFallback: null };
      const _default2 = closure_3().default;
      obj5.default = _default2.forwardRef(() => { /* body not rendered: F9258 */ });
      obj5.SuspenseFallback = SuspenseFallback;
      obj6 = obj5;
    } else {
      obj6 = { default: null, SuspenseFallback: null };
      obj6.default = arraySpreadResult.default;
      obj6.SuspenseFallback = SuspenseFallback;
    }
    closure_1 = obj6.default;
    let SuspenseFallback1;
    if (arg0.type >= "layout") {
      SuspenseFallback1 = obj6.SuspenseFallback;
    }
    class BaseRoute {
      constructor(arg0) {
        route = arg0.route;
        closure_0 = route;
        navigation = arg0.navigation;
        closure_1 = navigation;
        arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ route: 0, navigation: 0 }));
        closure_2 = undefined;
        closure_3 = undefined;
        closure_4 = undefined;
        currentRouteInfo = closure_1_6.useCurrentRouteInfo();
        closure_2 = currentRouteInfo;
        tmp4 = closure_1_4;
        useResult = closure_1_3().use(closure_1_4.SuspenseFallbackContext);
        useResult1 = closure_1_3().use(closure_1_4.ScreenErrorBoundaryContext);
        tmp7 = closure_0;
        guardRedirect = closure_1_7.useGuardRedirect(closure_0.route);
        tmp9 = guardRedirect !== undefined;
        closure_3 = tmp9;
        tmp10 = closure_0.type === "route";
        closure_4 = tmp10;
        items = [, , ];
        items[0] = tmp9;
        items[1] = tmp10;
        items[2] = currentRouteInfo;
        memo = closure_1_3().useMemo(() => { /* body not rendered: F10750 */ }, items);
        tmp12 = closure_2;
        SuspenseFallback = closure_2;
        if (closure_2 > null) {
          SuspenseFallback = useResult;
        }
        if (SuspenseFallback > null) {
          tmp13 = closure_1_23;
          SuspenseFallback = closure_1_23.SuspenseFallback;
        }
        tmp14 = useResult;
        if (tmp7.type >= "layout") {
          if (tmp12 > null) {
            tmp12 = useResult;
          }
          tmp14 = tmp12;
        }
        items1 = [];
        items1[0] = navigation;
        effect = closure_1_3().useEffect(() => { /* body not rendered: F10751 */ }, items1);
        key = undefined;
        if (route != null) {
          key = route.key;
        }
        tmp17 = !key;
        jsx = closure_1_2().jsx;
        if (tmp9) {
          obj1 = { node: null, params: null, children: null };
          obj1.node = tmp7;
          params = undefined;
          Route2 = tmp4.Route;
          if (route != null) {
            params = route.params;
          }
          obj1.params = params;
          if (guardRedirect <= null) {
            tmp51 = closure_1_2;
            tmp52 = closure_1_8;
            obj15 = { href: null };
            obj15.href = guardRedirect;
            jsxResult = closure_1_2().jsx(closure_1_8.Redirect, obj15);
          } else {
            tmp48 = closure_1_2;
            tmp49 = closure_1_29;
            jsxResult = closure_1_2().jsx(closure_1_29, {});
          }
          obj1.children = jsxResult;
          return jsx(Route2, obj1);
        } else {
          tmp18 = closure_3;
          obj = {};
          tmp19 = obj;
          tmp20 = arraySpreadResult;
          arraySpreadResult1 = HermesBuiltin.arraySpread(obj, arraySpreadResult);
          obj.segment = tmp7.route;
          jsxResult1 = jsx(closure_3, obj);
          jsxResult2 = jsxResult1;
          if (useResult1) {
            jsxResult2 = jsxResult1;
            if (tmp10) {
              tmp24 = closure_1_2;
              tmp25 = closure_1_24;
              obj16 = { catch: null, children: null };
              obj16.catch = useResult1;
              obj16.children = jsxResult1;
              jsxResult2 = closure_1_2().jsx(closure_1_24.Try, obj16);
            }
          }
          tmp26 = closure_1_2;
          obj17 = { node: null, params: null, children: null };
          obj17.node = tmp7;
          params1 = undefined;
          jsx2 = closure_1_2().jsx;
          Route = tmp4.Route;
          if (route != null) {
            params1 = route.params;
          }
          obj17.params = params1;
          tmp28 = closure_1_2;
          obj18 = { value: null, children: null };
          obj18.value = tmp14;
          jsxResult3 = memo;
          jsxs = closure_1_2().jsxs;
          SuspenseFallbackContext = tmp4.SuspenseFallbackContext;
          if (memo) {
            tmp30 = closure_1_2;
            tmp31 = closure_1_11;
            obj19 = { path: null };
            obj19.path = memo;
            jsxResult3 = closure_1_2().jsx(closure_1_11.LoaderRouteLifecycle, obj19);
          }
          items2 = [, , ];
          items2[0] = jsxResult3;
          tmp32 = closure_1_15;
          jsxResult4 = closure_1_15.isEnabled() && tmp10 && !tmp17;
          if (jsxResult4) {
            tmp34 = closure_1_2;
            tmp35 = closure_1_30;
            obj20 = { navigation: null, screenId: null };
            obj20.navigation = navigation;
            obj20.screenId = route.key;
            jsxResult4 = closure_1_2().jsx(closure_1_30, obj20);
          }
          items2[1] = jsxResult4;
          tmp36 = closure_1_2;
          tmp37 = closure_1_10;
          obj21 = { route: null, children: null };
          obj21.route = route;
          tmp38 = closure_1_2;
          jsxs2 = closure_1_2().jsxs;
          ZoomTransitionTargetContextProvider = closure_1_10.ZoomTransitionTargetContextProvider;
          tmp39 = closure_1_9;
          obj22 = { route: null };
          obj22.route = route;
          items3 = [, ];
          items3[0] = closure_1_2().jsx(closure_1_9.ZoomTransitionEnabler, obj22);
          tmp40 = closure_1_2;
          tmp41 = closure_1_3;
          jsx3 = closure_1_2().jsx;
          combined = undefined;
          Suspense = closure_1_3().default.Suspense;
          if (route) {
            tmp43 = globalThis;
            _HermesInternal = HermesInternal;
            str = ")";
            str2 = "Route(";
            combined = "Route(" + route.name + ")";
          }
          obj23 = { name: null, fallback: null, children: null };
          obj23.name = combined;
          tmp44 = closure_1_2;
          route1 = { route: null, params: null };
          route1.route = tmp7.contextKey;
          params2 = undefined;
          jsx4 = closure_1_2().jsx;
          if (route != null) {
            params2 = route.params;
          }
          if (params2 > null) {
            params2 = {};
          }
          route1.params = params2;
          obj23.fallback = jsx4(SuspenseFallback, route1);
          tmp45 = closure_1_2;
          tmp46 = closure_1_22;
          element = { type: null, children: null };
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
    }
    closure_2 = SuspenseFallback1;
    closure_3 = function WrappedScreenComponent() { /* body not rendered: F9260 */ };
    const result = obj.set(arg0, BaseRoute);
    return BaseRoute;
  }
}
