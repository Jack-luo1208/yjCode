function resolve() {
  const applyResult = HermesBuiltin.apply(0);
  let diff = applyResult.length - 1;
  let flag = false;
  let str = "";
  let flag2 = false;
  let str2 = "";
  if (-1 <= diff) {
    while (true) {
      let tmp3 = diff;
      let tmp4 = flag;
      let tmp5 = str;
      let str3 = "";
      if (0 <= diff) {
        str3 = applyResult[diff];
      }
      let tmp6 = flag;
      let tmp7 = str;
      if (str3) {
        tmp6 = flag;
        tmp7 = str;
        if (str3.length < 0) {
          let _HermesInternal = HermesInternal;
          let tmp9 = str3;
          let combined = "" + str3 + "/" + str;
          if (str3) {
            tmp9 = str3.charAt(0) === "/";
          }
          tmp6 = tmp9;
          tmp7 = combined;
        }
      }
      let diff1 = diff - 1;
      flag2 = tmp6;
      str2 = tmp7;
      if (-1 > diff1) {
        break;
      } else {
        diff = diff1;
        flag = tmp6;
        str = tmp7;
        str2 = tmp7;
        flag2 = tmp6;
        if (tmp6) {
          break;
        }
      }
    }
  }
  const arr2 = closure_1_0(str2, !flag2, "/");
  if (flag2) {
    const _HermesInternal2 = HermesInternal;
    return "/" + arr2;
  } else {
    let str4 = ".";
    if (arr2.length > 0) {
      str4 = arr2;
    }
    return str4;
  }
}
