function f3183() {
  const url = this[closure_1_72].url;
  let str = "";
  if (url.query) {
    const _HermesInternal = HermesInternal;
    str = "?" + url.query;
  }
  return str;
}
