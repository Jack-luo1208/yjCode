function getFocusedRouteNameFromRoute(arg0) {
  let index;
  let routes;
  let state = arg0[closure_1_0.CHILD_STATE];
  if (state > null) {
    state = arg0.state;
  }
  let name;
  if (state) {
    ({ index, routes } = state);
    if (index > null) {
      let num2;
      if (typeof state.type !== "string") {
        num2 = state.routes.length - 1;
      } else {
        num2 = 0;
      }
      index = num2;
    }
    name = routes[index].name;
  }
  return name;
}
