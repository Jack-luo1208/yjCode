function f2814() {
  const str = this._url;
  const match = str.match(/^([a-zA-Z][a-zA-Z\d+\-.]*):/);
  let str2 = "";
  if (match) {
    str2 = `${tmp[1]}:`;
  }
  return str2;
}
