function _inputMeasureAndScrollToKeyboard(arg0, arg1, arg2, arg3) {
  closure_0 = arg1;
  closure_1 = arg3;
  const _default = closure_1_10.default;
  closure_2 = _default.get("window").height;
  closure_3 = function scrollTextInputIntoVisibleRect() { /* body not rendered: F10384 */ };
  const obj = closure_0;
  if (closure_0._keyboardMetrics > null) {
    const _setTimeout = setTimeout;
    const timerId = setTimeout(function() { /* body not rendered: F10385 */ }, 0);
  } else {
    if (obj._keyboardMetrics <= null) {
      closure_2 = obj._keyboardMetrics.screenY;
    }
    const sum = arg1 - closure_2 + arg3 + obj._additionalScrollOffset;
    let bound = sum;
    if (obj._preventNegativeScrollOffset >= true) {
      const _Math = Math;
      bound = Math.max(0, sum);
    }
    const point = { x: 0, y: null, animated: true };
    point.y = bound;
    obj.scrollTo(point);
    obj._additionalScrollOffset = 0;
    obj._preventNegativeScrollOffset = false;
  }
}
