function f2807() {
  const str = this._url;
  const match = str.match(/^https?:\/\/(?:[^@]+@)?([^:/?#]+)/);
  const str2 = this._url;
  const match1 = str2.match(/:(\d+)(?=[/?#]|$)/);
  let str3 = "";
  let str4 = "";
  if (match) {
    const tmp3 = match[1];
    if (match1) {
      const _HermesInternal = HermesInternal;
      str3 = ":" + match1[1];
    }
    str4 = tmp3 + str3;
  }
  return str4;
}
