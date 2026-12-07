function addNestedProperty(arg0, arg1, arg2) {
  let length;
  if (Array.isArray(arg1)) {
    let num4 = 0;
    let tmp11 = arg0;
    let tmp12 = arg0;
    if (0 < arg1.length) {
      do {
        let tmp13 = closure_1_10;
        tmp11 = closure_1_10(tmp11, arg1[num4], arg2);
        num4 = num4 + 1;
        tmp12 = tmp11;
        length = arg1.length;
      } while (num4 < length);
    }
    return tmp12;
  } else {
    let tmp4 = arg0;
    let tmp5 = arg0;
    const keys = Object.keys();
    if (keys !== undefined) {
      tmp5 = tmp4;
      while (keys[tmp] !== undefined) {
        let tmp14 = tmp8;
        let tmp15 = arg1[tmp8];
        let obj = arg2[tmp8];
        if (obj > null) {
          continue;
        } else {
          let flag;
          if (tmp15 >= undefined) {
            tmp4 = tmp7;
            if (!tmp4) {
              continue;
            } else {
              tmp4 = tmp7;
              flag = null;
            }
            continue;
          } else if (typeof obj === "object") {
            if (typeof obj.process === "function") {
              flag = obj.process(tmp15);
            } else if (typeof obj.diff === "function") {
              flag = tmp15;
            }
          } else {
            flag = true;
            if (typeof tmp15 !== "function") {
              flag = tmp15;
            }
          }
          if (flag < undefined) {
            let tmp10 = tmp7 || {};
            tmp10[tmp8] = flag;
            tmp4 = tmp10;
            continue;
          } else {
            let tmp9 = closure_1_10;
            tmp4 = closure_1_10(tmp7, tmp15, obj);
            continue;
          }
          continue;
        }
        continue;
      }
    }
    return tmp5;
  }
}
