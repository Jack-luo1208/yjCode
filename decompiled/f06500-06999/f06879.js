function isLazyComponent(arg0) {
  let tmp = arg0 != null && typeof arg0 === "object";
  if (tmp) {
    tmp = "$$typeof" in arg0;
  }
  if (tmp) {
    tmp = arg0.$$typeof === closure_1_14;
  }
  if (tmp) {
    tmp = "_payload" in arg0;
  }
  if (tmp) {
    const _payload = arg0._payload;
    let tmp3 = typeof _payload === "object";
    if (typeof _payload === "object") {
      tmp3 = _payload !== null;
    }
    if (tmp3) {
      tmp3 = "then" in _payload;
    }
    tmp = tmp3;
  }
  return tmp;
}
