function f2808() {
  const str = this._url;
  const match = str.match(/^https?:\/\/(?:[^@]+@)?([^:/?#]+)/);
  let str2 = "";
  if (match) {
    str2 = match[1];
  }
  return str2;
}
