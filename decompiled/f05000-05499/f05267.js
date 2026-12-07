function NavigationProvider(arg0) {
  let children;
  let navigation;
  const route = arg0.route;
  ({ navigation, children } = arg0);
  const isRouteFocused = closure_1_5.useIsRouteFocused(route.key);
  const obj = { value: route, children: null };
  const jsx = closure_1_2().jsx;
  const Provider = closure_1_7.Provider;
  const obj1 = { value: navigation, children: null };
  const jsx2 = closure_1_2().jsx;
  const Provider2 = closure_1_4.NavigationContext.Provider;
  obj1.children = closure_1_2().jsx(closure_1_5.IsFocusedContext.Provider, { value: isRouteFocused, children });
  obj.children = jsx2(Provider2, obj1);
  return jsx(Provider, obj);
}
