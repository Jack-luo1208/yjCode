function enqueue(arg0) {
  const obj = {};
  HermesBuiltin.arraySpread(obj, arg0);
  obj.actionId = closure_2_6.markActionEnqueuedAndReturnId();
  closure_129_0 = obj;
  closure_1_0(() => { /* body not rendered: F11133 */ });
}
