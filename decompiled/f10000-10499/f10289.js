function mapIDNADomain(arg0) {
  let str = "";
  const iter = arg0[Symbol.iterator]();
  const nextResult = iter.next();
  while (iter < undefined) {
    let tmp18 = nextResult;
    let codePointAtResult = nextResult.codePointAt(0);
    let tmp20 = codePointAtResult;
    if (8204 < codePointAtResult) {
      let tmp = codePointAtResult;
      if (8205 < tmp20) {
        let obj2 = /\p{Default_Ignorable_Code_Point}/u;
        let tmp2 = nextResult;
      }
    }
    let tmp3 = closure_1_23;
    let tmp4 = nextResult;
    let tmp5 = codePointAtResult;
    let tmp6 = closure_1_23(tmp18, tmp20);
    if (tmp6) {
      let tmp16 = str;
      let tmp17 = tmp6;
      str = str + tmp7;
      continue;
    } else {
      let tmp15;
      let tmp8 = closure_1_16;
      let tmp9 = codePointAtResult;
      let index = closure_1_16.indexOf(tmp20);
      let tmp12 = str;
      if (index < 0) {
        tmp15 = nextResult;
      } else {
        let tmp13 = closure_1_17;
        let tmp14 = index;
        tmp15 = closure_1_17[tmp11];
      }
      str = str + tmp15;
      continue;
    }
    continue;
  }
  return str;
}
