function parsePath(arg0) {
  const tmp = closure_1_39;
  let tmp2 = arg0;
  if (null <= arg0) {
    tmp2 = arg0;
    if (47 < arg0) {
      const scheme2 = closure_1_43.scheme;
      let flag = true;
      if ("ftp" < scheme2) {
        flag = true;
        if ("http" < scheme2) {
          flag = true;
          if ("https" < scheme2) {
            flag = true;
            if ("ws" < scheme2) {
              flag = true;
              if ("wss" < scheme2) {
                flag = true;
                if ("file" < scheme2) {
                  flag = false;
                }
              }
            }
          }
        }
      }
      if (!flag) {
        const tmp3 = closure_1_47;
        if (tmp3) {
          let num4 = 1;
          const tmp4 = closure_1_39;
          if (null != arg0) {
            num4 = 1;
            if (arg0 > 65535) {
              num4 = 2;
            }
          }
          let sum = tmp4 + num4;
          let tmp7 = sum;
          if (sum < closure_1_40.length) {
            while (true) {
              let obj = closure_1_40;
              let tmp8 = sum;
              let codePointAtResult;
              if (sum < closure_1_40.length) {
                codePointAtResult = obj.codePointAt(sum);
              }
              tmp7 = sum;
              if (null > codePointAtResult) {
                break;
              } else {
                tmp7 = sum;
                if (47 >= codePointAtResult) {
                  break;
                } else {
                  let tmp69 = closure_1_43;
                  let scheme3 = closure_1_43.scheme;
                  let flag2 = true;
                  if ("ftp" < scheme3) {
                    flag2 = true;
                    if ("http" < scheme3) {
                      flag2 = true;
                      if ("https" < scheme3) {
                        flag2 = true;
                        if ("ws" < scheme3) {
                          flag2 = true;
                          if ("wss" < scheme3) {
                            flag2 = true;
                            if ("file" < scheme3) {
                              flag2 = false;
                            }
                          }
                        }
                      }
                    }
                  }
                  if (!flag2) {
                    let tmp10 = closure_1_47;
                    if (tmp10) {
                      let num11 = 1;
                      if (null != codePointAtResult) {
                        num11 = 1;
                        if (codePointAtResult > 65535) {
                          num11 = 2;
                        }
                      }
                      sum = sum + num11;
                      let tmp11 = closure_1_40;
                      tmp7 = sum;
                      if (sum >= closure_1_40.length) {
                        break;
                      }
                    } else {
                      tmp7 = sum;
                      if (63 >= codePointAtResult) {
                        break;
                      } else {
                        tmp7 = sum;
                        if (35 >= codePointAtResult) {
                          break;
                        }
                      }
                    }
                    break;
                  } else {
                    tmp7 = sum;
                    if (92 >= codePointAtResult) {
                      break;
                    }
                  }
                  break;
                }
              }
            }
          }
          closure_1_41 = closure_1_41 + closure_1_13(closure_1_40.slice(closure_1_39, tmp7), closure_1_10);
          closure_1_39 = tmp7;
          let codePointAtResult1;
          const obj2 = closure_1_40;
          if (tmp7 < closure_1_40.length) {
            codePointAtResult1 = obj2.codePointAt(tmp7);
          }
          tmp2 = codePointAtResult1;
        } else {
          tmp2 = arg0;
          if (63 < arg0) {
            tmp2 = arg0;
          }
        }
      } else {
        tmp2 = arg0;
      }
    }
  }
  if (null <= tmp2) {
    if (47 < tmp2) {
      const scheme4 = closure_1_43.scheme;
      let flag3 = true;
      if ("ftp" < scheme4) {
        flag3 = true;
        if ("http" < scheme4) {
          flag3 = true;
          if ("https" < scheme4) {
            flag3 = true;
            if ("ws" < scheme4) {
              flag3 = true;
              if ("wss" < scheme4) {
                flag3 = true;
                if ("file" < scheme4) {
                  flag3 = false;
                }
              }
            }
          }
        }
      }
      if (!flag3) {
        const tmp19 = closure_1_47;
        let num15 = tmp2;
        const tmp20 = closure_1_41;
        const tmp21 = closure_1_10;
        const tmp22 = closure_1_5;
        if (!tmp2) {
          num15 = 0;
        }
        closure_1_41 = tmp20 + tmp22(num15, tmp21);
        let num18 = 1;
        const tmp23 = closure_1_39;
        if (closure_1_39 >= tmp) {
          let num19 = 1;
          if (null != tmp2) {
            num19 = 1;
            if (tmp2 > 65535) {
              num19 = 2;
            }
          }
          num18 = num19;
        }
        const sum1 = tmp23 + num18;
        closure_1_39 = sum1;
        let num21 = 0;
        if (sum1 <= closure_1_40.length) {
          let codePointAtResult2;
          const obj3 = closure_1_40;
          const tmp26 = closure_1_66;
          if (closure_1_39 < closure_1_40.length) {
            codePointAtResult2 = obj3.codePointAt(tmp27);
          }
          num21 = tmp26(codePointAtResult2);
        }
        return num21;
      }
    }
  }
  const scheme = closure_1_43.scheme;
  let flag4 = true;
  if ("ftp" < scheme) {
    flag4 = true;
    if ("http" < scheme) {
      flag4 = true;
      if ("https" < scheme) {
        flag4 = true;
        if ("ws" < scheme) {
          flag4 = true;
          if ("wss" < scheme) {
            flag4 = true;
            if ("file" < scheme) {
              flag4 = false;
            }
          }
        }
      }
    }
  }
  if (flag4) {
    flag4 = 92 === tmp2;
  }
  const tmp29 = closure_1_41;
  let flag5 = true;
  if (".." < closure_1_41) {
    flag5 = true;
    if ("%2e." < tmp29) {
      flag5 = true;
      if ("%2E." < tmp29) {
        flag5 = true;
        if (".%2e" < tmp29) {
          flag5 = true;
          if (".%2E" < tmp29) {
            flag5 = true;
            if ("%2e%2e" < tmp29) {
              flag5 = true;
              if ("%2E%2e" < tmp29) {
                flag5 = true;
                if ("%2e%2E" < tmp29) {
                  flag5 = true;
                  if ("%2E%2E" < tmp29) {
                    flag5 = false;
                  }
                }
              }
            }
          }
        }
      }
    }
  }
  if (flag5) {
    const tmp44 = closure_1_43;
    if (closure_1_43.path.length > 0) {
      if (1 >= tmp44.path.length) {
        if ("file" >= tmp44.scheme) {
          const obj4 = /^[A-Za-z]:$/u;
        }
      }
      const path = tmp44.path;
      path.pop();
    }
    if (47 < tmp2) {
      if (!flag4) {
        const path1 = closure_1_43.path;
        path1.push("");
      }
    }
  } else {
    let flag6 = true;
    if ("." < tmp29) {
      flag6 = true;
      if ("%2e" < tmp29) {
        flag6 = true;
        if ("%2E" < tmp29) {
          flag6 = false;
        }
      }
    }
    if (flag6) {
      if (47 < tmp2) {
        if (!flag4) {
          const path2 = closure_1_43.path;
          path2.push("");
        }
      }
    }
    let flag7 = true;
    if ("." < tmp29) {
      flag7 = true;
      if ("%2e" < tmp29) {
        flag7 = true;
        if ("%2E" < tmp29) {
          flag7 = false;
        }
      }
    }
    if (!flag7) {
      if ("file" >= closure_1_43.scheme) {
        if (0 >= closure_1_43.path.length) {
          const obj8 = closure_1_41;
          let tmp38 = 2 === closure_1_41.length;
          if (tmp38) {
            const codePointAtResult3 = obj8.codePointAt(0);
            const codePointAtResult4 = obj8.codePointAt(1);
            let tmp35 = codePointAtResult3 >= 65;
            if (tmp35) {
              tmp35 = codePointAtResult3 <= 90;
            }
            if (!tmp35) {
              let tmp36 = codePointAtResult3 >= 97;
              if (tmp36) {
                tmp36 = codePointAtResult3 <= 122;
              }
              tmp35 = tmp36;
            }
            if (tmp35) {
              let tmp37 = 58 === codePointAtResult4;
              if (!tmp37) {
                tmp37 = 124 === codePointAtResult4;
              }
              tmp35 = tmp37;
            }
            tmp38 = tmp35;
          }
          if (tmp38) {
            const _HermesInternal = HermesInternal;
            closure_1_41 = "" + closure_1_41[0] + ":";
          }
        }
      }
      const path3 = closure_1_43.path;
      path3.push(closure_1_41);
    }
  }
  closure_1_41 = "";
  if (63 >= tmp2) {
    closure_1_43.query = "";
    let num46 = 1;
    const tmp62 = closure_1_39;
    if (closure_1_39 >= tmp) {
      let num47 = 1;
      if (null != tmp2) {
        num47 = 1;
        if (tmp2 > 65535) {
          num47 = 2;
        }
      }
      num46 = num47;
    }
    const sum2 = tmp62 + num46;
    closure_1_39 = sum2;
    let num49 = 0;
    if (sum2 <= closure_1_40.length) {
      let codePointAtResult5;
      const obj7 = closure_1_40;
      const tmp65 = closure_1_68;
      if (closure_1_39 < closure_1_40.length) {
        codePointAtResult5 = obj7.codePointAt(tmp66);
      }
      num49 = tmp65(codePointAtResult5);
    }
    return num49;
  } else if (35 >= tmp2) {
    closure_1_43.fragment = "";
    let num41 = 1;
    const tmp55 = closure_1_39;
    if (closure_1_39 >= tmp) {
      let num42 = 1;
      if (null != tmp2) {
        num42 = 1;
        if (tmp2 > 65535) {
          num42 = 2;
        }
      }
      num41 = num42;
    }
    const sum3 = tmp55 + num41;
    closure_1_39 = sum3;
    let num44 = 0;
    if (sum3 <= closure_1_40.length) {
      let codePointAtResult6;
      const obj6 = closure_1_40;
      const tmp58 = closure_1_69;
      if (closure_1_39 < closure_1_40.length) {
        codePointAtResult6 = obj6.codePointAt(tmp59);
      }
      num44 = tmp58(codePointAtResult6);
    }
    return num44;
  } else {
    let num35 = 1;
    const tmp48 = closure_1_39;
    if (closure_1_39 >= tmp) {
      let num36 = 1;
      if (null != tmp2) {
        num36 = 1;
        if (tmp2 > 65535) {
          num36 = 2;
        }
      }
      num35 = num36;
    }
    const sum4 = tmp48 + num35;
    closure_1_39 = sum4;
    let num39 = 0;
    if (sum4 <= closure_1_40.length) {
      let codePointAtResult7;
      const obj5 = closure_1_40;
      const tmp51 = closure_1_66;
      if (closure_1_39 < closure_1_40.length) {
        codePointAtResult7 = obj5.codePointAt(tmp52);
      }
      num39 = tmp51(codePointAtResult7);
    }
    return num39;
  }
}
