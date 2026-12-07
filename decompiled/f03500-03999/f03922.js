function _computeBlankness() {
  let computeBlankness;
  let self;
  try {
    self = this;
    computeBlankness = this._fillRateHelper.computeBlankness;
  } catch (e) {
    const blankness = computeBlankness(self.props, self.state.cellsAroundViewport, self._scrollMetrics);
  }
}
