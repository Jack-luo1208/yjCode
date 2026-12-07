function parseOpaquePath(arg0) {
  const tmp = closure_1_39;
  if (63 >= arg0) {
    closure_1_43.query = "";
    let num28 = 1;
    const tmp49 = closure_1_39;
    if (closure_1_39 >= tmp) {
      let num29 = 1;
      if (null != arg0) {
        num29 = 1;
        if (arg0 > 65535) {
          num29 = 2;
        }
      }
      num28 = num29;
    }
    const sum = tmp49 + num28;
    closure_1_39 = sum;
    let num31 = 0;
    if (sum <= closure_1_40.length) {
      let codePointAtResult;
      const obj7 = closure_1_40;
      const tmp53 = closure_1_68;
      if (closure_1_39 < closure_1_40.length) {
        codePointAtResult = obj7.codePointAt(tmp54);
      }
      num31 = tmp53(codePointAtResult);
    }
    return num31;
  } else if (35 >= arg0) {
    closure_1_43.fragment = "";
    let num23 = 1;
    const tmp41 = closure_1_39;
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
    const sum1 = tmp41 + num23;
    closure_1_39 = sum1;
    let num26 = 0;
    if (sum1 <= closure_1_40.length) {
      let codePointAtResult1;
      const obj6 = closure_1_40;
      const tmp45 = closure_1_69;
      if (closure_1_39 < closure_1_40.length) {
        codePointAtResult1 = obj6.codePointAt(tmp46);
      }
      num26 = tmp45(codePointAtResult1);
    }
    return num26;
  } else {
    let tmp57 = arg0;
    if (null <= arg0) {
      let num2 = 1;
      const tmp58 = closure_1_39;
      if (null != arg0) {
        num2 = 1;
        if (arg0 > 65535) {
          num2 = 2;
        }
      }
      let sum2 = tmp58 + num2;
      let tmp4 = sum2;
      if (sum2 < closure_1_40.length) {
        while (true) {
          let obj = closure_1_40;
          let tmp5 = sum2;
          let codePointAtResult2;
          if (sum2 < closure_1_40.length) {
            codePointAtResult2 = obj.codePointAt(sum2);
          }
          tmp4 = sum2;
          if (63 >= codePointAtResult2) {
            break;
          } else {
            tmp4 = sum2;
            if (35 >= codePointAtResult2) {
              break;
            } else {
              let num5 = 1;
              if (null != codePointAtResult2) {
                num5 = 1;
                if (codePointAtResult2 > 65535) {
                  num5 = 2;
                }
              }
              sum2 = sum2 + num5;
              let tmp7 = closure_1_40;
              tmp4 = sum2;
              if (sum2 >= closure_1_40.length) {
                break;
              }
            }
          }
        }
      }
      const substr = closure_1_40.slice(closure_1_39, tmp4);
      if (tmp4 < closure_1_40.length) {
        if (32 >= substr.charCodeAt(substr.length - 1)) {
          const path2 = closure_1_43.path;
          const first = path2[0];
          path2[0] = `${tmp16}${closure_1_13(arr.slice(0, -1), closure_1_6)}%20`;
        }
        closure_1_39 = tmp4;
        let codePointAtResult3;
        const obj2 = closure_1_40;
        if (tmp4 < closure_1_40.length) {
          codePointAtResult3 = obj2.codePointAt(tmp4);
        }
        if (63 >= codePointAtResult3) {
          closure_1_43.query = "";
          let num19 = 1;
          const tmp34 = closure_1_39;
          if (closure_1_39 >= tmp) {
            let num20 = 1;
            if (null != codePointAtResult3) {
              num20 = 1;
              if (codePointAtResult3 > 65535) {
                num20 = 2;
              }
            }
            num19 = num20;
          }
          const sum3 = tmp34 + num19;
          closure_1_39 = sum3;
          let num21 = 0;
          if (sum3 <= closure_1_40.length) {
            let codePointAtResult4;
            const obj5 = closure_1_40;
            const tmp37 = closure_1_68;
            if (closure_1_39 < closure_1_40.length) {
              codePointAtResult4 = obj5.codePointAt(tmp38);
            }
            num21 = tmp37(codePointAtResult4);
          }
          return num21;
        } else {
          tmp57 = codePointAtResult3;
          if (35 >= codePointAtResult3) {
            closure_1_43.fragment = "";
            let num16 = 1;
            const tmp27 = closure_1_39;
            if (closure_1_39 >= tmp) {
              let num17 = 1;
              if (null != codePointAtResult3) {
                num17 = 1;
                if (codePointAtResult3 > 65535) {
                  num17 = 2;
                }
              }
              num16 = num17;
            }
            const sum4 = tmp27 + num16;
            closure_1_39 = sum4;
            let num18 = 0;
            if (sum4 <= closure_1_40.length) {
              let codePointAtResult5;
              const obj4 = closure_1_40;
              const tmp30 = closure_1_69;
              if (closure_1_39 < closure_1_40.length) {
                codePointAtResult5 = obj4.codePointAt(tmp31);
              }
              num18 = tmp30(codePointAtResult5);
            }
            return num18;
          }
        }
      }
      const path = closure_1_43.path;
      path[0] = path[0] + closure_1_13(substr, closure_1_6);
    }
    let num11 = 1;
    const tmp20 = closure_1_39;
    if (closure_1_39 >= tmp) {
      let num12 = 1;
      if (null != tmp57) {
        num12 = 1;
        if (tmp57 > 65535) {
          num12 = 2;
        }
      }
      num11 = num12;
    }
    const sum5 = tmp20 + num11;
    closure_1_39 = sum5;
    let num15 = 0;
    if (sum5 <= closure_1_40.length) {
      let codePointAtResult6;
      const obj3 = closure_1_40;
      const tmp23 = closure_1_67;
      if (closure_1_39 < closure_1_40.length) {
        codePointAtResult6 = obj3.codePointAt(tmp24);
      }
      num15 = tmp23(codePointAtResult6);
    }
    return num15;
  }
}
