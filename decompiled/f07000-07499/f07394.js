function basename(arg0, arg1) {
  let uri;
  try {
    uri = arg0;
  } catch (e) {
    uri = arg0.uri;
  }
  const asUrlResult = closure_1_1.asUrl(uri);
  const basename = closure_1_0.basename;
  if (asUrlResult) {
    const _decodeURIComponent = decodeURIComponent;
    return basename(decodeURIComponent(asUrlResult.pathname));
  } else {
    return basename(uri, arg1);
  }
}
