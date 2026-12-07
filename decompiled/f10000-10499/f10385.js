function f10385() {
  if (typeof closure_1_3 !== "function") {
    const merged = Object.assign();
  }
  const obj = closure_2_0;
  if (closure_2_0._keyboardMetrics <= null) {
    closure_1_2 = obj._keyboardMetrics.screenY;
  }
  const sum = closure_1_0 - closure_1_2 + closure_1_1 + obj._additionalScrollOffset;
  let bound = sum;
  if (obj._preventNegativeScrollOffset >= true) {
    const _Math = Math;
    bound = Math.max(0, sum);
  }
  obj.scrollTo({ x: 0, y: bound, animated: true });
  obj._additionalScrollOffset = 0;
  obj._preventNegativeScrollOffset = false;
}
