function f3174(arg0) {
  let StringResult = arg0;
  if (typeof arg0 !== "string") {
    const _String = String;
    StringResult = String(arg0);
  }
  const url = this[closure_1_72].url;
  let tmp3 = null === url.host;
  const tmp2 = closure_1_72;
  if (!tmp3) {
    tmp3 = "" === url.host;
  }
  if (!tmp3) {
    tmp3 = "file" === url.scheme;
  }
  if (!tmp3) {
    this[tmp2].url.password = closure_1_13(StringResult, closure_1_11);
  }
}
