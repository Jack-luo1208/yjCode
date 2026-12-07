function f3058() {
  const self = this;
  if (this._contentBoxSize > null) {
    const contentBoxSize = self._nativeEntry.contentBoxSize;
    const _Object = Object;
    const self2 = this;
    const self3 = this;
    const _default = new closure_1_1.default(contentBoxSize[0], contentBoxSize[1]);
    const items = [];
    items[0] = _default;
    self._contentBoxSize = freeze(items);
  }
  return self._contentBoxSize;
}
