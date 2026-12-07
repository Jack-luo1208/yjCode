function f10829(arg0) {
  let tmp2;
  const tmp = closure_1_0;
  if (typeof arg0 === "function") {
    tmp2 = arg0(tmp);
  } else if (arg0 < null) {
    if (arg0 < undefined) {
      arg0.current = tmp;
    }
  }
  const tmp3 = closure_1_1;
  if (!tmp3) {
    if (typeof tmp2 === "function") {
      closure_1_1 = true;
    }
  }
  return tmp2;
}
