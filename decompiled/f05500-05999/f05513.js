function SceneView(arg0) {
  let component;
  let jsxResult;
  let navigation;
  let route;
  let routeState;
  let screen;
  ({ screen, route } = arg0);
  closure_129_0 = route;
  ({ navigation, routeState } = arg0);
  closure_129_1 = routeState;
  closure_129_2 = arg0.clearOptions;
  closure_129_3 = undefined;
  closure_129_4 = undefined;
  const emitRemovalEvent = arg0.emitRemovalEvent;
  const obj = { key: route.key, options: arg0.options };
  const addOptionsGetter = closure_1_10.useOptionsGetters(obj).addOptionsGetter;
  closure_129_3 = addOptionsGetter;
  const obj2 = closure_1_3();
  const effect = obj2.useEffect(() => { /* body not rendered: F8907 */ }, []);
  const useResult = closure_1_3().use(closure_1_7.NavigationFocusedRouteStateContext);
  closure_129_4 = useResult;
  let useResult1 = closure_1_3().use(closure_1_6.IsPreloadedContext);
  const tmp2 = closure_1_7;
  const tmp4 = closure_1_6;
  if (!useResult1) {
    useResult1 = route.isPreloaded === true;
  }
  const items = [, , , , ];
  items[0] = useResult;
  ({ key: arr[1], name: arr[2], params: arr[3], path: arr[4] } = route);
  const obj3 = closure_1_3();
  const memo = obj3.useMemo(function() { /* body not rendered: F8908 */ }, items);
  const items1 = [, ];
  items1[0] = routeState;
  items1[1] = addOptionsGetter;
  const obj4 = closure_1_3();
  const memo1 = obj4.useMemo(() => { /* body not rendered: F8909 */ }, items1);
  if (screen.getComponent) {
    component = screen.getComponent();
  } else {
    component = screen.component;
  }
  const obj1 = { value: useResult1, children: null };
  const jsx = closure_1_2().jsx;
  const IsPreloadedContext = tmp4.IsPreloadedContext;
  const obj13 = { routeKey: route.key, emitRemovalEvent, children: null };
  const jsx2 = closure_1_2().jsx;
  const PreventRemovalProvider = closure_1_4.PreventRemovalProvider;
  const obj14 = { value: memo1, children: null };
  const jsx3 = closure_1_2().jsx;
  const Provider = closure_1_8.NavigationStateContext.Provider;
  const obj15 = { value: memo, children: null };
  const jsx4 = closure_1_2().jsx;
  const Provider2 = tmp2.NavigationFocusedRouteStateContext.Provider;
  const jsx5 = closure_1_2().jsx;
  const EnsureSingleNavigator = closure_1_5.EnsureSingleNavigator;
  const obj16 = { name: screen.name, render: null, navigation: null, route: null, children: null };
  let children = component;
  const jsx6 = closure_1_2().jsx;
  const StaticContainer = closure_1_9.StaticContainer;
  if (!component) {
    children = screen.children;
  }
  obj16.render = children;
  obj16.navigation = navigation;
  obj16.route = route;
  if (component < undefined) {
    const obj17 = { navigation: null, route: null };
    obj17.navigation = navigation;
    obj17.route = route;
    jsxResult = closure_1_2().jsx(component, obj17);
  } else {
    jsxResult = null;
    if (screen.children < undefined) {
      const obj18 = { navigation: null, route: null };
      obj18.navigation = navigation;
      obj18.route = route;
      jsxResult = screen.children(obj18);
    }
  }
  obj16.children = jsxResult;
  const obj19 = { children: jsx6(StaticContainer, obj16) };
  obj15.children = jsx5(EnsureSingleNavigator, obj19);
  obj14.children = jsx4(Provider2, obj15);
  obj13.children = jsx3(Provider, obj14);
  obj1.children = jsx2(PreventRemovalProvider, obj13);
  return jsx(IsPreloadedContext, obj1);
}
