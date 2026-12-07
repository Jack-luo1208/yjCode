function f3057() {
  const self = this;
  if (this._borderBoxSize > null) {
    const borderBoxSize = self._nativeEntry.borderBoxSize;
    const _Object = Object;
    const self2 = this;
    const self3 = this;
    const _default = new closure_1_1.default(borderBoxSize[0], borderBoxSize[1]);
    const items = [];
    items[0] = _default;
    self._borderBoxSize = freeze(items);
  }
  return self._borderBoxSize;
}
