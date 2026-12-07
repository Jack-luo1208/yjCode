function f10594(arg0) {
  try {
    closure_0 = arg0;
  } catch (e) {
    const found = closure_1_0.find(() => { /* body not rendered: F11129 */ });
    closure_1 = found;
    let joined;
    if (found != null) {
      const str = found.path;
      const parts = str.split("/");
      const _Boolean = Boolean;
      const found1 = parts.filter(Boolean);
      joined = found1.join("/");
    }
    let length;
    if (found != null) {
      const _RegExp = RegExp;
      const replace = found.pattern.replace;
      const _HermesInternal = HermesInternal;
      const self = this;
      const self2 = this;
      const str3 = found.pattern;
      const regExp = new RegExp("" + closure_2_1.escapeStringRegexp(joined) + "$");
      const str6 = replace(regExp, "");
      if (str6 != null) {
        length = str6.split("/").length;
      }
    }
    closure_2 = length;
    let reduced;
    if (joined != null) {
      const parts1 = joined.split("/");
      reduced = parts1.reduce(function() { /* body not rendered: F11130 */ }, {});
    }
    if (reduced) {
      const _Object = Object;
      if (Object.keys(reduced).length) {
        const _Object2 = Object;
        const merged = Object.assign(closure_1_3, reduced);
        const obj1 = { name: null, params: null };
        obj1.name = arg0;
        obj1.params = reduced;
        return obj1;
      }
    }
    const obj4 = { name: null };
    obj4.name = arg0;
    return obj4;
  }
}
