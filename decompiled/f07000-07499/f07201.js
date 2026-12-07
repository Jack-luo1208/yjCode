function StackScreen(arg0) {
  let activityMode;
  let children;
  let onDidAppear;
  let onDidDisappear;
  let onNativeDismissPrevented;
  let onWillAppear;
  let onWillDisappear;
  let preventNativeDismiss;
  const screenKey = arg0.screenKey;
  closure_129_0 = screenKey;
  const onDismiss = arg0.onDismiss;
  closure_129_1 = onDismiss;
  const onNativeDismiss = arg0.onNativeDismiss;
  closure_129_2 = onNativeDismiss;
  const items = [, , ];
  const _default = closure_1_0.default;
  items[0] = onDismiss;
  items[1] = onNativeDismiss;
  items[2] = screenKey;
  ({ children, activityMode, onWillAppear, onWillDisappear, onDidAppear, onDidDisappear, onNativeDismissPrevented, preventNativeDismiss } = arg0);
  const items1 = [];
  const _default2 = closure_1_0.default;
  items1[0] = screenKey;
  const callback = _default.useCallback(() => { /* body not rendered: F9792 */ }, items);
  const obj = { ref: closure_1_3.useRenderDebugInfo(_default2.useMemo(function() { /* body not rendered: F9793 */ }, items1)), style: closure_1_1.StyleSheet.absoluteFill, activityMode, screenKey, onWillAppear, onDidAppear, onWillDisappear, onDidDisappear, onDismiss: callback, onNativeDismissPrevented, preventNativeDismiss, children };
  return closure_1_4.jsx(closure_1_2.default, obj);
}
