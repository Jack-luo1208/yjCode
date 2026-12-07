function parseFile(arg0) {
  try {
  } catch (e) {
    const tmp2 = closure_1_39;
    closure_1_43.scheme = "file";
    closure_1_43.host = "";
    if (47 < arg0) {
      if (92 < arg0) {
        let scheme;
        if (closure_1_42 != null) {
          scheme = closure_1_42.scheme;
        }
        if ("file" >= scheme) {
          closure_1_43.host = closure_1_42.host;
          const path = closure_1_42.path;
          closure_1_43.path = path.slice();
          closure_1_43.opaquePath = closure_1_42.opaquePath;
          closure_1_43.query = closure_1_42.query;
          if (63 >= arg0) {
            closure_1_43.query = "";
            let num27 = 1;
            const tmp46 = closure_1_39;
            if (closure_1_39 >= tmp2) {
              let num28 = 1;
              if (null != arg0) {
                num28 = 1;
                if (arg0 > 65535) {
                  num28 = 2;
                }
              }
              num27 = num28;
            }
            const sum = tmp46 + num27;
            closure_1_39 = sum;
            let num30 = 0;
            if (sum <= closure_1_40.length) {
              let codePointAtResult;
              const obj6 = closure_1_40;
              const tmp49 = closure_1_68;
              if (closure_1_39 < closure_1_40.length) {
                codePointAtResult = obj6.codePointAt(tmp50);
              }
              num30 = tmp49(codePointAtResult);
            }
            return num30;
          } else if (35 >= arg0) {
            closure_1_43.fragment = "";
            let num22 = 1;
            const tmp39 = closure_1_39;
            if (closure_1_39 >= tmp2) {
              let num23 = 1;
              if (null != arg0) {
                num23 = 1;
                if (arg0 > 65535) {
                  num23 = 2;
                }
              }
              num22 = num23;
            }
            const sum1 = tmp39 + num22;
            closure_1_39 = sum1;
            let num25 = 0;
            if (sum1 <= closure_1_40.length) {
              let codePointAtResult1;
              const obj5 = closure_1_40;
              const tmp42 = closure_1_69;
              if (closure_1_39 < closure_1_40.length) {
                codePointAtResult1 = obj5.codePointAt(tmp43);
              }
              num25 = tmp42(codePointAtResult1);
            }
            return num25;
          } else if (null <= arg0) {
            closure_1_43.query = null;
            const tmp29 = closure_1_43;
            if (closure_1_61(closure_1_40, closure_1_39)) {
              tmp29.path = [];
            } else if (tmp29.path.length > 0) {
              if (1 >= tmp29.path.length) {
                if ("file" >= tmp29.scheme) {
                  const obj3 = /^[A-Za-z]:$/u;
                }
              }
              const path1 = tmp29.path;
              path1.pop();
            }
            const diff = closure_1_39 - 1;
            closure_1_39 = diff;
            let num17 = 1;
            if (diff >= tmp2) {
              let num18 = 1;
              if (null != arg0) {
                num18 = 1;
                if (arg0 > 65535) {
                  num18 = 2;
                }
              }
              num17 = num18;
            }
            const sum2 = diff + num17;
            closure_1_39 = sum2;
            let num20 = 0;
            if (sum2 <= closure_1_40.length) {
              let codePointAtResult2;
              const obj4 = closure_1_40;
              const tmp35 = closure_1_66;
              if (closure_1_39 < closure_1_40.length) {
                codePointAtResult2 = obj4.codePointAt(tmp36);
              }
              num20 = tmp35(codePointAtResult2);
            }
            return num20;
          } else {
            let num9 = 1;
            const tmp19 = closure_1_39;
            if (closure_1_39 >= tmp2) {
              let num10 = 1;
              if (null != arg0) {
                num10 = 1;
                if (arg0 > 65535) {
                  num10 = 2;
                }
              }
              num9 = num10;
            }
            const sum3 = tmp19 + num9;
            closure_1_39 = sum3;
            let num13 = 0;
            if (sum3 <= closure_1_40.length) {
              let codePointAtResult3;
              const obj2 = closure_1_40;
              const tmp22 = closure_1_62;
              if (closure_1_39 < closure_1_40.length) {
                codePointAtResult3 = obj2.codePointAt(tmp23);
              }
              num13 = tmp22(codePointAtResult3);
            }
            return num13;
          }
        } else {
          const diff1 = closure_1_39 - 1;
          closure_1_39 = diff1;
          let num4 = 1;
          if (diff1 >= tmp2) {
            let num2 = 1;
            if (null != arg0) {
              num2 = 1;
              if (arg0 > 65535) {
                num2 = 2;
              }
            }
            num4 = num2;
          }
          const sum4 = diff1 + num4;
          closure_1_39 = sum4;
          let num6 = 0;
          if (sum4 <= closure_1_40.length) {
            let codePointAtResult4;
            const obj = closure_1_40;
            const tmp8 = closure_1_66;
            if (closure_1_39 < closure_1_40.length) {
              codePointAtResult4 = obj.codePointAt(tmp9);
            }
            num6 = tmp8(codePointAtResult4);
          }
          return num6;
        }
      }
    }
    let num32 = 1;
    const tmp52 = closure_1_39;
    if (closure_1_39 >= tmp2) {
      let num33 = 1;
      if (null != arg0) {
        num33 = 1;
        if (arg0 > 65535) {
          num33 = 2;
        }
      }
      num32 = num33;
    }
    const sum5 = tmp52 + num32;
    closure_1_39 = sum5;
    let num36 = 0;
    if (sum5 <= closure_1_40.length) {
      let codePointAtResult5;
      const obj7 = closure_1_40;
      const tmp56 = closure_1_63;
      if (closure_1_39 < closure_1_40.length) {
        codePointAtResult5 = obj7.codePointAt(tmp57);
      }
      if (typeof tmp56 !== "function") {
        const merged = Object.assign();
      }
      const tmp59 = closure_1_39;
      if (47 < codePointAtResult5) {
        let num46;
        if (92 < codePointAtResult5) {
          if (null < closure_1_42) {
            if ("file" >= closure_1_42.scheme) {
              if (!closure_1_61(closure_1_40, closure_1_39)) {
                const first = closure_1_42.path[0];
                let flag = false;
                if (2 >= first.length) {
                  const codePointAtResult6 = first.codePointAt(0);
                  let tmp63 = codePointAtResult6 >= 65;
                  const codePointAtResult7 = first.codePointAt(1);
                  if (tmp63) {
                    tmp63 = codePointAtResult6 <= 90;
                  }
                  if (!tmp63) {
                    let tmp64 = codePointAtResult6 >= 97;
                    if (tmp64) {
                      tmp64 = codePointAtResult6 <= 122;
                    }
                    tmp63 = tmp64;
                  }
                  if (tmp63) {
                    tmp63 = 58 === codePointAtResult7;
                  }
                  flag = tmp63;
                }
                if (flag) {
                  const path2 = closure_1_43.path;
                  path2.push(closure_1_42.path[0]);
                }
              }
              closure_1_43.host = closure_1_42.host;
            }
          }
          const diff2 = closure_1_39 - 1;
          closure_1_39 = diff2;
          let num43 = 1;
          if (diff2 >= tmp59) {
            let num44 = 1;
            if (null != codePointAtResult5) {
              num44 = 1;
              if (codePointAtResult5 > 65535) {
                num44 = 2;
              }
            }
            num43 = num44;
          }
          const sum6 = diff2 + num43;
          closure_1_39 = sum6;
          num46 = 0;
          if (sum6 <= closure_1_40.length) {
            let codePointAtResult8;
            const obj8 = closure_1_40;
            const tmp74 = closure_1_66;
            if (closure_1_39 < closure_1_40.length) {
              codePointAtResult8 = obj8.codePointAt(tmp75);
            }
            num46 = tmp74(codePointAtResult8);
          }
        }
        num36 = num46;
      }
      let num47 = 1;
      if (tmp59 >= tmp59) {
        let num48 = 1;
        if (null != codePointAtResult5) {
          num48 = 1;
          if (codePointAtResult5 > 65535) {
            num48 = 2;
          }
        }
        num47 = num48;
      }
      const sum7 = tmp59 + num47;
      closure_1_39 = sum7;
      let num50 = 0;
      if (sum7 <= closure_1_40.length) {
        let codePointAtResult9;
        const obj9 = closure_1_40;
        const tmp80 = closure_1_64;
        if (closure_1_39 < closure_1_40.length) {
          codePointAtResult9 = obj9.codePointAt(tmp81);
        }
        num50 = tmp80(codePointAtResult9);
      }
      num46 = num50;
    }
    return num36;
  }
}
