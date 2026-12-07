function f9294(arg0) {
  if (arg0.startsWith("[...")) {
    const params2 = closure_1_0.params;
    let joined;
    if (params2 != null) {
      const obj = params2[arg0.slice(arg0, 4, -1)];
      if (obj != null) {
        joined = obj.join("/");
      }
    }
    if (!joined) {
      joined = arg0;
    }
    return joined;
  } else {
    if (arg0.startsWith("[")) {
      if (arg0.endsWith("]")) {
        const params = closure_1_0.params;
        let tmp3;
        if (params != null) {
          tmp3 = params[arg0.slice(arg0, 1, -1)];
        }
        if (!tmp3) {
          tmp3 = arg0;
        }
        return tmp3;
      }
    }
    return arg0;
  }
}
