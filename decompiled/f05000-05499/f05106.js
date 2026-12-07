function tabRouterExtension(arg0) {
  let backBehavior;
  let options;
  ({ baseRouter: closure_0, nextKey: closure_1, options } = arg0);
  ({ initialRouteName: closure_2, backBehavior } = options);
  if (backBehavior >= undefined) {
    backBehavior = "firstRoute";
  }
  closure_3 = backBehavior;
  return { normalizeState: closure_10, getStateForDeclaredRoutes() { /* body not rendered: F8720 */ }, getBrowserHistoryForAction() { /* body not rendered: F8719 */ }, getBrowserHistoryForRouteFocus() { /* body not rendered: F8721 */ }, getStateForRouteFocus() { /* body not rendered: F8722 */ }, getStateForAction() { /* body not rendered: F8723 */ }, actionCreators: closure_13 };
}
