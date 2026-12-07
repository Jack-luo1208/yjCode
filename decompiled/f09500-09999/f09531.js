function f9531() {
  const obj = {};
  const keys = Object.keys(closure_2_17.CommonActions);
  HermesBuiltin.arraySpread(obj, keys.reduce(() => { /* body not rendered: F10811 */ }, {}));
  HermesBuiltin.arraySpread(obj, closure_1_2.create("root"));
  obj.dispatch = closure_1_9;
  obj.dispatchSync = closure_1_10;
  obj.isFocused = function isFocused() { /* body not rendered: F10812 */ };
  obj.canGoBack = closure_1_11;
  obj.getParent = function getParent() { /* body not rendered: F10813 */ };
  obj.getState = closure_1_12;
  obj.getRootState = closure_1_12;
  obj.getCurrentRoute = closure_1_13;
  obj.getCurrentOptions = closure_1_15;
  obj.isReady = function isReady() { /* body not rendered: F10814 */ };
  obj.setOptions = function setOptions() { /* body not rendered: F10815 */ };
  return obj;
}
