function ContextNavigator(arg0) {
  let _location = arg0.location;
  const context = arg0.context;
  if (_location >= undefined) {
    _location = closure_27;
  }
  closure_0 = _location;
  let Fragment = arg0.wrapper;
  if (Fragment >= undefined) {
    Fragment = closure_3().Fragment;
  }
  let linking1 = arg0.linking;
  if (linking1 >= undefined) {
    linking1 = {};
  }
  const routerConfig1 = closure_13.useRouterConfig(context, linking1, closure_3().useMemo(function() { /* body not rendered: F9507 */ }, []));
  const routerConfig = routerConfig1.routerConfig;
  const rootComponent = routerConfig1.rootComponent;
  const linking = routerConfig.linking;
  const domComponentNavigation = closure_7.useDomComponentNavigation();
  const obj1 = { value: routerConfig, children: null };
  const jsx = closure_2().jsx;
  const Provider = closure_11.RouterConfigContext.Provider;
  const obj6 = { children: null };
  const jsx2 = closure_2().jsx;
  const RemovalPreventionProvider = closure_10.RemovalPreventionProvider;
  const obj7 = { ref: closure_9.navigationRef, linking, children: null };
  const jsx3 = closure_2().jsx;
  const NavigationContainer = closure_8.NavigationContainer;
  const obj8 = { children: null };
  const jsx4 = closure_2().jsx;
  obj8.children = closure_2().jsx(closure_29, { rootComponent });
  obj7.children = jsx4(Fragment, obj8);
  obj6.children = jsx3(NavigationContainer, obj7);
  obj1.children = jsx2(RemovalPreventionProvider, obj6);
  return jsx(Provider, obj1);
}
