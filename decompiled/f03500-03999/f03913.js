function componentWillUnmount() {
  const self = this;
  if (this._isNestedWithSameOrientation()) {
    const context = self.context;
    const obj = { ref: null };
    obj.ref = self;
    const result = context.unregisterAsNestedChild(obj);
  }
  clearTimeout(self._updateCellsToRenderTimeoutID);
  const _viewabilityTuples = self._viewabilityTuples;
  const item = _viewabilityTuples.forEach(() => { /* body not rendered: F8251 */ });
  const _fillRateHelper = self._fillRateHelper;
  _fillRateHelper.deactivateAndFlush();
}
