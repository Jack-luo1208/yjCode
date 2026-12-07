function parsePort(arg0) {
  const tmp = closure_1_39;
  if (null <= arg0) {
    if (arg0 >= 48) {
      if (arg0 <= 57) {
        let sum = closure_1_39 + 1;
        let tmp16 = sum;
        if (sum < closure_1_40.length) {
          const charCodeAtResult = closure_1_40.charCodeAt(sum);
          tmp16 = sum;
          while (charCodeAtResult >= 48) {
            tmp16 = sum;
            if (charCodeAtResult > 57) {
              break;
            } else {
              sum = sum + 1;
              let tmp20 = closure_1_40;
              tmp16 = sum;
              if (sum >= closure_1_40.length) {
                break;
              }
            }
          }
        }
        closure_1_41 = closure_1_41 + closure_1_40.slice(closure_1_39, tmp16);
        const diff = tmp16 - 1;
        closure_1_39 = diff;
        let num17 = 1;
        if (diff >= tmp) {
          let num18 = 1;
          if (null != arg0) {
            num18 = 1;
            if (arg0 > 65535) {
              num18 = 2;
            }
          }
          num17 = num18;
        }
        const sum1 = diff + num17;
        closure_1_39 = sum1;
        let num20 = 0;
        if (sum1 <= closure_1_40.length) {
          let codePointAtResult;
          const obj2 = closure_1_40;
          const tmp27 = closure_1_60;
          if (closure_1_39 < closure_1_40.length) {
            codePointAtResult = obj2.codePointAt(tmp28);
          }
          num20 = tmp27(codePointAtResult);
        }
        return num20;
      }
    }
  }
  const tmp2 = closure_1_47;
  if (!tmp2) {
    if (null <= arg0) {
      if (35 < arg0) {
        if (47 < arg0) {
          if (63 < arg0) {
            if (92 >= arg0) {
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
            }
            return 1;
          }
        }
      }
    }
  }
  if ("" < closure_1_41) {
    const _parseInt = parseInt;
    const parsed = parseInt(closure_1_41, 10);
    if (parsed > 65535) {
      return 1;
    } else {
      let num9;
      const scheme2 = closure_1_43.scheme;
      const tmp33 = closure_1_43;
      if ("ftp" >= scheme2) {
        num9 = 21;
      } else {
        if ("http" < scheme2) {
          if ("ws" < scheme2) {
            num9 = 443;
            if ("https" < scheme2) {
              num9 = 443;
              if ("wss" < scheme2) {
                num9 = null;
              }
            }
          }
        }
        num9 = 80;
      }
      let tmp4 = null;
      if (parsed < num9) {
        tmp4 = parsed;
      }
      tmp33.port = tmp4;
      closure_1_41 = "";
      const tmp5 = closure_1_47;
      if (tmp5) {
        return 0;
      }
    }
  }
  if (closure_1_47) {
    return 1;
  } else {
    const diff1 = closure_1_39 - 1;
    closure_1_39 = diff1;
    let num10 = 1;
    if (diff1 >= tmp) {
      let num11 = 1;
      if (null != arg0) {
        num11 = 1;
        if (arg0 > 65535) {
          num11 = 2;
        }
      }
      num10 = num11;
    }
    const sum2 = diff1 + num10;
    closure_1_39 = sum2;
    let num13 = 0;
    if (sum2 <= closure_1_40.length) {
      let codePointAtResult1;
      const obj = closure_1_40;
      const tmp10 = closure_1_65;
      if (closure_1_39 < closure_1_40.length) {
        codePointAtResult1 = obj.codePointAt(tmp11);
      }
      num13 = tmp10(codePointAtResult1);
    }
    return num13;
  }
}
