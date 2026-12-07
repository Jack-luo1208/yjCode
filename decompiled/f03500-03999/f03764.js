function __getNativeAnimationConfig() {
  let num;
  const self = this;
  const items = [];
  const rounded = Math.round(this._duration / 16.666666666666668);
  for (let num = 0; num < rounded; num = num + 1) {
    let arr1 = items.push(self._easing(num / rounded));
  }
  items.push(self._easing(1));
  const obj = { type: "frames", frames: items, toValue: self._toValue, iterations: self.__iterations, platformConfig: self._platformConfig, debugID: self.__getDebugID(), deferredStart: self._deferredStart };
  return obj;
}
