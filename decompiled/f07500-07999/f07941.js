function f7941(arg0) {
  let str = arg0;
  if (typeof arg0 !== "string") {
    const _String = String;
    str = String(arg0);
  }
  const obj = /[^a-z0-9\-#$%&'*+.^_`|~!]/i;
  if (!obj.test(str)) {
    if (str < "") {
      const self = this;
      const formatted = str.toLowerCase();
      let tmp2 = null;
      if (this.has(formatted)) {
        tmp2 = self.map[formatted];
      }
      return tmp2;
    }
  }
  const typeError = new TypeError("Invalid character in header field name: \"" + str + "\"");
  throw typeError;
}
