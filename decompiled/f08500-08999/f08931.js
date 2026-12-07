function f8931(arg0, arg1) {
  let str = "";
  if (arg1) {
    str = "p\0";
  }
  const combined = "" + str + arg0.key;
  const tmp4 = closure_4.current[combined];
  if (tmp4) {
    return tmp4;
  } else {
    if (typeof closure_6 !== "function") {
      const merged = Object.assign();
    }
    closure_0 = arg0;
    closure_1 = arg1;
    const obj = {};
    HermesBuiltin.arraySpread(obj, closure_2.actionCreators);
    HermesBuiltin.arraySpread(obj, closure_1_3.CommonActions);
    closure_2 = obj;
    const _Object = Object;
    const keys = Object.keys(obj);
    const reduced = keys.reduce(() => { /* body not rendered: F10638 */ }, {});
    const emit = closure_0.emit;
    const obj1 = {};
    const arraySpreadResult2 = HermesBuiltin.arraySpread(obj1, closure_0, Object.assign({ emit: 0 }));
    closure_3 = arraySpreadResult2;
    const obj4 = {};
    HermesBuiltin.arraySpread(obj4, arraySpreadResult2);
    HermesBuiltin.arraySpread(obj4, reduced);
    HermesBuiltin.arraySpread(obj4, closure_3.create(arg0.key));
    obj4.dispatch = function dispatch() { /* body not rendered: F10637 */ };
    obj4.dispatchSync = function dispatchSync() { /* body not rendered: F10636 */ };
    obj4.getParent = function getParent() { /* body not rendered: F10639 */ };
    obj4.setOptions = function setOptions() { /* body not rendered: F10640 */ };
    obj4.isFocused = closure_1_4.withWarnOnceIfCalledDuringRender(function() { /* body not rendered: F10641 */ }, "navigation.isFocused() was called during render, which can return a stale value. Use the useIsFocused() hook to read focus during render, or call navigation.isFocused() in an effect or event handler.");
    closure_4 = obj4;
    tmp3.current[combined] = obj4;
    return obj4;
  }
}
