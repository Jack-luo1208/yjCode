function _updateViewableItems(arg0, arg1) {
  let self;
  try {
    self = this;
  } catch (e) {
    closure_3 = self;
    closure_1 = arg0;
    closure_2 = arg1;
    if (self.state.pendingScrollUpdateCount <= 0) {
      let num2 = 0;
      if (self._scrollMetrics.crossAxisLength > 0) {
        num2 = self._scrollMetrics.visibleLength;
      }
      closure_0 = num2;
      const _viewabilityTuples = self._viewabilityTuples;
      const item = _viewabilityTuples.forEach(function() { /* body not rendered: F8259 */ });
    }
  }
}
