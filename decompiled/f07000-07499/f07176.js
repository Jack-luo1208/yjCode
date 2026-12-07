function ExperimentalStackView(arg0) {
  let isPreloaded;
  let state;
  ({ state, emit: closure_0, pop: closure_1, descriptors: closure_2, isPreloaded } = arg0);
  closure_3 = isPreloaded;
  closure_4 = arg0.isRemovalPrevented;
  closure_5 = undefined;
  closure_5 = closure_6.useDismissedRouteError(state, isPreloaded).setNextDismissedKey;
  const jsx = closure_2().jsx;
  const obj = { style: closure_11.container, children: null };
  const View = closure_4().View;
  const obj1 = { children: null };
  const routes = state.routes;
  const jsx2 = closure_2().jsx;
  const Host = closure_5.StackV5.Host;
  obj1.children = routes.map(() => { /* body not rendered: F9781 */ });
  obj.children = jsx2(Host, obj1);
  return jsx(View, obj);
}
