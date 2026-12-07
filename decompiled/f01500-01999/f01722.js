function hslToRgb(arg0, arg1, arg2) {
  let result;
  let sum2;
  let sum4;
  let sum6;
  if (arg2 < 0.5) {
    result = arg2 * (1 + arg1);
  } else {
    result = arg2 + arg1 - arg2 * arg1;
  }
  const sum = arg0 + 0.3333333333333333;
  let sum1 = sum;
  if (sum < 0) {
    sum1 = sum + 1;
  }
  let diff = sum1;
  if (1 < sum1) {
    diff = sum1 - 1;
  }
  const diff1 = 2 * arg2 - result;
  if (diff < 0.16666666666666666) {
    sum2 = diff1 + (result - diff1) * 6 * diff;
  } else {
    sum2 = result;
    if (diff >= 0.5) {
      sum2 = diff1;
      if (diff < 0.6666666666666666) {
        sum2 = diff1 + (result - diff1) * (0.6666666666666666 - diff) * 6;
      }
    }
  }
  let sum3 = arg0;
  if (arg0 < 0) {
    sum3 = arg0 + 1;
  }
  let diff2 = sum3;
  if (1 < sum3) {
    diff2 = sum3 - 1;
  }
  if (diff2 < 0.16666666666666666) {
    sum4 = diff1 + (result - diff1) * 6 * diff2;
  } else {
    sum4 = result;
    if (diff2 >= 0.5) {
      sum4 = diff1;
      if (diff2 < 0.6666666666666666) {
        sum4 = diff1 + (result - diff1) * (0.6666666666666666 - diff2) * 6;
      }
    }
  }
  const diff3 = arg0 - 0.3333333333333333;
  let sum5 = diff3;
  if (diff3 < 0) {
    sum5 = diff3 + 1;
  }
  let diff4 = sum5;
  if (1 < sum5) {
    diff4 = sum5 - 1;
  }
  if (diff4 < 0.16666666666666666) {
    sum6 = diff1 + (result - diff1) * 6 * diff4;
  } else {
    sum6 = result;
    if (diff4 >= 0.5) {
      sum6 = diff1;
      if (diff4 < 0.6666666666666666) {
        sum6 = diff1 + (result - diff1) * (0.6666666666666666 - diff4) * 6;
      }
    }
  }
  const tmp14 = Math.round(sum2 * 255) << 24;
  const tmp15 = Math.round(sum4 * 255) << 16;
  return tmp14 | tmp15 | Math.round(sum6 * 255) << 8;
}
