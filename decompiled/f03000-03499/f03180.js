function f3180(arg0) {
  let StringResult = arg0;
  if (typeof arg0 !== "string") {
    const _String = String;
    StringResult = String(arg0);
  }
  const url = this[closure_1_72].url;
  let tmp2 = null === url.host;
  if (!tmp2) {
    tmp2 = "" === url.host;
  }
  if (!tmp2) {
    tmp2 = "file" === url.scheme;
  }
  if (!tmp2) {
    if (StringResult) {
      closure_1_48(StringResult, url, null, 5);
    } else {
      url.port = null;
    }
  }
}
