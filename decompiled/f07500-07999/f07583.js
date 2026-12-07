function t(arg0) {
  let tmp2;
  try {
    tmp2 = typeof arg0 === "object";
    if (!tmp2) {
      tmp2 = typeof arg0 === "function";
    }
    return tmp2;
  } catch (e) {
    tmp2 = null !== arg0;
  }
}
