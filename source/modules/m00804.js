module.exports = function f806(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp3;
  exports.useTabsScreen = function useTabsScreen() {
  var arg0;

  const componentNodeRef = arg0.componentNodeRef;
  closure_0 = componentNodeRef;
  const onDidAppear = arg0.onDidAppear;
  closure_1 = onDidAppear;
  const onDidDisappear = arg0.onDidDisappear;
  closure_2 = onDidDisappear;
  const onWillAppear = arg0.onWillAppear;
  closure_3 = onWillAppear;
  const onWillDisappear = arg0.onWillDisappear;
  closure_4 = onWillDisappear;
  closure_5 = undefined;
  const screenKey = arg0.screenKey;
  const _default = closure_0.default;
  const ref = _default.useRef(-1);
  closure_5 = ref;
  const _default2 = closure_0.default;
  const effect = _default2.useEffect(() => { /* body not rendered: F9037 */ }, []);
  const items = [];
  const _default3 = closure_0.default;
  items[0] = onWillAppear;
  const items1 = [];
  const _default4 = closure_0.default;
  items1[0] = onDidAppear;
  const callback = _default3.useCallback(function() { /* body not rendered: F9038 */ }, items);
  const items2 = [];
  const _default5 = closure_0.default;
  items2[0] = onWillDisappear;
  const callback1 = _default4.useCallback(function() { /* body not rendered: F9039 */ }, items1);
  const items3 = [];
  const _default6 = closure_0.default;
  items3[0] = onDidDisappear;
  const callback2 = _default5.useCallback(() => { /* body not rendered: F9040 */ }, items2);
  const RNSLog = closure_2.RNSLog;
  let num = ref.current;
  const callback3 = _default6.useCallback(() => { /* body not rendered: F9041 */ }, items3);
  const log = RNSLog.log;
  if (num > null) {
    num = -1;
  }
  log("TabsScreen [" + num + "] render; screenKey: " + screenKey);
  return { componentNodeRef, lifecycleCallbacks: { onWillAppear: callback, onDidAppear: callback1, onWillDisappear: callback2, onDidDisappear: callback3 } };

};
  const _module = require(50);
  if (!_module) {
    const obj = { default: null };
    obj.default = _module;
    tmp3 = obj;
  } else {
    tmp3 = _module;
  }
  closure_0 = tmp3;
  closure_1 = require(300);
  closure_2 = require(797);
}
