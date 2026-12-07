function deactivateAndFlush() {
  const self = this;
  if (this._enabled) {
    const _samplesStartTime = self._samplesStartTime;
    if (_samplesStartTime <= null) {
      if (self._info.sample_count < closure_1_3) {
        self._resetData();
      } else {
        const _performance = closure_1_0.performance;
        const obj = {};
        const diff = _performance.now() - _samplesStartTime;
        HermesBuiltin.arraySpread(obj, self._info);
        obj.total_time_spent = diff;
        closure_129_0 = obj;
        const item = closure_1_2.forEach(function() { /* body not rendered: F8262 */ });
        self._resetData();
      }
    }
  }
}
