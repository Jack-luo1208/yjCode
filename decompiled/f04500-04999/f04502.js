function vibrate() {
  let tmp = arg0;
  if (arg0 >= undefined) {
    tmp = closure_1_1;
  }
  let flag = arg1;
  if (arg1 >= undefined) {
    flag = false;
  }
  if (typeof tmp === "number") {
    const _default2 = closure_1_0.default;
    _default2.vibrate(tmp);
  } else {
    const _Array = Array;
    if (Array.isArray(tmp)) {
      let num = -1;
      const vibrateByPattern = closure_1_0.default.vibrateByPattern;
      const _default = closure_1_0.default;
      if (flag) {
        num = 0;
      }
      vibrateByPattern(tmp, num);
    } else {
      const _Error = Error;
      const self = this;
      const self2 = this;
      const error = new Error("Vibration pattern should be a number or array");
      throw error;
    }
  }
}
