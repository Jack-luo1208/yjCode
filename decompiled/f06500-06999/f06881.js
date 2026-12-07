function useUnwrappedLazy(arg0) {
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
  let tmp4 = arg0;
  if (tmp) {
    let tmp6 = arg0;
    tmp4 = arg0;
    if (typeof closure_1_19 === "function") {
      while (true) {
        let tmp7 = closure_1_19;
        let tmp8 = closure_1_19(tmp6._payload);
        let tmp9 = tmp8 != null && typeof tmp8 === "object" && "$$typeof" in tmp8;
        if (tmp9) {
          let tmp10 = closure_1_14;
          tmp9 = tmp8.$$typeof === closure_1_14;
        }
        if (tmp9) {
          tmp9 = "_payload" in tmp8;
        }
        if (tmp9) {
          let _payload2 = tmp8._payload;
          let tmp11 = typeof _payload2 === "object";
          if (typeof _payload2 === "object") {
            tmp11 = _payload2 !== null;
          }
          if (tmp11) {
            tmp11 = "then" in _payload2;
          }
          tmp9 = tmp11;
        }
        tmp4 = tmp8;
        if (!tmp9) {
          break;
        } else {
          tmp6 = tmp8;
          tmp4 = tmp8;
          if (typeof tmp7 !== "function") {
            break;
          }
        }
      }
    }
  }
  return tmp4;
}
