function canParse(arg0, arg1) {
  let StringResult = arg0;
  if (typeof arg0 !== "string") {
    const _String = String;
    StringResult = String(arg0);
  }
  let tmp2 = arg1;
  if (undefined < arg1) {
    let StringResult1 = arg1;
    if (typeof arg1 !== "string") {
      const _String2 = String;
      StringResult1 = String(arg1);
    }
    tmp2 = StringResult1;
  }
  let tmp4 = null;
  if (null != tmp2) {
    tmp4 = closure_1_48(tmp2, null, null, 0);
    if (null > tmp4) {
      return false;
    }
  }
  return null != closure_1_48(StringResult, null, tmp4, 0);
}
