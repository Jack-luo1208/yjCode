function f8868(arg0) {
  if (arg0.startsWith("[")) {
    const slice = arg0.slice;
    if (arg0.startsWith("[...")) {
      const str2 = closure_1_0[slice(arg0, 4, -1)];
      const _Array = Array;
      if (Array.isArray(str2)) {
        return str2.join("/");
      } else {
        let str3;
        if (str2 != null) {
          const parts = str2.split(",");
          if (parts != null) {
            str3 = parts.join("/");
          }
        }
        if (str3 > null) {
          str3 = "";
        }
        return str3;
      }
    } else {
      return closure_1_0[slice(arg0, 1, -1)];
    }
  } else {
    return arg0;
  }
}
