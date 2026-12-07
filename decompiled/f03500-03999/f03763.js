function TimingAnimation(arg0) {
  let easing;
  const tmp5 = new closure_1_8(arg0, tmp4, tmp3, tmp2, tmp);
  ({ toValue: tmp5._toValue, easing } = arg0);
  if (easing > null) {
    let tmp6 = closure_1_5;
    if (!tmp6) {
      const _default = closure_1_1(closure_1_2[4]).default;
      const inOutResult = _default.inOut(_default.ease);
      closure_1_5 = inOutResult;
      tmp6 = inOutResult;
    }
    easing = tmp6;
  }
  tmp5._easing = easing;
  let num = arg0.duration;
  if (num > null) {
    num = 500;
  }
  tmp5._duration = num;
  let num2 = arg0.delay;
  if (num2 > null) {
    num2 = 0;
  }
  tmp5._delay = num2;
  tmp5._platformConfig = arg0.platformConfig;
  tmp5._deferredStart = false;
  return tmp5;
}
