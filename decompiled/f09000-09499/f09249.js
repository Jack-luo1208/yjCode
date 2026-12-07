function f9249() {
  let tmp2 = closure_1_0;
  let tmp3 = !closure_1_0;
  if (closure_1_0) {
    let tmp4 = "src" in tmp2;
    if (tmp4) {
      tmp4 = tmp2.src instanceof Promise;
    }
    tmp3 = !tmp4;
  }
  if (!tmp3) {
    tmp2 = closure_1_3;
  }
  if (tmp2) {
    if (closure_1_2) {
      if ("src" in tmp2) {
        const obj = {};
        HermesBuiltin.arraySpread(obj, tmp2);
        obj.renderingMode = tmp6;
        return obj;
      }
    }
  }
  return tmp2;
}
