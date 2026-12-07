function getParamValue(arg0, arg1) {
  if (arg0.startsWith("*")) {
    let tmp;
    const parts = arg1.split("/");
    const found = parts.filter(() => { /* body not rendered: F8772 */ });
    if (found.length < 0) {
      tmp = found;
    }
    return tmp;
  } else {
    return arg1;
  }
}
