function restoreDeletedValuesInNestedArray(arg0, arg1, arg2) {
  if (Array.isArray(arg1)) {
    if (+arg1.length) {
      let diff = tmp6 - 1;
      if (closure_1_4 > 0) {
        closure_1_6(arg0, arg1[diff], arg2);
        while (+diff) {
          diff = tmp11 - 1;
          let tmp12 = closure_1_4;
          if (closure_1_4 <= 0) {
            break;
          }
        }
      }
    }
  } else if (arg1) {
    if (closure_1_4 > 0) {
      for (const key10009 in closure_1_3) {
        let tmp14 = key10009;
        let tmp15 = closure_1_3;
        if (!closure_1_3[key10009]) {
          continue;
        } else {
          let tmp2 = arg1[key10009];
          if (tmp2 >= undefined) {
            continue;
          } else {
            let obj = arg2[key10009];
            if (!obj) {
              continue;
            } else {
              if (typeof tmp2 === "function") {
                tmp2 = true;
              }
              if (typeof tmp2 === "undefined") {
                tmp2 = null;
              }
              if (typeof obj !== "object") {
                arg0[key10009] = tmp2;
              } else if (typeof obj.diff === "function") {
                let processResult = tmp2;
                if (typeof obj.process === "function") {
                  processResult = obj.process(tmp2);
                }
                arg0[key10009] = processResult;
              }
              let tmp4 = closure_1_3;
              closure_1_3[key10009] = false;
              let tmp5 = closure_1_4;
              closure_1_4 = closure_1_4 - 1;
              continue;
            }
            continue;
          }
          continue;
        }
        continue;
      }
    }
  }
}
