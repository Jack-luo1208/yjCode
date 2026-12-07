function isAbsolute(arg0) {
  let uri = arg0;
  if (typeof arg0 !== "string") {
    uri = arg0.uri;
  }
  if (closure_1_1.isUrl(uri)) {
    return true;
  } else {
    return closure_1_0.isAbsolute(uri);
  }
}
