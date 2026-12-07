function normalize(arg0) {
  let uri = arg0;
  if (typeof arg0 !== "string") {
    uri = arg0.uri;
  }
  const str = closure_1_1.asUrl(closure_1_1.encodeURLChars(uri));
  const obj = closure_1_1;
  if (str) {
    const _decodeURIComponent = decodeURIComponent;
    str.pathname = obj.encodeURLChars(closure_1_0.normalize(decodeURIComponent(str.pathname)));
    return str.toString();
  } else {
    return closure_1_0.normalize(uri);
  }
}
