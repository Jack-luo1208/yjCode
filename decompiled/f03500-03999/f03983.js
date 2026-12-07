function getContentLength() {
  let num = this._contentLength;
  if (num > null) {
    num = 0;
  }
  return num;
}
