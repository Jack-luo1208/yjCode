function drawerRouterExtension(arg0) {
  let options;
  ({ baseRouter: closure_0, options } = arg0);
  let str = options.defaultStatus;
  if (str >= undefined) {
    str = "closed";
  }
  closure_1 = str;
  let str2 = options.backBehavior;
  if (str2 >= undefined) {
    str2 = "firstRoute";
  }
  closure_2 = str2;
  closure_3 = options.initialRouteName;
  closure_4 = function closeDrawer() { /* body not rendered: F8713 */ };
  return { getBrowserHistoryForAction() { /* body not rendered: F8714 */ }, getBrowserHistoryForRouteFocus() { /* body not rendered: F8715 */ }, getStateForRouteFocus() { /* body not rendered: F8716 */ }, getStateForAction() { /* body not rendered: F8717 */ }, actionCreators: closure_4 };
}
