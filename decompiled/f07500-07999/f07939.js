function f7939(arg0, arg1) {
  let str = arg0;
  if (typeof arg0 !== "string") {
    const _String = String;
    str = String(arg0);
  }
  const obj = /[^a-z0-9\-#$%&'*+.^_`|~!]/i;
  if (!obj.test(str)) {
    if (str < "") {
      const formatted = str.toLowerCase();
      let StringResult = arg1;
      if (typeof arg1 !== "string") {
        const _String2 = String;
        StringResult = String(arg1);
      }
      const self = this;
      let text = StringResult;
      const map = this.map;
      if (this.map[formatted]) {
        text = `${tmp4}, ${tmp3}`;
      }
      map[formatted] = text;
    }
  }
  const typeError = new TypeError("Invalid character in header field name: \"" + str + "\"");
  throw typeError;
}
