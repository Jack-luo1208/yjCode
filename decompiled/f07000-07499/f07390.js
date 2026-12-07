function relative(arg0, arg1) {
  let uri = arg0;
  if (typeof arg0 !== "string") {
    uri = arg0.uri;
  }
  let uri2 = arg1;
  if (typeof arg1 !== "string") {
    uri2 = arg1.uri;
  }
  const obj = closure_1_1;
  if (closure_1_1.isUrl(uri)) {
    const pathname = obj.asUrl(uri).pathname;
  }
  if (obj.isUrl(uri2)) {
    const pathname2 = obj.asUrl(uri2).pathname;
  }
  return closure_1_0.relative(uri, uri2);
}
