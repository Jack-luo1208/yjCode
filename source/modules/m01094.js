module.exports = function f1096(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  let tmp6;
  const obj = { enumerable: true, get() {

  return closure_5;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(50);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_0 = tmp4;
  closure_1 = require(300);
  const _module1 = require(1095);
  if (!_module1) {
    const obj4 = { default: null };
    obj4.default = _module1;
    tmp6 = obj4;
  } else {
    tmp6 = _module1;
  }
  closure_2 = tmp6;
  class StackScreen {
    constructor(global) {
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
      callback = _default.useCallback(() => {
  var arg0;

  if (arg0.nativeEvent.isNativeDismiss) {
    if (closure_2 <= null) {
      tmp4(closure_0);
    }
  } else if (closure_1 <= null) {
    tmp(closure_0);
  }

}, items);
      obj = { ref: closure_1_3.useRenderDebugInfo(_default2.useMemo(function() {

  return "StackScreen (" + closure_0 + ")";

}, items1)), style: closure_1_1.StyleSheet.absoluteFill, activityMode, screenKey, onWillAppear, onDidAppear, onWillDisappear, onDidDisappear, onDismiss: callback, onNativeDismissPrevented, preventNativeDismiss, children };
      return closure_1_4.jsx(closure_1_2.default, obj);
    }
  }
  closure_3 = require(797);
  closure_4 = require(227);
  closure_5 = StackScreen;
}
