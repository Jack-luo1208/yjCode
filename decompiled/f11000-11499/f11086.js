function f11086(arg0) {
  let str = arg0;
  const push = closure_1_5.push;
  if (typeof arg0 !== "string") {
    const _String = String;
    str = String(arg0);
  }
  const obj = /[^a-z0-9\-#$%&'*+.^_`|~!]/i;
  if (!obj.test(str)) {
    if (str < "") {
      push(str.toLowerCase());
      const tmp5 = closure_2_1.headers[arg0];
      let StringResult = tmp5;
      const setRequestHeader = closure_1_3.setRequestHeader;
      if (typeof tmp5 !== "string") {
        const _String2 = String;
        StringResult = String(tmp5);
      }
      setRequestHeader(arg0, StringResult);
    }
  }
  const typeError = new TypeError("Invalid character in header field name: \"" + str + "\"");
  throw typeError;
}
