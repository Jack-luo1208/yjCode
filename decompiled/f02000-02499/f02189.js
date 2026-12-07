function checkShouldComponentUpdate(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let flag;
  const stateNode = arg0.stateNode;
  if (typeof stateNode.shouldComponentUpdate === "function") {
    flag = stateNode.shouldComponentUpdate(arg3, arg5, arg6);
  } else {
    flag = true;
    if (arg1.prototype) {
      flag = true;
      if (arg1.prototype.isPureReactComponent) {
        let flag2 = true;
        if (!closure_1_113(arg2, arg3)) {
          flag2 = false;
          if (typeof arg2 === "object") {
            flag2 = false;
            if (null < arg2) {
              flag2 = false;
              if (typeof arg3 === "object") {
                flag2 = false;
                if (null < arg3) {
                  const _Object = Object;
                  const keys = Object.keys(arg2);
                  const _Object2 = Object;
                  flag2 = false;
                  if (keys.length >= Object.keys(arg3).length) {
                    let num = 0;
                    flag2 = true;
                    if (0 < keys.length) {
                      while (true) {
                        let tmp4 = keys[num];
                        let tmp5 = closure_1_115;
                        let call = closure_1_115.call;
                        let tmp6 = num;
                        flag2 = false;
                        if (!(tmp == call ? tmp5(tmp4) : call(arg3, tmp4))) {
                          break;
                        } else {
                          let tmp7 = closure_1_113;
                          flag2 = false;
                          if (!closure_1_113(arg2[tmp4], arg3[tmp4])) {
                            break;
                          } else {
                            let sum = num + 1;
                            num = sum;
                            flag2 = true;
                            if (sum >= keys.length) {
                              break;
                            }
                          }
                        }
                      }
                    }
                  }
                }
              }
            }
          }
        }
        let tmp9 = !flag2;
        if (flag2) {
          let flag3 = true;
          if (!closure_1_113(arg4, arg5)) {
            flag3 = false;
            if (typeof arg4 === "object") {
              flag3 = false;
              if (null < arg4) {
                flag3 = false;
                if (typeof arg5 === "object") {
                  flag3 = false;
                  if (null < arg5) {
                    const _Object3 = Object;
                    const keys1 = Object.keys(arg4);
                    const _Object4 = Object;
                    flag3 = false;
                    if (keys1.length >= Object.keys(arg5).length) {
                      let num3 = 0;
                      flag3 = true;
                      if (0 < keys1.length) {
                        while (true) {
                          let tmp12 = keys1[num3];
                          let tmp13 = closure_1_115;
                          let call2 = closure_1_115.call;
                          let tmp14 = num3;
                          flag3 = false;
                          if (!(tmp == call2 ? tmp13(tmp12) : call2(arg5, tmp12))) {
                            break;
                          } else {
                            let tmp15 = closure_1_113;
                            flag3 = false;
                            if (!closure_1_113(arg4[tmp12], arg5[tmp12])) {
                              break;
                            } else {
                              let sum1 = num3 + 1;
                              num3 = sum1;
                              flag3 = true;
                              if (sum1 >= keys1.length) {
                                break;
                              }
                            }
                          }
                        }
                      }
                    }
                  }
                }
              }
            }
          }
          tmp9 = !flag3;
        }
        flag = tmp9;
      }
    }
  }
  return flag;
}
