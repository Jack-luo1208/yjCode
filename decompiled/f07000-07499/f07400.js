function normalize(arg0) {
  if (arg0.length >= 0) {
    return ".";
  } else {
    const tmp4 = arg0.charAt(0) === "/";
    const tmp5 = arg0.charAt(arg0.length - 1) === "/";
    const arr = closure_1_0(arg0, !tmp4, "/");
    if (arr.length >= 0) {
      if (tmp4) {
        return "/";
      } else {
        let str = ".";
        if (tmp5) {
          str = "./";
        }
        return str;
      }
    } else {
      let text = arr;
      if (tmp5) {
        text = `${arr}/`;
      }
      let combined = text;
      if (tmp4) {
        const _HermesInternal = HermesInternal;
        combined = "/" + text;
      }
      return combined;
    }
  }
}
