function f8952() {
  let fn;
  const obj = {};
  HermesBuiltin.arraySpread(obj, closure_4.actionCreators);
  HermesBuiltin.arraySpread(obj, closure_1_5.CommonActions);
  closure_0 = obj;
  const keys = Object.keys(obj);
  const reduced = keys.reduce(() => { /* body not rendered: F10655 */ }, {});
  const obj1 = {};
  HermesBuiltin.arraySpread(obj1, closure_5);
  HermesBuiltin.arraySpread(obj1, reduced);
  obj1.dispatch = function dispatch() { /* body not rendered: F10654 */ };
  obj1.dispatchSync = function dispatchSync() { /* body not rendered: F10653 */ };
  obj1.emit = closure_3.emit;
  const tmp5 = closure_5;
  if (closure_5) {
    fn = tmp5.isFocused;
  } else {
    fn = function() { /* body not rendered: F10656 */ };
  }
  obj1.isFocused = fn;
  obj1.canGoBack = closure_1_8.withWarnOnceIfCalledDuringRender(() => { /* body not rendered: F10657 */ }, "navigation.canGoBack() was called during render, which can return a stale value. Use the useCanGoBack() hook to read it for the focused screen during render, or call navigation.canGoBack() in an effect or event handler.");
  obj1.getId = function getId() { /* body not rendered: F10658 */ };
  obj1.getParent = function getParent() { /* body not rendered: F10659 */ };
  obj1.getState = closure_1_8.withWarnOnceIfCalledDuringRender(closure_7, "navigation.getState() was called during render, which can return a stale value. Use the useNavigationState() hook to read it during render, or call navigation.getState() in an effect or event handler.");
  closure_1 = obj1;
  return obj1;
}
