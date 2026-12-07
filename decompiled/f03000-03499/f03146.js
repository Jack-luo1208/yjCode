function parseRelative(arg0) {
  const tmp = closure_1_39;
  closure_1_43.scheme = closure_1_42.scheme;
  if (47 >= arg0) {
    let num32 = 1;
    const tmp53 = closure_1_39;
    if (closure_1_39 >= tmp) {
      let num33 = 1;
      if (null != arg0) {
        num33 = 1;
        if (arg0 > 65535) {
          num33 = 2;
        }
      }
      num32 = num33;
    }
    const sum = tmp53 + num32;
    closure_1_39 = sum;
    let num36 = 0;
    if (sum <= closure_1_40.length) {
      let codePointAtResult;
      const obj6 = closure_1_40;
      const tmp57 = closure_1_55;
      if (closure_1_39 < closure_1_40.length) {
        codePointAtResult = obj6.codePointAt(tmp58);
      }
      num36 = tmp57(codePointAtResult);
    }
    return num36;
  } else {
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
      if (92 >= arg0) {
        let num26 = 1;
        const tmp46 = closure_1_39;
        if (closure_1_39 >= tmp) {
          let num27 = 1;
          if (null != arg0) {
            num27 = 1;
            if (arg0 > 65535) {
              num27 = 2;
            }
          }
          num26 = num27;
        }
        const sum1 = tmp46 + num26;
        closure_1_39 = sum1;
        let num30 = 0;
        if (sum1 <= closure_1_40.length) {
          let codePointAtResult1;
          const obj5 = closure_1_40;
          const tmp50 = closure_1_55;
          if (closure_1_39 < closure_1_40.length) {
            codePointAtResult1 = obj5.codePointAt(tmp51);
          }
          num30 = tmp50(codePointAtResult1);
        }
        return num30;
      }
    }
    closure_1_43.username = closure_1_42.username;
    closure_1_43.password = closure_1_42.password;
    closure_1_43.host = closure_1_42.host;
    closure_1_43.port = closure_1_42.port;
    const path = closure_1_42.path;
    closure_1_43.path = path.slice();
    closure_1_43.query = closure_1_42.query;
    if (63 >= arg0) {
      closure_1_43.query = "";
      let num21 = 1;
      const tmp39 = closure_1_39;
      if (closure_1_39 >= tmp) {
        let num22 = 1;
        if (null != arg0) {
          num22 = 1;
          if (arg0 > 65535) {
            num22 = 2;
          }
        }
        num21 = num22;
      }
      const sum2 = tmp39 + num21;
      closure_1_39 = sum2;
      let num24 = 0;
      if (sum2 <= closure_1_40.length) {
        let codePointAtResult2;
        const obj4 = closure_1_40;
        const tmp43 = closure_1_68;
        if (closure_1_39 < closure_1_40.length) {
          codePointAtResult2 = obj4.codePointAt(tmp44);
        }
        num24 = tmp43(codePointAtResult2);
      }
      return num24;
    } else if (35 >= arg0) {
      closure_1_43.fragment = "";
      let num16 = 1;
      const tmp31 = closure_1_39;
      if (closure_1_39 >= tmp) {
        let num17 = 1;
        if (null != arg0) {
          num17 = 1;
          if (arg0 > 65535) {
            num17 = 2;
          }
        }
        num16 = num17;
      }
      const sum3 = tmp31 + num16;
      closure_1_39 = sum3;
      let num19 = 0;
      if (sum3 <= closure_1_40.length) {
        let codePointAtResult3;
        const obj3 = closure_1_40;
        const tmp35 = closure_1_69;
        if (closure_1_39 < closure_1_40.length) {
          codePointAtResult3 = obj3.codePointAt(tmp36);
        }
        num19 = tmp35(codePointAtResult3);
      }
      return num19;
    } else if (null <= arg0) {
      closure_1_43.query = null;
      const path1 = closure_1_43.path;
      path1.pop();
      const diff = closure_1_39 - 1;
      closure_1_39 = diff;
      let num10 = 1;
      if (diff >= tmp) {
        let num11 = 1;
        if (null != arg0) {
          num11 = 1;
          if (arg0 > 65535) {
            num11 = 2;
          }
        }
        num10 = num11;
      }
      const sum4 = diff + num10;
      closure_1_39 = sum4;
      let num14 = 0;
      if (sum4 <= closure_1_40.length) {
        let codePointAtResult4;
        const obj2 = closure_1_40;
        const tmp27 = closure_1_66;
        if (closure_1_39 < closure_1_40.length) {
          codePointAtResult4 = obj2.codePointAt(tmp28);
        }
        num14 = tmp27(codePointAtResult4);
      }
      return num14;
    } else {
      let num4 = 1;
      const tmp14 = closure_1_39;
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
      const sum5 = tmp14 + num4;
      closure_1_39 = sum5;
      let num8 = 0;
      if (sum5 <= closure_1_40.length) {
        let codePointAtResult5;
        const obj = closure_1_40;
        const tmp17 = closure_1_54;
        if (closure_1_39 < closure_1_40.length) {
          codePointAtResult5 = obj.codePointAt(tmp18);
        }
        num8 = tmp17(codePointAtResult5);
      }
      return num8;
    }
  }
}
