function activate() {
  const self = this;
  if (this._enabled) {
    if (self._samplesStartTime > null) {
      const _performance = closure_1_0.performance;
      self._samplesStartTime = _performance.now();
    }
  }
}
