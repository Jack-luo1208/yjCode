function onPressIn(arg0) {
  let _hideTimeout;
  let obj;
  try {
    obj = closure_1_0;
    _hideTimeout = closure_1_0._hideTimeout;
  } catch (e) {
    if (_hideTimeout <= null) {
      const _clearTimeout = clearTimeout;
      clearTimeout(obj._hideTimeout);
      obj._hideTimeout = null;
    }
    obj._showUnderlay();
    if (obj.props.onPressIn <= null) {
      const props = obj.props;
      props.onPressIn(arg0);
    }
  }
}
