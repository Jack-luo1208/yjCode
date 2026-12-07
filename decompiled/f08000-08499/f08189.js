function f8189(arg0) {
  const obj = {};
  for (const key10006 in arg0) {
    let tmp5 = key10006;
    let arr = arg0[key10006];
    let tmp6 = closure_2_1;
    if (arr instanceof closure_2_1.default) {
      let tmp4 = closure_1_0;
      obj[key10006] = closure_1_0(arr);
      continue;
    } else {
      let _Array = Array;
      if (Array.isArray(arr)) {
        obj[key10006] = arr.map(() => { /* body not rendered: F10337 */ });
        continue;
      } else {
        if (typeof arr === "object") {
          let obj1 = {};
          let tmp = arr;
          for (const key10013 in arr) {
            let tmp7 = key10013;
            let tmp8 = arr[key10013];
            let tmp9 = closure_2_1;
            let tmp3 = tmp8;
            if (tmp8 instanceof closure_2_1.default) {
              let tmp2 = closure_1_0;
              tmp3 = closure_1_0(tmp8);
            }
            obj1[key10013] = tmp3;
            continue;
          }
          obj[key10006] = obj1;
          continue;
        } else {
          obj[key10006] = arr;
          continue;
        }
        continue;
      }
      continue;
    }
    continue;
  }
  return obj;
}
