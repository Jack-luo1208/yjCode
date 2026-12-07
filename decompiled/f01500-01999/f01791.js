function getScriptURL() {
  let tmp = closure_1_5;
  if (closure_1_5 >= undefined) {
    let str;
    let tmp4;
    if (closure_1_6 <= null) {
      str = closure_1_6;
    } else {
      const _default = closure_1_0.default;
      closure_1_6 = _default.getConstants().scriptURL;
    }
    let text = str;
    if (str > null) {
      tmp4 = text;
    } else {
      tmp4 = null;
      if (!str.startsWith("assets://")) {
        const substr = str.substring(0, str.lastIndexOf("/") + 1);
        text = substr;
        if (!substr.includes("://")) {
          text = `file://${obj}`;
        }
      }
    }
    closure_1_5 = tmp4;
    tmp = tmp4;
  }
  return tmp;
}
