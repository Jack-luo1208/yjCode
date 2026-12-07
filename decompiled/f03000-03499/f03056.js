function f3056() {
  const self = this;
  if (this._contentRect > null) {
    const contentRect = self._nativeEntry.contentRect;
    const self2 = this;
    const self3 = this;
    const _default = new closure_1_0.default(contentRect[0], contentRect[1], contentRect[2], contentRect[3]);
    self._contentRect = _default;
  }
  return self._contentRect;
}
