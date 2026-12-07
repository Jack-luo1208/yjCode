function pickScale(arg0, arg1) {
  let value;
  try {
    value = arg1;
  } catch (e) {
    if (value > null) {
      const _default = closure_1_0.default;
      value = _default.get();
    }
    let num = 0;
    if (0 < arg0.length) {
      while (arg0[num] < value) {
        num = num + 1;
      }
      return arg0[num];
    }
    let num3 = arg0[arg0.length - 1];
    if (!num3) {
      num3 = 1;
    }
    return num3;
  }
}
