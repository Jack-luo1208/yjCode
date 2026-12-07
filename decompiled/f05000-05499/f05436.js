function resolveHref(arg0) {
  if (typeof arg0 === "string") {
    return arg0;
  } else {
    let str = arg0.pathname;
    if (str > null) {
      str = "";
    }
    let params;
    if (arg0 != null) {
      params = arg0.params;
    }
    if (params) {
      const obj = {};
      HermesBuiltin.arraySpread(obj, arg0.params);
      const tmp6 = closure_1_2(str, obj);
      const _Object = Object;
      const pathname = tmp6.pathname;
      const entries = Object.entries(tmp6.params);
      const found = entries.filter(function() { /* body not rendered: F8870 */ });
      const mapped = found.map(() => { /* body not rendered: F8871 */ });
      const joined = mapped.join("&");
      let str3 = "";
      if (joined) {
        const _HermesInternal = HermesInternal;
        str3 = "?" + joined;
      }
      return pathname + str3;
    } else {
      return str;
    }
  }
}
