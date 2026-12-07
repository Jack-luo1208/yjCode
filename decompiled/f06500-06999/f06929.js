function PreviewForRootHrefState(arg0) {
  let href;
  let hrefState;
  let params;
  let routeNode;
  ({ hrefState, href } = arg0);
  closure_129_0 = href;
  closure_129_1 = undefined;
  closure_129_2 = undefined;
  const rootRouteNode = arg0.rootRouteNode;
  let num;
  const navigation = closure_1_14.useNavigation();
  if (hrefState != null) {
    num = hrefState.index;
  }
  if (num > null) {
    num = 0;
  }
  let tmp2;
  if (hrefState != null) {
    tmp2 = hrefState.routes[num];
  }
  if (tmp2) {
    if (hrefState.routes[num].name < closure_1_5.INTERNAL_SLOT_NAME) {
      const rootStackRouteNames = closure_1_9.getRootStackRouteNames();
      const _HermesInternal = HermesInternal;
      const _console = console;
      console.warn("Expo Router Error: Expected navigation state to begin with one of [" + rootStackRouteNames.join(", ") + "] routes");
    }
  }
  let state;
  if (hrefState != null) {
    if (hrefState.routes[num] != null) {
      state = tmp8.state;
    }
  }
  const result = closure_1_13.findRouteNodeAndParamsForState(rootRouteNode, state);
  ({ routeNode, params } = result);
  closure_129_1 = params;
  let pathFromState;
  if (state) {
    pathFromState = closure_1_17.getPathFromState(state);
  }
  closure_129_2 = pathFromState;
  const items = [, ];
  items[0] = params;
  items[1] = href;
  if (routeNode) {
    const qualifiedRouteComponent = closure_1_15.getQualifiedRouteComponent(routeNode);
    const obj1 = { value: null, children: null };
    obj1.value = tmp12;
    const jsx = closure_1_2().jsx;
    const PreviewRouteContext = closure_1_18.PreviewRouteContext;
    const obj7 = { value: null, children: null };
    const obj8 = { set: null, unset: null };
    obj8.set = function set() { /* body not rendered: F9640 */ };
    obj8.unset = function unset() { /* body not rendered: F9641 */ };
    obj7.value = obj8;
    const jsx2 = closure_1_2().jsx;
    const CompositionContext = closure_1_6.CompositionContext;
    const obj9 = { value: null, children: null };
    obj9.value = closure_1_23;
    const jsx3 = closure_1_2().jsx;
    const NavigationContext = closure_1_12.NavigationContext;
    const obj10 = { navigation: null };
    obj10.navigation = navigation;
    obj9.children = closure_1_2().jsx(qualifiedRouteComponent, obj10);
    obj7.children = jsx3(NavigationContext, obj9);
    obj1.children = jsx2(CompositionContext, obj7);
    return jsx(PreviewRouteContext, obj1);
  } else {
    return null;
  }
}
