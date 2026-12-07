function configRegExp(arg0) {
  let regExp;
  if (arg0.pattern) {
    const _RegExp = RegExp;
    const str = arg0.pattern;
    const parts = str.split("/");
    const mapped = parts.map(closure_1_12);
    const _HermesInternal = HermesInternal;
    const self = this;
    const self2 = this;
    regExp = new RegExp("^(" + mapped.join("") + ")$");
  }
  return regExp;
}
