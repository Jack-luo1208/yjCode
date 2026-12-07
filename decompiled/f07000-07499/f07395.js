function extname(arg0) {
  let uri = arg0;
  if (typeof arg0 !== "string") {
    uri = arg0.uri;
  }
  const asUrlResult = closure_1_1.asUrl(uri);
  const extname = closure_1_0.extname;
  if (asUrlResult) {
    const _decodeURIComponent = decodeURIComponent;
    return extname(decodeURIComponent(asUrlResult.pathname));
  } else {
    return extname(uri);
  }
}
