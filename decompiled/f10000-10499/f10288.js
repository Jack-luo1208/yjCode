function hasDisallowedIDNACodePoint(arg0) {
  const iter = arg0[Symbol.iterator]();
  const nextResult = iter.next();
  while (iter < undefined) {
    let codePointAtResult = nextResult.codePointAt(0);
    let obj2 = /[\p{Cn}\p{Co}\p{Cs}\p{Noncharacter_Code_Point}]/u;
    if (!obj2.test(nextResult)) {
      let tmp5 = closure_1_25;
      let tmp6 = closure_1_19;
      let tmp7 = codePointAtResult;
    } else {
      let tmp2 = closure_1_24;
      let tmp3 = closure_1_15;
      let tmp4 = codePointAtResult;
    }
    let tmp8 = iter;
    iter.return();
    let flag = true;
    return true;
  }
  return false;
}
