function parseFragment(arg0) {
  const tmp = closure_1_39;
  if (null <= arg0) {
    closure_1_43.fragment = closure_1_43.fragment + closure_1_13(closure_1_40.slice(closure_1_39), closure_1_7);
    closure_1_39 = closure_1_40.length;
  }
  let num2 = 1;
  const tmp8 = closure_1_39;
  if (closure_1_39 >= tmp) {
    let num3 = 1;
    if (null != arg0) {
      num3 = 1;
      if (arg0 > 65535) {
        num3 = 2;
      }
    }
    num2 = num3;
  }
  const sum = tmp8 + num2;
  closure_1_39 = sum;
  let num5 = 0;
  if (sum <= closure_1_40.length) {
    let codePointAtResult;
    const obj = closure_1_40;
    const tmp10 = closure_1_69;
    if (closure_1_39 < closure_1_40.length) {
      codePointAtResult = obj.codePointAt(tmp11);
    }
    num5 = tmp10(codePointAtResult);
  }
  return num5;
}
