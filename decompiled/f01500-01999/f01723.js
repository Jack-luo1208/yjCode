function hwbToRgb(arg0, arg1, arg2) {
  const sum = arg1 + arg2;
  if (1 <= sum) {
    const _Math4 = Math;
    const rounded = Math.round(arg1 * 255 / sum);
    return rounded << 24 | rounded << 16 | rounded << 8;
  } else {
    let num3;
    let num8;
    let num13;
    const sum1 = arg0 + 0.3333333333333333;
    let sum2 = sum1;
    if (sum1 < 0) {
      sum2 = sum1 + 1;
    }
    let diff = sum2;
    if (1 < sum2) {
      diff = sum2 - 1;
    }
    if (diff < 0.16666666666666666) {
      num3 = 6 * diff;
    } else {
      num3 = 1;
      if (diff >= 0.5) {
        num3 = 0;
        if (diff < 0.6666666666666666) {
          num3 = (0.6666666666666666 - diff) * 6;
        }
      }
    }
    let sum3 = arg0;
    if (arg0 < 0) {
      sum3 = arg0 + 1;
    }
    let diff1 = sum3;
    if (1 < sum3) {
      diff1 = sum3 - 1;
    }
    if (diff1 < 0.16666666666666666) {
      num8 = 6 * diff1;
    } else {
      num8 = 1;
      if (diff1 >= 0.5) {
        num8 = 0;
        if (diff1 < 0.6666666666666666) {
          num8 = (0.6666666666666666 - diff1) * 6;
        }
      }
    }
    const diff2 = arg0 - 0.3333333333333333;
    let sum4 = diff2;
    if (diff2 < 0) {
      sum4 = diff2 + 1;
    }
    let diff3 = sum4;
    if (1 < sum4) {
      diff3 = sum4 - 1;
    }
    if (diff3 < 0.16666666666666666) {
      num13 = 6 * diff3;
    } else {
      num13 = 1;
      if (diff3 >= 0.5) {
        num13 = 0;
        if (diff3 < 0.6666666666666666) {
          num13 = (0.6666666666666666 - diff3) * 6;
        }
      }
    }
    const diff4 = 1 - arg1 - arg2;
    const _Math = Math;
    const sum5 = num8 * diff4 + arg1;
    const _Math2 = Math;
    const _Math3 = Math;
    const tmp12 = Math.round((num3 * diff4 + arg1) * 255) << 24;
    const tmp13 = Math.round(sum5 * 255) << 16;
    return tmp12 | tmp13 | Math.round((num13 * diff4 + arg1) * 255) << 8;
  }
}
