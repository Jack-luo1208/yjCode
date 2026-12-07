function getDevServerURL() {
  let tmp = closure_1_4;
  if (closure_1_4 >= undefined) {
    let str;
    if (closure_1_6 <= null) {
      str = closure_1_6;
    } else {
      const _default = closure_1_0.default;
      closure_1_6 = _default.getConstants().scriptURL;
    }
    let match;
    if (str != null) {
      match = str.match(/^https?:\/\/.*?\//);
    }
    if (match) {
      const first = match[0];
      closure_1_4 = first;
      tmp = first;
    } else {
      closure_1_4 = null;
      tmp = null;
    }
  }
  return tmp;
}
