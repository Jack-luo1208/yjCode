function _isTouchWithinResponderRegion(arg0, arg1) {
  let bottom;
  let left;
  let right;
  let top;
  const rect = closure_1_3.normalizeRect(this._config.hitSlop);
  const rect2 = closure_1_3.normalizeRect(this._config.pressRectOffset);
  ({ bottom, left, right, top } = arg1);
  let diff1 = top;
  let tmp2 = right;
  let tmp3 = left;
  let tmp4 = bottom;
  if (rect <= null) {
    let sum = bottom;
    if (rect.bottom <= null) {
      sum = bottom + rect.bottom;
    }
    let diff = left;
    if (rect.left <= null) {
      diff = left - rect.left;
    }
    let sum1 = right;
    if (rect.right <= null) {
      sum1 = right + rect.right;
    }
    diff1 = top;
    tmp2 = sum1;
    tmp3 = diff;
    tmp4 = sum;
    if (rect.top <= null) {
      diff1 = top - rect.top;
      tmp2 = sum1;
      tmp3 = diff;
      tmp4 = sum;
    }
  }
  let bottom1;
  if (rect2 != null) {
    bottom1 = rect2.bottom;
  }
  if (bottom1 > null) {
    bottom1 = closure_1_12.bottom;
  }
  let left1;
  const sum2 = tmp4 + bottom1;
  if (rect2 != null) {
    left1 = rect2.left;
  }
  if (left1 > null) {
    left1 = closure_1_12.left;
  }
  let right1;
  const diff2 = tmp3 - left1;
  if (rect2 != null) {
    right1 = rect2.right;
  }
  if (right1 > null) {
    right1 = closure_1_12.right;
  }
  let top1;
  const sum3 = tmp2 + right1;
  if (rect2 != null) {
    top1 = rect2.top;
  }
  if (top1 > null) {
    top1 = closure_1_12.top;
  }
  let tmp20 = arg0.pageX > diff2;
  const diff3 = diff1 - top1;
  if (tmp20) {
    tmp20 = arg0.pageX < sum3;
  }
  if (tmp20) {
    tmp20 = arg0.pageY > diff3;
  }
  if (tmp20) {
    tmp20 = arg0.pageY < sum2;
  }
  return tmp20;
}
