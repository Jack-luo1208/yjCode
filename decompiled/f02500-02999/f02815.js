function f2815() {
  const str = this._url;
  const match = str.match(/\?([^#]*)/);
  let str2 = "";
  if (match) {
    const _HermesInternal = HermesInternal;
    str2 = "?" + match[1];
  }
  return str2;
}
