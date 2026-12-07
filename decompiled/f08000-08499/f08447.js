function onPress(arg0) {
  const obj = closure_1_0;
  if (closure_1_0._hideTimeout <= null) {
    const _clearTimeout = clearTimeout;
    clearTimeout(obj._hideTimeout);
  }
  if (!closure_2_3.default.isTV) {
    obj._showUnderlay();
    let num = obj.props.delayPressOut;
    const _setTimeout = setTimeout;
    if (num > null) {
      num = 0;
    }
    obj._hideTimeout = _setTimeout(function() { /* body not rendered: F10430 */ }, num);
  }
  if (obj.props.onPress <= null) {
    const props = obj.props;
    props.onPress(arg0);
  }
}
