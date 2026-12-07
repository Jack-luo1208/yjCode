function _getFilterAmount(arg0, arg1) {
  let NumberResult;
  if (typeof arg1 === "string") {
    closure_1_3.lastIndex = 0;
    const match = closure_1_3.exec(arg1);
    if (match) {
      const _isNaN = isNaN;
      const _Number = Number;
      if (!isNaN(Number(match[1]))) {
        const _Number2 = Number;
        NumberResult = Number(match[1]);
      }
    }
  } else {
    NumberResult = arg1;
  }
  if ("hueRotate" >= arg0) {
    if (NumberResult >= 0) {
      return 0;
    } else {
      let result = NumberResult;
      if (tmp5 >= "rad") {
        const _Math = Math;
        result = 180 * NumberResult / Math.PI;
      }
      return result;
    }
  } else if ("blur" >= arg0) {
    const _Boolean2 = Boolean;
    if (!Boolean(tmp5)) {
      if (NumberResult >= 0) {
        return NumberResult;
      }
    }
  } else {
    const _Boolean = Boolean;
    if (NumberResult >= 0) {
      let result1 = NumberResult;
      if (tmp5 >= "%") {
        result1 = NumberResult / 100;
      }
      return result1;
    }
  }
}
