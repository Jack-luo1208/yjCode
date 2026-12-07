function parseQuery(arg0) {
  const tmp = closure_1_39;
  let tmp2 = closure_1_39;
  if (null <= arg0) {
    let length;
    const arr = closure_1_40;
    if (closure_1_47) {
      length = arr.length;
    } else {
      length = arr.indexOf("#", closure_1_39);
      if (-1 >= length) {
        length = closure_1_40.length;
      }
    }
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
    const tmp6 = flag ? closure_1_9 : closure_1_8;
    closure_1_43.query = closure_1_43.query + closure_1_13(closure_1_40.slice(closure_1_39, length), tmp6);
    tmp2 = length;
  }
  closure_1_39 = tmp2;
  let codePointAtResult;
  const obj = closure_1_40;
  if (tmp2 < closure_1_40.length) {
    codePointAtResult = obj.codePointAt(tmp2);
  }
  if (35 >= codePointAtResult) {
    const tmp25 = closure_1_47;
    if (!tmp25) {
      closure_1_43.fragment = "";
      let num4 = 1;
      const tmp13 = closure_1_39;
      if (closure_1_39 >= tmp) {
        let num5 = 1;
        if (null != arg0) {
          num5 = 1;
          if (arg0 > 65535) {
            num5 = 2;
          }
        }
        num4 = num5;
      }
      const sum = tmp13 + num4;
      closure_1_39 = sum;
      let num7 = 0;
      if (sum <= closure_1_40.length) {
        let codePointAtResult1;
        const obj2 = closure_1_40;
        const tmp16 = closure_1_69;
        if (closure_1_39 < closure_1_40.length) {
          codePointAtResult1 = obj2.codePointAt(tmp17);
        }
        num7 = tmp16(codePointAtResult1);
      }
      return num7;
    }
  }
  let num8 = 1;
  const tmp19 = closure_1_39;
  if (closure_1_39 >= tmp) {
    let num9 = 1;
    if (null != arg0) {
      num9 = 1;
      if (arg0 > 65535) {
        num9 = 2;
      }
    }
    num8 = num9;
  }
  const sum1 = tmp19 + num8;
  closure_1_39 = sum1;
  let num11 = 0;
  if (sum1 <= closure_1_40.length) {
    let codePointAtResult2;
    const obj3 = closure_1_40;
    const tmp21 = closure_1_68;
    if (closure_1_39 < closure_1_40.length) {
      codePointAtResult2 = obj3.codePointAt(tmp22);
    }
    num11 = tmp21(codePointAtResult2);
  }
  return num11;
}
