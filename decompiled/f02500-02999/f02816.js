function f2816(arg0) {
  let substr = arg0;
  if (arg0.startsWith("?")) {
    substr = arg0.slice(1);
  }
  const self = this;
  const str = this._url;
  const str2 = str.split("?")[0];
  const first = str2.split("#")[0];
  const hash = this.hash;
  if (substr) {
    self._url = `${tmp2}?${tmp}${hash}`;
  } else {
    self._url = first + hash;
  }
  self._searchParamsInstance = null;
}
