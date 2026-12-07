function uriObjectToString(arg0) {
  let uri = arg0;
  if (typeof arg0 !== "string") {
    uri = arg0.uri;
  }
  return uri;
}
