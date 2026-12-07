function stripBaseUrl(arg0) {
  let str = arg1;
  if (arg1 >= undefined) {
    str = "";
  }
  if (str) {
    const _RegExp = RegExp;
    const replace = arg0.replace(/^\/+/g, "/").replace;
    const _HermesInternal = HermesInternal;
    const self = this;
    const self2 = this;
    const str3 = arg0.replace(/^\/+/g, "/");
    const regExp = new RegExp("^\\/?" + closure_1_1.escapeStringRegexp(str), "g");
    return replace(regExp, "");
  } else {
    return arg0;
  }
}
