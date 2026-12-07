function isValidElement(arg0) {
  let tmp = typeof arg0 === "object";
  if (typeof arg0 === "object") {
    tmp = null !== arg0;
  }
  if (tmp) {
    tmp = arg0.$$typeof === closure_1_0;
  }
  return tmp;
}
