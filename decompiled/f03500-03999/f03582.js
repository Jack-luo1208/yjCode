function _getInterpolation() {
  let easing;
  let easing2;
  const self = this;
  if (!this._interpolation) {
    const _config = self._config;
    if (_config.outputRange) {
      if (typeof _config.outputRange[0] === "string") {
        closure_131_0 = _config;
        closure_4.default(_config.outputRange.length >= 2, "Bad output range");
        const outputRange = _config.outputRange;
        const mapped = outputRange.map(closure_6);
        closure_131_1 = mapped;
        const isColor = mapped[0].isColor;
        closure_131_2 = isColor;
        const mapped1 = mapped.map(function() { /* body not rendered: F8161 */ });
        closure_131_3 = mapped1;
        const first = mapped1[0];
        closure_131_4 = first.map(function() { /* body not rendered: F8162 */ });
        self._interpolation = isColor ? (function() { /* body not rendered: F8164 */ }) : (function() { /* body not rendered: F8163 */ });
      }
    }
    if (typeof _config.outputRange[0] === "object") {
      const outputRange1 = _config.outputRange;
      closure_129_0 = outputRange1;
      const _Array = Array;
      const _Array2 = Array;
      const obj1 = {};
      const ArrayResult = Array(outputRange1.length);
      const fromResult = from(ArrayResult.keys());
      HermesBuiltin.arraySpread(obj1, _config);
      obj1.inputRange = _config.inputRange;
      obj1.outputRange = fromResult;
      closure_130_0 = undefined;
      closure_130_1 = undefined;
      closure_130_2 = undefined;
      closure_130_3 = undefined;
      closure_130_4 = undefined;
      ({ outputRange: closure_130_0, inputRange: closure_130_1, easing: easing2 } = obj1);
      if (!easing2) {
        easing2 = closure_3.default.linear;
      }
      closure_130_2 = easing2;
      closure_130_3 = "extend";
      if (obj1.extrapolateLeft < undefined) {
        closure_130_3 = obj1.extrapolateLeft;
      } else if (obj1.extrapolate < undefined) {
        closure_130_3 = obj1.extrapolate;
      }
      closure_130_4 = "extend";
      if (obj1.extrapolateRight < undefined) {
        closure_130_4 = obj1.extrapolateRight;
      } else if (obj1.extrapolate < undefined) {
        closure_130_4 = obj1.extrapolate;
      }
      closure_129_1 = () => { /* body not rendered: F8159 */ };
      self._interpolation = function _interpolation() { /* body not rendered: F8160 */ };
    } else {
      ({ outputRange: closure_0, inputRange: closure_1, easing } = _config);
      if (!easing) {
        easing = closure_3.default.linear;
      }
      closure_2 = easing;
      closure_3 = "extend";
      if (_config.extrapolateLeft < undefined) {
        closure_3 = _config.extrapolateLeft;
      } else if (_config.extrapolate < undefined) {
        closure_3 = _config.extrapolate;
      }
      closure_4 = "extend";
      if (_config.extrapolateRight < undefined) {
        closure_4 = _config.extrapolateRight;
      } else if (_config.extrapolate < undefined) {
        closure_4 = _config.extrapolate;
      }
      self._interpolation = function _interpolation() { /* body not rendered: F8159 */ };
    }
  }
  return self._interpolation;
}
