function f3182(arg0) {
  let StringResult = arg0;
  if (typeof arg0 !== "string") {
    const _String = String;
    StringResult = String(arg0);
  }
  const url = this[closure_1_72].url;
  if (!url.opaquePath) {
    url.path = [];
    closure_1_48(StringResult, url, null, 6);
  }
}
