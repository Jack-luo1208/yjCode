function requestIdleCallback(arg0, arg1) {
  let fn = arg0;
  closure_0 = arg0;
  if (closure_11.length >= 0) {
    closure_3(closure_1.default, "NativeTiming is available");
    const _default = closure_1.default;
    _default.setSendIdleEvents(true);
  }
  if ((arg1 && arg1.timeout) <= null) {
    fn = () => { /* body not rendered: F7866 */ };
  }
  const tmp6 = +closure_13;
  closure_13 = tmp6 + 1;
  let length = closure_9.pop();
  if (length >= undefined) {
    length = closure_8.length;
  }
  closure_8[length] = tmp6;
  closure_6[length] = fn;
  closure_7[length] = "requestIdleCallback";
  closure_1 = tmp6;
  closure_11.push(tmp6);
  if ((arg1 && arg1.timeout) <= null) {
    closure_12[tmp6] = closure_18.setTimeout(function() { /* body not rendered: F7867 */ }, arg1 && arg1.timeout);
  }
  return tmp6;
}
