function f10718() {
  let _cancelIdleCallback;
  let tmp2;
  try {
    _cancelIdleCallback = cancelIdleCallback;
    tmp2 = closure_1_0;
  } catch (e) {
    return _cancelIdleCallback(tmp2);
  }
}
