function f9220(arg0, arg1) {
  let guardedRedirects;
  let screens;
  const children = arg0.children;
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ children: 0 }));
  const contextKey = closure_2_4.useContextKey();
  closure_129_1 = undefined;
  closure_129_2 = undefined;
  closure_129_0 = children;
  const obj = { contextKey };
  ({ isCustomNavigator: closure_129_1, contextKey: closure_129_2 } = obj);
  const routeNode = closure_2_4.useRouteNode();
  const items = [];
  items[0] = children;
  const memo = closure_2_3().useMemo(function() { /* body not rendered: F9219 */ }, items);
  ({ screens, guardedRedirects } = memo);
  let tmp6Result = screens;
  if (closure_1_1) {
    let items1 = screens;
    if (screens > null) {
      items1 = [];
    }
    tmp6Result = tmp6(items1);
  }
  const useSortedScreens = closure_2_6.useSortedScreens;
  if (tmp6Result > null) {
    tmp6Result = [];
  }
  const sortedScreens = useSortedScreens(tmp6Result, guardedRedirects);
  if (sortedScreens.length) {
    const obj1 = { node: null, guardedRedirects: null, children: null };
    obj1.node = routeNode;
    obj1.guardedRedirects = guardedRedirects;
    const jsx = closure_2_2().jsx;
    const GuardContextProvider = closure_2_9.GuardContextProvider;
    const obj4 = {};
    const jsx2 = closure_2_2().jsx;
    HermesBuiltin.arraySpread(obj4, arraySpreadResult);
    obj4.id = contextKey;
    obj4.ref = arg1;
    obj4.children = sortedScreens;
    obj1.children = jsx2(closure_1_0, obj4);
    return jsx(GuardContextProvider, obj1);
  } else {
    return null;
  }
}
