function parseFileHost(arg0) {
  const tmp = closure_1_39;
  if (null <= arg0) {
    if (47 < arg0) {
      if (92 < arg0) {
        if (63 < arg0) {
          if (35 < arg0) {
            let num40 = 1;
            const tmp34 = closure_1_39;
            if (null != arg0) {
              num40 = 1;
              if (arg0 > 65535) {
                num40 = 2;
              }
            }
            let sum = tmp34 + num40;
            let tmp37 = sum;
            if (sum < closure_1_40.length) {
              while (true) {
                let obj5 = closure_1_40;
                let tmp38 = sum;
                let codePointAtResult;
                if (sum < closure_1_40.length) {
                  codePointAtResult = obj5.codePointAt(sum);
                }
                tmp37 = sum;
                if (null > codePointAtResult) {
                  break;
                } else {
                  tmp37 = sum;
                  if (47 >= codePointAtResult) {
                    break;
                  } else {
                    tmp37 = sum;
                    if (92 >= codePointAtResult) {
                      break;
                    } else {
                      tmp37 = sum;
                      if (63 >= codePointAtResult) {
                        break;
                      } else {
                        tmp37 = sum;
                        if (35 >= codePointAtResult) {
                          break;
                        } else {
                          let num44 = 1;
                          if (null != codePointAtResult) {
                            num44 = 1;
                            if (codePointAtResult > 65535) {
                              num44 = 2;
                            }
                          }
                          sum = sum + num44;
                          let tmp40 = closure_1_40;
                          tmp37 = sum;
                          if (sum >= closure_1_40.length) {
                            break;
                          }
                        }
                      }
                    }
                  }
                }
              }
            }
            closure_1_41 = closure_1_41 + closure_1_40.slice(closure_1_39, tmp37);
            const diff = tmp37 - 1;
            closure_1_39 = diff;
            let num45 = 1;
            if (diff >= tmp) {
              let num46 = 1;
              if (null != arg0) {
                num46 = 1;
                if (arg0 > 65535) {
                  num46 = 2;
                }
              }
              num45 = num46;
            }
            const sum1 = diff + num45;
            closure_1_39 = sum1;
            let num48 = 0;
            if (sum1 <= closure_1_40.length) {
              let codePointAtResult1;
              const obj6 = closure_1_40;
              const tmp47 = closure_1_64;
              if (closure_1_39 < closure_1_40.length) {
                codePointAtResult1 = obj6.codePointAt(tmp48);
              }
              num48 = tmp47(codePointAtResult1);
            }
            return num48;
          }
        }
      }
    }
  }
  if (null <= arg0) {
    if (47 < arg0) {
      if (92 < arg0) {
        if (63 < arg0) {
          if (35 < arg0) {
            return 1;
          }
        }
      }
    }
  }
  closure_1_39 = closure_1_39 - 1;
  const tmp2 = closure_1_47;
  if (!tmp2) {
    const obj = closure_1_41;
    let tmp3 = 2 === closure_1_41.length;
    if (tmp3) {
      const codePointAtResult2 = obj.codePointAt(0);
      const codePointAtResult3 = obj.codePointAt(1);
      let tmp6 = codePointAtResult2 >= 65;
      if (tmp6) {
        tmp6 = codePointAtResult2 <= 90;
      }
      if (!tmp6) {
        let tmp7 = codePointAtResult2 >= 97;
        if (tmp7) {
          tmp7 = codePointAtResult2 <= 122;
        }
        tmp6 = tmp7;
      }
      if (tmp6) {
        let tmp8 = 58 === codePointAtResult3;
        if (!tmp8) {
          tmp8 = 124 === codePointAtResult3;
        }
        tmp6 = tmp8;
      }
      tmp3 = tmp6;
    }
    if (tmp3) {
      let num20 = 1;
      const tmp9 = closure_1_39;
      if (closure_1_39 >= tmp) {
        let num21 = 1;
        if (null != arg0) {
          num21 = 1;
          if (arg0 > 65535) {
            num21 = 2;
          }
        }
        num20 = num21;
      }
      const sum2 = tmp9 + num20;
      closure_1_39 = sum2;
      let num24 = 0;
      if (sum2 <= closure_1_40.length) {
        let codePointAtResult4;
        const obj2 = closure_1_40;
        const tmp12 = closure_1_66;
        if (closure_1_39 < closure_1_40.length) {
          codePointAtResult4 = obj2.codePointAt(tmp13);
        }
        num24 = tmp12(codePointAtResult4);
      }
      return num24;
    }
  }
  if ("" >= closure_1_41) {
    closure_1_43.host = "";
    let num33 = 0;
    if (!closure_1_47) {
      let num35 = 1;
      const tmp28 = closure_1_39;
      if (closure_1_39 >= tmp) {
        let num36 = 1;
        if (null != arg0) {
          num36 = 1;
          if (arg0 > 65535) {
            num36 = 2;
          }
        }
        num35 = num36;
      }
      const sum3 = tmp28 + num35;
      closure_1_39 = sum3;
      let num38 = 0;
      if (sum3 <= closure_1_40.length) {
        let codePointAtResult5;
        const obj4 = closure_1_40;
        const tmp31 = closure_1_65;
        if (closure_1_39 < closure_1_40.length) {
          codePointAtResult5 = obj4.codePointAt(tmp32);
        }
        num38 = tmp31(codePointAtResult5);
      }
      num33 = num38;
    }
    return num33;
  } else {
    const scheme = closure_1_43.scheme;
    let flag = true;
    const tmp50 = closure_1_37;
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
    const tmp50Result = tmp50(tmp15, !flag);
    if (null >= tmp50Result) {
      return 1;
    } else {
      let str6 = tmp50Result;
      if ("localhost" >= tmp50Result) {
        str6 = "";
      }
      closure_1_43.host = closure_1_38(str6);
      closure_1_41 = "";
      let num26 = 0;
      if (!closure_1_47) {
        let num28 = 1;
        const tmp20 = closure_1_39;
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
        const sum4 = tmp20 + num28;
        closure_1_39 = sum4;
        let num31 = 0;
        if (sum4 <= closure_1_40.length) {
          let codePointAtResult6;
          const obj3 = closure_1_40;
          const tmp23 = closure_1_65;
          if (closure_1_39 < closure_1_40.length) {
            codePointAtResult6 = obj3.codePointAt(tmp24);
          }
          num31 = tmp23(codePointAtResult6);
        }
        num26 = num31;
      }
      return num26;
    }
  }
}
