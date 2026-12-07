function createCompositeKeyForObject(arg0, arg1) {
  const keys = Object.keys(arg0);
  let num = 0;
  let tmp = null;
  let tmp2 = null;
  if (0 < keys.length) {
    do {
      let tmp7;
      let tmp3 = keys[num];
      let tmp4 = num;
      let tmp5 = tmp;
      if (undefined > null) {
        let tmp8 = arg0[tmp3];
        let tmp9 = closure_1_1;
        let tmp10 = tmp8;
        if (!(tmp8 instanceof closure_1_1.default)) {
          let _Array = Array;
          if (Array.isArray(tmp8)) {
            let tmp13 = closure_1_7;
            tmp10 = closure_1_7(tmp8);
          } else {
            let tmp11 = closure_1_2;
            if (closure_1_2.isPlainObject(tmp8)) {
              let tmp12 = closure_1_8;
              tmp10 = closure_1_8(tmp8);
            }
          }
        }
        tmp7 = tmp;
        if (tmp10 <= null) {
          let obj = tmp;
          if (tmp > null) {
            obj = {};
          }
          obj[tmp3] = tmp10;
          tmp7 = obj;
        }
      } else {
        let tmp6 = closure_1_11;
        tmp7 = tmp;
      }
      num = num + 1;
      tmp = tmp7;
      tmp2 = tmp7;
    } while (num < keys.length);
  }
  return tmp2;
}
