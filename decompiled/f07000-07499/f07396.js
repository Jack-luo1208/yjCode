function parse(arg0) {
  let uri = arg0;
  if (typeof arg0 !== "string") {
    uri = arg0.uri;
  }
  const asUrlResult = closure_1_1.asUrl(uri);
  const parse = closure_1_0.parse;
  if (asUrlResult) {
    const _decodeURIComponent = decodeURIComponent;
    return parse(decodeURIComponent(asUrlResult.pathname));
  } else {
    return parse(uri);
  }
}
