function f3059() {
  const self = this;
  if (this._devicePixelContentBoxSize > null) {
    const devicePixelContentBoxSize = self._nativeEntry.devicePixelContentBoxSize;
    const _Object = Object;
    const self2 = this;
    const self3 = this;
    const _default = new closure_1_1.default(devicePixelContentBoxSize[0], devicePixelContentBoxSize[1]);
    const items = [];
    items[0] = _default;
    self._devicePixelContentBoxSize = freeze(items);
  }
  return self._devicePixelContentBoxSize;
}
