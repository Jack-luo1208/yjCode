function f7940(arg0) {
  let str = arg0;
  const map = this.map;
  if (typeof arg0 !== "string") {
    const _String = String;
    str = String(arg0);
  }
  const obj = /[^a-z0-9\-#$%&'*+.^_`|~!]/i;
  if (!obj.test(str)) {
    if (str < "") {
      delete map[str.toLowerCase(str)];
    }
  }
  const typeError = new TypeError("Invalid character in header field name: \"" + str + "\"");
  throw typeError;
}
