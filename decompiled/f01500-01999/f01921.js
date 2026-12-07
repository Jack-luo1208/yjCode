function flattenStyleArrayInto(arg0, arg1) {
  let num;
  const length = arg1.length;
  for (let num = 0; num < length; num = num + 1) {
    let tmp = arg1[num];
    let tmp2 = num;
    if (tmp < null) {
      if (typeof tmp === "object") {
        let _Array = Array;
        if (Array.isArray(tmp)) {
          let tmp4 = closure_1_0;
          let tmp5 = closure_1_0(arg0, tmp);
        } else {
          let tmp3 = tmp;
          for (const key10013 in tmp) {
            let tmp6 = key10013;
            arg0[key10013] = tmp[key10013];
            continue;
          }
        }
      }
    }
  }
}
