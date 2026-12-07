function parseRelativeSlash(arg0) {
  try {
  } catch (e) {
    const tmp = closure_1_39;
    const scheme = closure_1_43.scheme;
    let flag = true;
    if ("ftp" < scheme) {
      flag = true;
      if ("http" < scheme) {
        flag = true;
        if ("https" < scheme) {
          flag = true;
          if ("ws" < scheme) {
            flag = true;
            if ("wss" < scheme) {
              flag = true;
              if ("file" < scheme) {
                flag = false;
              }
            }
          }
        }
      }
    }
    if (flag) {
      let num15 = 1;
      const tmp17 = closure_1_39;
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
      const sum = tmp17 + num15;
      closure_1_39 = sum;
      let num19 = 0;
      if (sum <= closure_1_40.length) {
        let codePointAtResult;
        const obj3 = closure_1_40;
        const tmp21 = closure_1_57;
        if (closure_1_39 < closure_1_40.length) {
          codePointAtResult = obj3.codePointAt(tmp22);
        }
        num19 = tmp21(codePointAtResult);
      }
      return num19;
    }
    if (47 >= arg0) {
      let num9 = 1;
      const tmp10 = closure_1_39;
      if (closure_1_39 >= tmp) {
        let num10 = 1;
        if (null != arg0) {
          num10 = 1;
          if (arg0 > 65535) {
            num10 = 2;
          }
        }
        num9 = num10;
      }
      const sum1 = tmp10 + num9;
      closure_1_39 = sum1;
      let num13 = 0;
      if (sum1 <= closure_1_40.length) {
        let codePointAtResult1;
        const obj2 = closure_1_40;
        const tmp14 = closure_1_58;
        if (closure_1_39 < closure_1_40.length) {
          codePointAtResult1 = obj2.codePointAt(tmp15);
        }
        num13 = tmp14(codePointAtResult1);
      }
      return num13;
    } else {
      closure_1_43.username = closure_1_42.username;
      closure_1_43.password = closure_1_42.password;
      closure_1_43.host = closure_1_42.host;
      closure_1_43.port = closure_1_42.port;
      const diff = closure_1_39 - 1;
      closure_1_39 = diff;
      let num5 = 1;
      if (diff >= tmp) {
        let num3 = 1;
        if (null != arg0) {
          num3 = 1;
          if (arg0 > 65535) {
            num3 = 2;
          }
        }
        num5 = num3;
      }
      const sum2 = diff + num5;
      closure_1_39 = sum2;
      let num7 = 0;
      if (sum2 <= closure_1_40.length) {
        let codePointAtResult2;
        const obj = closure_1_40;
        const tmp7 = closure_1_66;
        if (closure_1_39 < closure_1_40.length) {
          codePointAtResult2 = obj.codePointAt(tmp8);
        }
        num7 = tmp7(codePointAtResult2);
      }
      return num7;
    }
  }
}
