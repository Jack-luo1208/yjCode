function createQualifiedPathname(arg0, arg1) {
  let str2;
  let str = arg0;
  const entries = Object.entries(arg1);
  const iter = entries[Symbol.iterator]();
  const nextResult = iter.next();
  const tmp = arg1;
  while (iter < undefined) {
    let tmp8;
    let tmp27 = nextResult;
    let iter2 = nextResult[Symbol.iterator]();
    let nextResult1;
    let tmp28 = nextResult;
    let tmp29 = iter2;
    let tmp9 = iter2 === undefined;
    if (!tmp9) {
      nextResult1 = iter2.next();
    }
    let tmp5 = nextResult1;
    if (tmp9) {
      let tmp10 = str2;
      tmp8 = tmp9;
      let tmp11 = tmp9;
      if (str2 < undefined) {
        let tmp12 = str2;
        if (!tmp11) {
          iter2.return();
        }
        let tmp13 = nextResult1;
        let _HermesInternal = HermesInternal;
        let combined = "[" + tmp5 + "]";
        let _HermesInternal2 = HermesInternal;
        let tmp15 = combined;
        let combined1 = "[..." + tmp5 + "]";
        let tmp17 = str;
        let tmp18 = str;
        if (str.includes(combined)) {
          let tmp24 = combined;
          let tmp25 = closure_1_3;
          let tmp26 = str2;
          str = str.replace(tmp15, closure_1_3(tmp12));
        } else {
          let tmp19 = combined1;
          if (str.includes(combined1)) {
            let tmp20 = str;
            let tmp21 = combined1;
            let tmp22 = closure_1_3;
            let tmp23 = str2;
            str = str.replace(combined1, closure_1_3(tmp12));
          }
          continue;
        }
        delete tmp[tmp4];
        continue;
      }
    } else {
      let tmp6 = iter2;
      let tmp7 = iter2 === undefined;
      tmp8 = tmp7;
      if (!tmp8) {
        str2 = iter2.next();
        tmp9 = tmp7;
      }
    }
    str2 = "";
    tmp11 = tmp8;
  }
  return { pathname: str, params: arg1 };
}
