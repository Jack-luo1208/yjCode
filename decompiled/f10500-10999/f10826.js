function f10826(arg0) {
  let tmp = closure_2_5.isValidElement(arg0) && typeof arg0.type === "function";
  if (tmp) {
    tmp = "__radixId" in arg0.type;
  }
  if (tmp) {
    tmp = arg0.type.__radixId === closure_2_9;
  }
  if (tmp) {
    closure_1_1 = true;
    const props = arg0.props;
    const tmp5 = "child" in arg0.props ? props.child : props.children;
    let tmp7 = tmp5 != null && typeof tmp5 === "object";
    if (tmp7) {
      tmp7 = "$$typeof" in tmp5;
    }
    if (tmp7) {
      tmp7 = tmp5.$$typeof === closure_2_14;
    }
    if (tmp7) {
      tmp7 = "_payload" in tmp5;
    }
    if (tmp7) {
      const _payload = tmp5._payload;
      let tmp9 = typeof _payload === "object";
      if (typeof _payload === "object") {
        tmp9 = _payload !== null;
      }
      if (tmp9) {
        tmp9 = "then" in _payload;
      }
      tmp7 = tmp9;
    }
    let tmp10 = tmp5;
    if (tmp7) {
      let tmp12 = tmp5;
      tmp10 = tmp5;
      if (typeof closure_2_19 === "function") {
        while (true) {
          let tmp13 = closure_2_19;
          let tmp14 = closure_2_19(tmp12._payload);
          let tmp15 = tmp14 != null && typeof tmp14 === "object" && "$$typeof" in tmp14;
          if (tmp15) {
            let tmp16 = closure_2_14;
            tmp15 = tmp14.$$typeof === closure_2_14;
          }
          if (tmp15) {
            tmp15 = "_payload" in tmp14;
          }
          if (tmp15) {
            let _payload2 = tmp14._payload;
            let tmp17 = typeof _payload2 === "object";
            if (typeof _payload2 === "object") {
              tmp17 = _payload2 !== null;
            }
            if (tmp17) {
              tmp17 = "then" in _payload2;
            }
            tmp15 = tmp17;
          }
          tmp10 = tmp14;
          if (!tmp15) {
            break;
          } else {
            tmp12 = tmp14;
            tmp10 = tmp14;
            if (typeof tmp13 !== "function") {
              break;
            }
          }
        }
      }
    }
    closure_1_0 = closure_2_12(arg0, tmp10);
    let children;
    const push = closure_1_2.push;
    if (closure_1_0 != null) {
      const props2 = closure_1_0.props;
      if (props2 != null) {
        children = props2.children;
      }
    }
    push(children);
  } else {
    closure_1_2.push(arg0);
  }
}
