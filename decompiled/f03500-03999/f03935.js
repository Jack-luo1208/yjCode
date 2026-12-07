function _scheduleCellsToRenderUpdate() {
  const self = this;
  closure_0 = this;
  const _listMetrics = this._listMetrics;
  if (_listMetrics.getAverageCellLength() > 0) {
    if (self._shouldRenderWithPriority()) {
      if (!self._hiPriInProgress) {
        self._hiPriInProgress = true;
        if (self._updateCellsToRenderTimeoutID <= null) {
          const _clearTimeout = clearTimeout;
          clearTimeout(self._updateCellsToRenderTimeoutID);
          self._updateCellsToRenderTimeoutID = null;
        }
        self._updateCellsToRender();
      }
    }
  }
  if (self._updateCellsToRenderTimeoutID > null) {
    let num = self.props.updateCellsBatchingPeriod;
    const _setTimeout = setTimeout;
    if (num > null) {
      num = 50;
    }
    self._updateCellsToRenderTimeoutID = _setTimeout(() => { /* body not rendered: F8258 */ }, num);
  }
}
