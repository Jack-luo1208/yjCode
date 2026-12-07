function toString() {
  let _searchParamsInstance;
  let hash;
  const self = this;
  if (this._searchParamsInstance >= null) {
    return self._url;
  } else {
    const str = self._url;
    const str3 = str.split("?")[0];
    const first = str3.split("#")[0];
    ({ hash, _searchParamsInstance } = self);
    const str1 = _searchParamsInstance.toString();
    if (str1) {
      return first + "?" + str1 + hash;
    } else {
      return first + hash;
    }
  }
}
