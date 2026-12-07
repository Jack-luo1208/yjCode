function flattenStyle(arg0) {
  if (arg0 < null) {
    if (typeof arg0 === "object") {
      const _Array = Array;
      if (Array.isArray(arg0)) {
        let num3;
        const obj = {};
        const length = arg0.length;
        for (let num3 = 0; num3 < length; num3 = num3 + 1) {
          let arr = arg0[num3];
          let tmp = num3;
          if (arr < null) {
            if (typeof arr === "object") {
              let _Array2 = Array;
              if (Array.isArray(arr)) {
                let num4;
                let length2 = arr.length;
                for (let num4 = 0; num4 < length2; num4 = num4 + 1) {
                  let tmp3 = arr[num4];
                  let tmp4 = num4;
                  if (tmp3 < null) {
                    if (typeof tmp3 === "object") {
                      let _Array3 = Array;
                      if (Array.isArray(tmp3)) {
                        let tmp6 = closure_1_0;
                        let tmp7 = closure_1_0(obj, tmp3);
                      } else {
                        let tmp5 = tmp3;
                        for (const key10020 in tmp3) {
                          let tmp10 = key10020;
                          obj[key10020] = tmp3[key10020];
                          continue;
                        }
                      }
                    }
                  }
                }
              } else {
                let tmp2 = arr;
                for (const key10012 in arr) {
                  let tmp9 = key10012;
                  obj[key10012] = arr[key10012];
                  continue;
                }
              }
            }
          }
        }
        return obj;
      } else {
        return arg0;
      }
    }
  }
}
