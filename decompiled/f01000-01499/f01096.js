function f1096(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let tmp4;
  let tmp6;
  const obj = { enumerable: true, get() { /* body not rendered: F7202 */ } };
  Object.defineProperty(exports, "default", obj);
  const _module = require(dependencyMap[0]);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_0 = tmp4;
  closure_1 = require(dependencyMap[1]);
  const _module1 = require(dependencyMap[2]);
  if (!_module1) {
    const obj4 = { default: null };
    obj4.default = _module1;
    tmp6 = obj4;
  } else {
    tmp6 = _module1;
  }
  closure_2 = tmp6;
  class StackScreen {
    constructor(arg0) {
      screenKey = global.screenKey;
      closure_129_0 = screenKey;
      onDismiss = global.onDismiss;
      closure_129_1 = onDismiss;
      onNativeDismiss = global.onNativeDismiss;
      closure_129_2 = onNativeDismiss;
      _default = closure_1_0.default;
      items = [, , ];
      items[0] = onDismiss;
      items[1] = onNativeDismiss;
      items[2] = screenKey;
      ({ children, activityMode, onWillAppear, onWillDisappear, onDidAppear, onDidDisappear, onNativeDismissPrevented, preventNativeDismiss } = global);
      _default2 = closure_1_0.default;
      items1 = [];
      items1[0] = screenKey;
      callback = _default.useCallback(() => { /* body not rendered: F9792 */ }, items);
      obj = { ref: closure_1_3.useRenderDebugInfo(_default2.useMemo(function() { /* body not rendered: F9793 */ }, items1)), style: closure_1_1.StyleSheet.absoluteFill, activityMode, screenKey, onWillAppear, onDidAppear, onWillDisappear, onDidDisappear, onDismiss: callback, onNativeDismissPrevented, preventNativeDismiss, children };
      return closure_1_4.jsx(closure_1_2.default, obj);
    }
  }
  closure_3 = require(dependencyMap[3]);
  closure_4 = require(dependencyMap[4]);
  closure_5 = StackScreen;
}
