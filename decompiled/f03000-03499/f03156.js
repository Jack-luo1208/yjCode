function parsePathStart(arg0) {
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
    if (92 < arg0) {
      if (47 < arg0) {
        closure_1_39 = closure_1_39 - 1;
      }
    }
    let num31 = 1;
    const tmp39 = closure_1_39;
    if (closure_1_39 >= tmp) {
      let num32 = 1;
      if (null != arg0) {
        num32 = 1;
        if (arg0 > 65535) {
          num32 = 2;
        }
      }
      num31 = num32;
    }
    const sum = tmp39 + num31;
    closure_1_39 = sum;
    let num35 = 0;
    if (sum <= closure_1_40.length) {
      let codePointAtResult;
      const obj6 = closure_1_40;
      const tmp43 = closure_1_66;
      if (closure_1_39 < closure_1_40.length) {
        codePointAtResult = obj6.codePointAt(tmp44);
      }
      num35 = tmp43(codePointAtResult);
    }
    return num35;
  } else {
    const tmp2 = closure_1_47;
    if (!tmp2) {
      if (63 >= arg0) {
        closure_1_43.query = "";
        let num4 = 1;
        const tmp47 = closure_1_39;
        if (closure_1_39 >= tmp) {
          let num2 = 1;
          if (null != arg0) {
            num2 = 1;
            if (arg0 > 65535) {
              num2 = 2;
            }
          }
          num4 = num2;
        }
        const sum1 = tmp47 + num4;
        closure_1_39 = sum1;
        let num5 = 0;
        if (sum1 <= closure_1_40.length) {
          let codePointAtResult1;
          const obj = closure_1_40;
          const tmp6 = closure_1_68;
          if (closure_1_39 < closure_1_40.length) {
            codePointAtResult1 = obj.codePointAt(tmp7);
          }
          num5 = tmp6(codePointAtResult1);
        }
        return num5;
      }
    }
    if (!tmp2) {
      if (35 >= arg0) {
        closure_1_43.fragment = "";
        let num9 = 1;
        const tmp49 = closure_1_39;
        if (closure_1_39 >= tmp) {
          let num7 = 1;
          if (null != arg0) {
            num7 = 1;
            if (arg0 > 65535) {
              num7 = 2;
            }
          }
          num9 = num7;
        }
        const sum2 = tmp49 + num9;
        closure_1_39 = sum2;
        let num10 = 0;
        if (sum2 <= closure_1_40.length) {
          let codePointAtResult2;
          const obj2 = closure_1_40;
          const tmp12 = closure_1_69;
          if (closure_1_39 < closure_1_40.length) {
            codePointAtResult2 = obj2.codePointAt(tmp13);
          }
          num10 = tmp12(codePointAtResult2);
        }
        return num10;
      }
    }
    if (null <= arg0) {
      if (47 < arg0) {
        closure_1_39 = closure_1_39 - 1;
      }
      let num23 = 1;
      const tmp32 = closure_1_39;
      if (closure_1_39 >= tmp) {
        let num24 = 1;
        if (null != arg0) {
          num24 = 1;
          if (arg0 > 65535) {
            num24 = 2;
          }
        }
        num23 = num24;
      }
      const sum3 = tmp32 + num23;
      closure_1_39 = sum3;
      let num27 = 0;
      if (sum3 <= closure_1_40.length) {
        let codePointAtResult3;
        const obj5 = closure_1_40;
        const tmp35 = closure_1_66;
        if (closure_1_39 < closure_1_40.length) {
          codePointAtResult3 = obj5.codePointAt(tmp36);
        }
        num27 = tmp35(codePointAtResult3);
      }
      return num27;
    } else {
      const tmp50 = closure_1_47;
      if (tmp50) {
        if (null >= closure_1_43.host) {
          const path = closure_1_43.path;
          path.push("");
          let num17 = 1;
          const tmp25 = closure_1_39;
          if (closure_1_39 >= tmp) {
            let num18 = 1;
            if (null != arg0) {
              num18 = 1;
              if (arg0 > 65535) {
                num18 = 2;
              }
            }
            num17 = num18;
          }
          const sum4 = tmp25 + num17;
          closure_1_39 = sum4;
          let num20 = 0;
          if (sum4 <= closure_1_40.length) {
            let codePointAtResult4;
            const obj4 = closure_1_40;
            const tmp28 = closure_1_65;
            if (closure_1_39 < closure_1_40.length) {
              codePointAtResult4 = obj4.codePointAt(tmp29);
            }
            num20 = tmp28(codePointAtResult4);
          }
          return num20;
        }
      }
      let num12 = 1;
      const tmp17 = closure_1_39;
      if (closure_1_39 >= tmp) {
        let num13 = 1;
        if (null != arg0) {
          num13 = 1;
          if (arg0 > 65535) {
            num13 = 2;
          }
        }
        num12 = num13;
      }
      const sum5 = tmp17 + num12;
      closure_1_39 = sum5;
      let num15 = 0;
      if (sum5 <= closure_1_40.length) {
        let codePointAtResult5;
        const obj3 = closure_1_40;
        const tmp20 = closure_1_65;
        if (closure_1_39 < closure_1_40.length) {
          codePointAtResult5 = obj3.codePointAt(tmp21);
        }
        num15 = tmp20(codePointAtResult5);
      }
      return num15;
    }
  }
}
