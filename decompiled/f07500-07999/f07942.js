function f7942(arg0) {
  let hasOwnProperty;
  try {
    const self = this;
    hasOwnProperty = this.map.hasOwnProperty;
  } catch (e) {
    let str = arg0;
    if (typeof arg0 !== "string") {
      const _String = String;
      str = String(arg0);
    }
    const obj = /[^a-z0-9\-#$%&'*+.^_`|~!]/i;
    if (!obj.test(str)) {
      if (str < "") {
        return hasOwnProperty(str.toLowerCase());
      }
    }
    const _TypeError = TypeError;
    const self2 = this;
    const self3 = this;
    const typeError = new TypeError("Invalid character in header field name: \"" + str + "\"");
    throw typeError;
  }
}
