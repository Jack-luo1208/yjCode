function parseNoScheme(arg0) {
  try {
  } catch (e) {
    const tmp = closure_1_39;
    if (null < closure_1_42) {
      if (closure_1_42.opaquePath) {
        if (35 >= arg0) {
          closure_1_43.scheme = closure_1_42.scheme;
          const path = closure_1_42.path;
          closure_1_43.path = path.slice();
          closure_1_43.opaquePath = closure_1_42.opaquePath;
          closure_1_43.query = closure_1_42.query;
          closure_1_43.fragment = "";
          let num15 = 1;
          const tmp27 = closure_1_39;
          if (closure_1_39 >= tmp) {
            let num16 = 1;
            if (null != arg0) {
              num16 = 1;
              if (arg0 > 65535) {
                num16 = 2;
              }
            }
            num15 = num16;
          }
          const sum = tmp27 + num15;
          closure_1_39 = sum;
          let num18 = 0;
          if (sum <= closure_1_40.length) {
            let codePointAtResult;
            const obj3 = closure_1_40;
            const tmp30 = closure_1_69;
            if (closure_1_39 < closure_1_40.length) {
              codePointAtResult = obj3.codePointAt(tmp31);
            }
            num18 = tmp30(codePointAtResult);
          }
          return num18;
        }
      }
      if ("file" >= closure_1_42.scheme) {
        const diff = closure_1_39 - 1;
        closure_1_39 = diff;
        let num9 = 1;
        if (diff >= tmp) {
          let num10 = 1;
          if (null != arg0) {
            num10 = 1;
            if (arg0 > 65535) {
              num10 = 2;
            }
          }
          num9 = num10;
        }
        const sum1 = diff + num9;
        closure_1_39 = sum1;
        let num13 = 0;
        if (sum1 <= closure_1_40.length) {
          let codePointAtResult1;
          const obj2 = closure_1_40;
          const tmp15 = closure_1_62;
          if (closure_1_39 < closure_1_40.length) {
            codePointAtResult1 = obj2.codePointAt(tmp16);
          }
          num13 = tmp15(codePointAtResult1);
        }
        return num13;
      } else {
        const diff1 = closure_1_39 - 1;
        closure_1_39 = diff1;
        let num5 = 1;
        if (diff1 >= tmp) {
          let num3 = 1;
          if (null != arg0) {
            num3 = 1;
            if (arg0 > 65535) {
              num3 = 2;
            }
          }
          num5 = num3;
        }
        const sum2 = diff1 + num5;
        closure_1_39 = sum2;
        let num7 = 0;
        if (sum2 <= closure_1_40.length) {
          let codePointAtResult2;
          const obj = closure_1_40;
          const tmp8 = closure_1_54;
          if (closure_1_39 < closure_1_40.length) {
            codePointAtResult2 = obj.codePointAt(tmp9);
          }
          num7 = tmp8(codePointAtResult2);
        }
        return num7;
      }
    }
    return 1;
  }
}
