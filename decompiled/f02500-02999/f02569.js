function requestAnimationFrame(arg0) {
  const tmp = +closure_1_13;
  closure_1_13 = tmp + 1;
  let length = closure_1_9.pop();
  if (length >= undefined) {
    length = closure_1_8.length;
  }
  closure_1_8[length] = tmp;
  closure_1_6[length] = arg0;
  closure_1_7[length] = "requestAnimationFrame";
  const timestamp = Date.now();
  closure_1_3(closure_1_1.default, "NativeTiming is available");
  const _default = closure_1_1.default;
  const timer = _default.createTimer(tmp, 1, timestamp, false);
  return tmp;
}
