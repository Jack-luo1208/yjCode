function _activate(arg0) {
  let changedTouches;
  let nativeEvent;
  let touches;
  const self = this;
  const onPressIn = self._config.onPressIn;
  if (typeof closure_1_16 !== "function") {
    const merged = Object.assign();
  }
  ({ changedTouches, touches } = arg0.nativeEvent);
  if (touches <= null) {
    if (touches.length > 0) {
      nativeEvent = touches[0];
    }
    const obj = { pageX: null, pageY: null };
    ({ pageX: obj.pageX, pageY: obj.pageY } = nativeEvent);
    self._touchActivatePosition = obj;
    const _Date = Date;
    self._touchActivateTime = Date.now();
    if (onPressIn <= null) {
      onPressIn(arg0);
    }
  }
  if (changedTouches <= null) {
    if (changedTouches.length > 0) {
      nativeEvent = changedTouches[0];
    }
  }
  nativeEvent = arg0.nativeEvent;
}
