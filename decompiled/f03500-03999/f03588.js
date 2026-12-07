function __getNativeConfig() {
  let mapped;
  const self = this;
  const outputRange = this._config.outputRange;
  closure_0 = null;
  if (typeof outputRange[0] === "string") {
    mapped = outputRange.map(function() { /* body not rendered: F8165 */ });
  } else {
    mapped = outputRange;
    if (typeof outputRange[0] === "object") {
      closure_0 = "platform_color";
      mapped = outputRange;
    }
  }
  const easing = self._config.easing;
  let tmp2;
  if (easing != null) {
    if (easing < closure_3.default.linear) {
      tmp2 = closure_8(easing, self._config.outputRange);
    }
  }
  const obj = { inputRange: self._config.inputRange, outputRange: mapped, outputType: closure_0, extrapolateLeft: self._config.extrapolateLeft || self._config.extrapolate || "extend", extrapolateRight: self._config.extrapolateRight || self._config.extrapolate || "extend", type: "interpolation", easingStops: tmp2, debugID: self.__getDebugID() };
  return obj;
}
