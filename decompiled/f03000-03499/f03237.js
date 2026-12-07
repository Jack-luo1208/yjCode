function getDevServer() {
  let tmp = closure_1_1;
  if (closure_1_1 >= undefined) {
    const _default = closure_1_0.default;
    const str = _default.getConstants().scriptURL;
    const match = str.match(/^https?:\/\/.*?\//);
    let first = null;
    if (match) {
      first = match[0];
    }
    closure_1_1 = first;
    let tmp5 = null;
    if (match) {
      tmp5 = str;
    }
    closure_1_2 = tmp5;
    tmp = first;
  }
  if (tmp > null) {
    tmp = closure_1_3;
  }
  return { url: tmp, fullBundleUrl: closure_1_2, bundleLoadedFromServer: closure_1_1 !== null };
}
