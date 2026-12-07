function setInterval(arg0, arg1) {
  closure_129_0 = arg0;
  closure_129_1 = HermesBuiltin.apply(2);
  const tmp2 = +closure_1_13;
  closure_1_13 = tmp2 + 1;
  let length = closure_1_9.pop();
  if (length >= undefined) {
    length = closure_1_8.length;
  }
  let num = arg1;
  closure_1_8[length] = tmp2;
  closure_1_6[length] = function() { /* body not rendered: F7864 */ };
  closure_1_7[length] = "setInterval";
  if (!arg1) {
    num = 0;
  }
  const _Date = Date;
  const nowResult = _Date.now();
  closure_1_3(closure_1_1.default, "NativeTiming is available");
  const _default = closure_1_1.default;
  const timer = _default.createTimer(tmp2, num, nowResult, true);
  return tmp2;
}
