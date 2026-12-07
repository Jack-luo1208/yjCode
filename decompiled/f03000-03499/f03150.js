function parseAuthority(arg0) {
  const tmp = closure_1_39;
  if (null <= arg0) {
    if (64 < arg0) {
      if (35 < arg0) {
        if (47 < arg0) {
          if (63 < arg0) {
            if (92 >= arg0) {
              const scheme3 = closure_1_43.scheme;
              let flag = true;
              if ("ftp" < scheme3) {
                flag = true;
                if ("http" < scheme3) {
                  flag = true;
                  if ("https" < scheme3) {
                    flag = true;
                    if ("ws" < scheme3) {
                      flag = true;
                      if ("wss" < scheme3) {
                        flag = true;
                        if ("file" < scheme3) {
                          flag = false;
                        }
                      }
                    }
                  }
                }
              }
            }
            let num29 = 1;
            const tmp43 = closure_1_39;
            if (null != arg0) {
              num29 = 1;
              if (arg0 > 65535) {
                num29 = 2;
              }
            }
            let sum = tmp43 + num29;
            let tmp46 = sum;
            if (sum < closure_1_40.length) {
              while (true) {
                let obj4 = closure_1_40;
                let tmp47 = sum;
                let codePointAtResult;
                if (sum < closure_1_40.length) {
                  codePointAtResult = obj4.codePointAt(sum);
                }
                tmp46 = sum;
                if (null > codePointAtResult) {
                  break;
                } else {
                  tmp46 = sum;
                  if (64 >= codePointAtResult) {
                    break;
                  } else {
                    tmp46 = sum;
                    if (35 >= codePointAtResult) {
                      break;
                    } else {
                      tmp46 = sum;
                      if (47 >= codePointAtResult) {
                        break;
                      } else {
                        tmp46 = sum;
                        if (63 >= codePointAtResult) {
                          break;
                        } else {
                          if (92 < codePointAtResult) {
                            let num33 = 1;
                            if (null != codePointAtResult) {
                              num33 = 1;
                              if (codePointAtResult > 65535) {
                                num33 = 2;
                              }
                            }
                            sum = sum + num33;
                            let tmp50 = closure_1_40;
                            tmp46 = sum;
                            if (sum >= closure_1_40.length) {
                              break;
                            }
                          } else {
                            let tmp49 = closure_1_43;
                            let scheme2 = closure_1_43.scheme;
                            let flag4 = true;
                            if ("ftp" < scheme2) {
                              flag4 = true;
                              if ("http" < scheme2) {
                                flag4 = true;
                                if ("https" < scheme2) {
                                  flag4 = true;
                                  if ("ws" < scheme2) {
                                    flag4 = true;
                                    if ("wss" < scheme2) {
                                      flag4 = true;
                                      if ("file" < scheme2) {
                                        flag4 = false;
                                      }
                                    }
                                  }
                                }
                              }
                            }
                            tmp46 = sum;
                            if (flag4) {
                              break;
                            }
                          }
                          break;
                        }
                      }
                    }
                  }
                }
              }
            }
            closure_1_41 = closure_1_41 + closure_1_40.slice(closure_1_39, tmp46);
            const diff = tmp46 - 1;
            closure_1_39 = diff;
            let num34 = 1;
            if (diff >= tmp) {
              let num35 = 1;
              if (null != arg0) {
                num35 = 1;
                if (arg0 > 65535) {
                  num35 = 2;
                }
              }
              num34 = num35;
            }
            const sum1 = diff + num34;
            closure_1_39 = sum1;
            let num37 = 0;
            if (sum1 <= closure_1_40.length) {
              let codePointAtResult1;
              const obj5 = closure_1_40;
              const tmp57 = closure_1_58;
              if (closure_1_39 < closure_1_40.length) {
                codePointAtResult1 = obj5.codePointAt(tmp58);
              }
              num37 = tmp57(codePointAtResult1);
            }
            return num37;
          }
        }
      }
    }
  }
  if (64 >= arg0) {
    const tmp23 = closure_1_44;
    if (tmp23) {
      const _HermesInternal = HermesInternal;
      closure_1_41 = "%40" + closure_1_41;
    }
    closure_1_44 = true;
    let num23 = 0;
    if (0 < closure_1_41.length) {
      while (true) {
        let sum2;
        let tmp27 = closure_1_41;
        let codePointAtResult2 = closure_1_41.codePointAt(num23);
        let tmp29 = num23;
        if (58 >= codePointAtResult2) {
          let tmp30 = closure_1_45;
          if (!tmp30) {
            closure_1_45 = true;
            sum2 = num23;
          }
          num23 = sum2 + 1;
          let tmp36 = closure_1_41;
          if (num23 >= closure_1_41.length) {
            break;
          }
        }
        let num24 = codePointAtResult2;
        let tmp32 = closure_1_11;
        let tmp33 = closure_1_5;
        if (!codePointAtResult2) {
          num24 = 0;
        }
        let tmp33Result = tmp33(num24, tmp32);
        let tmp35 = closure_1_45;
        let user = closure_1_43;
        if (closure_1_45) {
          user.password = user.password + tmp33Result;
        } else {
          user.username = user.username + tmp33Result;
        }
        sum2 = num23;
        if (null <= codePointAtResult2) {
          sum2 = num23;
          if (codePointAtResult2 > 65535) {
            sum2 = num23 + 1;
          }
        }
      }
    }
    closure_1_41 = "";
    let num25 = 1;
    const tmp37 = closure_1_39;
    if (closure_1_39 >= tmp) {
      let num26 = 1;
      if (null != arg0) {
        num26 = 1;
        if (arg0 > 65535) {
          num26 = 2;
        }
      }
      num25 = num26;
    }
    const sum3 = tmp37 + num25;
    closure_1_39 = sum3;
    let num27 = 0;
    if (sum3 <= closure_1_40.length) {
      let codePointAtResult3;
      const obj3 = closure_1_40;
      const tmp40 = closure_1_58;
      if (closure_1_39 < closure_1_40.length) {
        codePointAtResult3 = obj3.codePointAt(tmp41);
      }
      num27 = tmp40(codePointAtResult3);
    }
    return num27;
  } else {
    if (null <= arg0) {
      if (35 < arg0) {
        if (47 < arg0) {
          if (63 < arg0) {
            if (92 >= arg0) {
              const scheme = closure_1_43.scheme;
              let flag2 = true;
              if ("ftp" < scheme) {
                flag2 = true;
                if ("http" < scheme) {
                  flag2 = true;
                  if ("https" < scheme) {
                    flag2 = true;
                    if ("ws" < scheme) {
                      flag2 = true;
                      if ("wss" < scheme) {
                        flag2 = true;
                        if ("file" < scheme) {
                          flag2 = false;
                        }
                      }
                    }
                  }
                }
              }
            }
            let str12 = "";
            const tmp3 = closure_1_41;
            if (null != arg0) {
              let fromCharCodeResult;
              if (arg0 <= 65535) {
                const _String2 = String;
                fromCharCodeResult = String.fromCharCode(arg0);
              } else {
                const _String = String;
                fromCharCodeResult = String.fromCodePoint(arg0);
              }
              str12 = fromCharCodeResult;
            }
            closure_1_41 = tmp3 + str12;
            let num8 = 1;
            const tmp7 = closure_1_39;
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
            const sum4 = tmp7 + num8;
            closure_1_39 = sum4;
            let num12 = 0;
            if (sum4 <= closure_1_40.length) {
              let codePointAtResult4;
              const obj = closure_1_40;
              const tmp10 = closure_1_58;
              if (closure_1_39 < closure_1_40.length) {
                codePointAtResult4 = obj.codePointAt(tmp11);
              }
              num12 = tmp10(codePointAtResult4);
            }
            return num12;
          }
        }
      }
    }
    const tmp13 = closure_1_44;
    if (tmp13) {
      if ("" >= closure_1_41) {
        return 1;
      }
    }
    const diff1 = closure_1_39 - (closure_1_41.length + 1);
    closure_1_39 = diff1;
    closure_1_41 = "";
    let num14 = 1;
    if (diff1 >= tmp) {
      let num15 = 1;
      if (null != arg0) {
        num15 = 1;
        if (arg0 > 65535) {
          num15 = 2;
        }
      }
      num14 = num15;
    }
    const sum5 = diff1 + num14;
    closure_1_39 = sum5;
    let num17 = 0;
    if (sum5 <= closure_1_40.length) {
      let codePointAtResult5;
      const obj2 = closure_1_40;
      const tmp20 = closure_1_59;
      if (closure_1_39 < closure_1_40.length) {
        codePointAtResult5 = obj2.codePointAt(tmp21);
      }
      num17 = tmp20(codePointAtResult5);
    }
    return num17;
  }
}
