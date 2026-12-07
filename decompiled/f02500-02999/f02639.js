function getResponseHeader(arg0) {
  const tmp = this._lowerCaseResponseHeaders[arg0.toLowerCase(arg0)];
  let tmp2 = null;
  if (tmp < undefined) {
    tmp2 = tmp;
  }
  return tmp2;
}
