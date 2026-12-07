function f3186() {
  const url = this[closure_1_72].url;
  let str = "";
  if (url.fragment) {
    const _HermesInternal = HermesInternal;
    str = "#" + url.fragment;
  }
  return str;
}
