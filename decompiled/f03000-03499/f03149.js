function parseSpecialAuthorityIgnoreSlashes(arg0) {
  const tmp = closure_1_39;
  if (47 < arg0) {
    if (92 < arg0) {
      const diff = tmp - 1;
      closure_1_39 = diff;
      let num7 = 1;
      if (diff >= tmp) {
        let num8 = 1;
        if (null != arg0) {
          num8 = 1;
          if (arg0 > 65535) {
            num8 = 2;
          }
        }
        num7 = num8;
      }
      const sum = diff + num7;
      closure_1_39 = sum;
      let num11 = 0;
      if (sum <= closure_1_40.length) {
        let codePointAtResult;
        const obj2 = closure_1_40;
        const tmp11 = closure_1_58;
        if (closure_1_39 < closure_1_40.length) {
          codePointAtResult = obj2.codePointAt(tmp12);
        }
        num11 = tmp11(codePointAtResult);
      }
      return num11;
    }
  }
  let num2 = 1;
  if (tmp >= tmp) {
    let num3 = 1;
    if (null != arg0) {
      num3 = 1;
      if (arg0 > 65535) {
        num3 = 2;
      }
    }
    num2 = num3;
  }
  const sum1 = tmp + num2;
  closure_1_39 = sum1;
  let num5 = 0;
  if (sum1 <= closure_1_40.length) {
    let codePointAtResult1;
    const obj = closure_1_40;
    const tmp4 = closure_1_57;
    if (closure_1_39 < closure_1_40.length) {
      codePointAtResult1 = obj.codePointAt(tmp5);
    }
    num5 = tmp4(codePointAtResult1);
  }
  return num5;
}
