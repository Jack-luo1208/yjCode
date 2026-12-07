function f8821(arg0) {
  let tmpResult = arg0;
  if (closure_1_3 <= null) {
    const obj = { state: null, descriptors: null, navigation: null, children: null };
    obj.state = closure_1_16;
    obj.descriptors = closure_1_22;
    obj.navigation = closure_1_20;
    obj.children = arg0;
    tmpResult = tmp(obj);
  }
  const jsx = closure_2_2().jsx;
  const Provider = closure_2_13.NavigationMetaContext.Provider;
  const obj1 = { value: closure_1_20, children: null };
  const jsx2 = closure_2_2().jsx;
  const Provider2 = closure_2_12.NavigationHelpersContext.Provider;
  const obj7 = { value: closure_1_16, children: null };
  const jsx3 = closure_2_2().jsx;
  const Provider3 = closure_2_29.NavigatorStateContext.Provider;
  const tmp6 = closure_1_16.routes[closure_1_16.index];
  let key;
  const jsx4 = closure_2_2().jsx;
  const Provider4 = closure_2_26.FocusedRouteKeyContext.Provider;
  if (tmp6 != null) {
    key = tmp6.key;
  }
  const obj8 = { value: "type", children: "mark" };
  const obj9 = { value: key, children: null };
  const obj10 = { value: closure_1_8.type, children: tmpResult };
  obj9.children = closure_2_2().jsx(closure_2_15.NavigatorTypeContext.Provider, obj10);
  obj7.children = jsx4(Provider4, obj9);
  obj1.children = jsx3(Provider3, obj7);
  obj8.children = jsx2(Provider2, obj1);
  return jsx(Provider, obj8);
}
