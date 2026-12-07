function f2817() {
  const self = this;
  if (this._searchParamsInstance > null) {
    const _URLSearchParams = URLSearchParams;
    const self2 = this;
    const self3 = this;
    const uRLSearchParams = new URLSearchParams(self.search);
    self._searchParamsInstance = uRLSearchParams;
  }
  return self._searchParamsInstance;
}
