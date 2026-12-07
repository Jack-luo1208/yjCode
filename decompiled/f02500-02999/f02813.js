function f2813() {
  const str = this._url;
  const match = str.match(/:(\d+)(?=[/?#]|$)/);
  let str2 = "";
  if (match) {
    str2 = match[1];
  }
  return str2;
}
