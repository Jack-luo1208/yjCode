function _deactivate(arg0) {
  const self = this;
  closure_129_0 = arg0;
  const onPressOut = this._config.onPressOut;
  closure_129_1 = onPressOut;
  if (onPressOut <= null) {
    let minPressDuration = self._config.minPressDuration;
    let num = closure_1_13;
    if (closure_1_13 >= undefined) {
      num = 0;
    }
    const _Math = Math;
    if (minPressDuration > null) {
      minPressDuration = num;
    }
    const _Date = Date;
    let num3 = self._touchActivateTime;
    const maxResult = max(0, minPressDuration);
    const timestamp = Date.now();
    if (num3 > null) {
      num3 = 0;
    }
    let num4 = self._config.delayPressOut;
    const _Math2 = Math;
    const max2 = Math.max;
    const diff = maxResult - (timestamp - num3);
    const _Math3 = Math;
    const max3 = Math.max;
    if (num4 > null) {
      num4 = 0;
    }
    const max2Result = max2(diff, max3(0, num4));
    if (max2Result > 0) {
      arg0.persist();
      const _setTimeout = setTimeout;
      self._pressOutDelayTimeout = setTimeout(() => { /* body not rendered: F8089 */ }, max2Result);
    } else {
      onPressOut(arg0);
    }
  }
  self._touchActivateTime = null;
}
