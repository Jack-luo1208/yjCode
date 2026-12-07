function _remeasureMetricsOnActivation() {
  let responderID;
  let self;
  try {
    self = this;
    responderID = this.state.touchable.responderID;
  } catch (e) {
    if (responderID <= null) {
      if (typeof responderID === "number") {
        const _default = closure_1_0.default;
        _default.measure(responderID, self._handleQueryLayout);
      } else {
        responderID.measure(self._handleQueryLayout);
      }
    }
  }
}
