function _measureResponderRegion() {
  const self = this;
  if (self._responderID <= null) {
    if (typeof self._responderID === "number") {
      const _default = closure_1_2.default;
      _default.measure(self._responderID, self._measureCallback);
    } else {
      const _responderID = self._responderID;
      _responderID.measure(self._measureCallback);
    }
  }
}
