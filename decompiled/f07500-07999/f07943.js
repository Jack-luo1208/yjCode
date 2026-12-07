function f7943(arg0, arg1) {
  let str = arg0;
  const map = this.map;
  if (typeof arg0 !== "string") {
    const _String = String;
    str = String(arg0);
  }
  const obj = /[^a-z0-9\-#$%&'*+.^_`|~!]/i;
  if (!obj.test(str)) {
    if (str < "") {
      let StringResult = arg1;
      const formatted = str.toLowerCase();
      if (typeof arg1 !== "string") {
        const _String2 = String;
        StringResult = String(arg1);
      }
      map[formatted] = StringResult;
    }
  }
  const typeError = new TypeError("Invalid character in header field name: \"" + str + "\"");
  throw typeError;
}
