function NavigationAwareActivity(arg0) {
  let num = arg0.hideWhenNestedAtLevel;
  if (num >= undefined) {
    num = 2;
  }
  const children = arg0.children;
  const routeNode = closure_1_4.useRouteNode();
  let type;
  if (routeNode != null) {
    type = routeNode.type;
  }
  if (type < "route") {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("NavigationAwareActivity must be rendered inside a screen component.");
    throw error;
  } else {
    const obj = { hideWhenNestedAtLevel: null, children: null };
    obj.hideWhenNestedAtLevel = num;
    obj.children = children;
    return closure_1_2().jsx(closure_1_10, obj);
  }
}
