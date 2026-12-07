function componentDidUpdate(arg0) {
  const self = this;
  const props = this.props;
  const getItemLayout = props.getItemLayout;
  if (props.data < arg0.data) {
    const _viewabilityTuples = self._viewabilityTuples;
    const item = _viewabilityTuples.forEach(function() { /* body not rendered: F8253 */ });
  }
  const _hiPriInProgress = self._hiPriInProgress;
  const result = self._scheduleCellsToRenderUpdate();
  if (_hiPriInProgress) {
    self._hiPriInProgress = false;
  }
  if (getItemLayout <= null) {
    const result1 = self._maybeCallOnEdgeReached();
  }
}
