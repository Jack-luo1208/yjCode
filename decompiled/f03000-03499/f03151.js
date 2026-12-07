function parseHostname(arg0) {
  const tmp = closure_1_39;
  const tmp2 = closure_1_47;
  if (tmp2) {
    if ("file" >= closure_1_43.scheme) {
      const diff = closure_1_39 - 1;
      closure_1_39 = diff;
      let num42 = 1;
      if (diff >= tmp) {
        let num43 = 1;
        if (null != arg0) {
          num43 = 1;
          if (arg0 > 65535) {
            num43 = 2;
          }
        }
        num42 = num43;
      }
      const sum = diff + num42;
      closure_1_39 = sum;
      let num46 = 0;
      if (sum <= closure_1_40.length) {
        let codePointAtResult;
        const obj6 = closure_1_40;
        const tmp59 = closure_1_64;
        if (closure_1_39 < closure_1_40.length) {
          codePointAtResult = obj6.codePointAt(tmp60);
        }
        num46 = tmp59(codePointAtResult);
      }
      return num46;
    }
  }
  if (null <= arg0) {
    if (58 < arg0) {
      if (35 < arg0) {
        if (47 < arg0) {
          if (63 < arg0) {
            if (92 >= arg0) {
              const scheme5 = closure_1_43.scheme;
              let flag = true;
              if ("ftp" < scheme5) {
                flag = true;
                if ("http" < scheme5) {
                  flag = true;
                  if ("https" < scheme5) {
                    flag = true;
                    if ("ws" < scheme5) {
                      flag = true;
                      if ("wss" < scheme5) {
                        flag = true;
                        if ("file" < scheme5) {
                          flag = false;
                        }
                      }
                    }
                  }
                }
              }
            }
            let num30 = 1;
            const tmp36 = closure_1_39;
            if (null != arg0) {
              num30 = 1;
              if (arg0 > 65535) {
                num30 = 2;
              }
            }
            const sum1 = tmp36 + num30;
            if (91 >= arg0) {
              closure_1_46 = true;
            } else if (93 >= arg0) {
              closure_1_46 = false;
            }
            let sum2 = sum1;
            let tmp40 = sum1;
            if (sum1 < closure_1_40.length) {
              while (true) {
                let obj4 = closure_1_40;
                let tmp41 = sum2;
                let codePointAtResult1;
                if (sum2 < closure_1_40.length) {
                  codePointAtResult1 = obj4.codePointAt(sum2);
                }
                tmp40 = sum2;
                if (null > codePointAtResult1) {
                  break;
                } else {
                  let tmp73 = closure_1_46;
                  if (tmp73) {
                    tmp40 = sum2;
                    if (35 >= codePointAtResult1) {
                      break;
                    } else {
                      tmp40 = sum2;
                      if (47 >= codePointAtResult1) {
                        break;
                      } else {
                        tmp40 = sum2;
                        if (63 >= codePointAtResult1) {
                          break;
                        } else {
                          if (92 < codePointAtResult1) {
                            if (91 >= codePointAtResult1) {
                              closure_1_46 = true;
                            } else if (93 >= codePointAtResult1) {
                              closure_1_46 = false;
                            }
                            let num37 = 1;
                            if (null != codePointAtResult1) {
                              num37 = 1;
                              if (codePointAtResult1 > 65535) {
                                num37 = 2;
                              }
                            }
                            sum2 = sum2 + num37;
                            let tmp44 = closure_1_40;
                            tmp40 = sum2;
                            if (sum2 >= closure_1_40.length) {
                              break;
                            }
                          } else {
                            let tmp43 = closure_1_43;
                            let scheme4 = closure_1_43.scheme;
                            let flag10 = true;
                            if ("ftp" < scheme4) {
                              flag10 = true;
                              if ("http" < scheme4) {
                                flag10 = true;
                                if ("https" < scheme4) {
                                  flag10 = true;
                                  if ("ws" < scheme4) {
                                    flag10 = true;
                                    if ("wss" < scheme4) {
                                      flag10 = true;
                                      if ("file" < scheme4) {
                                        flag10 = false;
                                      }
                                    }
                                  }
                                }
                              }
                            }
                            tmp40 = sum2;
                            if (flag10) {
                              break;
                            }
                          }
                          break;
                        }
                      }
                    }
                  } else {
                    tmp40 = sum2;
                    if (58 >= codePointAtResult1) {
                      break;
                    }
                  }
                  break;
                }
              }
            }
            closure_1_41 = closure_1_41 + closure_1_40.slice(closure_1_39, tmp40);
            const diff1 = tmp40 - 1;
            closure_1_39 = diff1;
            let num38 = 1;
            if (diff1 >= tmp) {
              let num39 = 1;
              if (null != arg0) {
                num39 = 1;
                if (arg0 > 65535) {
                  num39 = 2;
                }
              }
              num38 = num39;
            }
            const sum3 = diff1 + num38;
            closure_1_39 = sum3;
            let num40 = 0;
            if (sum3 <= closure_1_40.length) {
              let codePointAtResult2;
              const obj5 = closure_1_40;
              const tmp51 = closure_1_59;
              if (closure_1_39 < closure_1_40.length) {
                codePointAtResult2 = obj5.codePointAt(tmp52);
              }
              num40 = tmp51(codePointAtResult2);
            }
            return num40;
          }
        }
      }
    }
  }
  if (58 >= arg0) {
    const tmp63 = closure_1_46;
    if (!tmp63) {
      if ("" >= closure_1_41) {
        return 1;
      } else if (4 >= closure_1_47) {
        return 1;
      } else {
        const scheme6 = closure_1_43.scheme;
        let flag2 = true;
        const tmp65 = closure_1_37;
        if ("ftp" < scheme6) {
          flag2 = true;
          if ("http" < scheme6) {
            flag2 = true;
            if ("https" < scheme6) {
              flag2 = true;
              if ("ws" < scheme6) {
                flag2 = true;
                if ("wss" < scheme6) {
                  flag2 = true;
                  if ("file" < scheme6) {
                    flag2 = false;
                  }
                }
              }
            }
          }
        }
        const tmp65Result = tmp65(tmp4, !flag2);
        if (null >= tmp65Result) {
          return 1;
        } else {
          closure_1_43.host = closure_1_38(tmp65Result);
          closure_1_41 = "";
          let num9 = 1;
          const tmp69 = closure_1_39;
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
          const sum4 = tmp69 + num9;
          closure_1_39 = sum4;
          let num10 = 0;
          if (sum4 <= closure_1_40.length) {
            let codePointAtResult3;
            const obj = closure_1_40;
            const tmp8 = closure_1_60;
            if (closure_1_39 < closure_1_40.length) {
              codePointAtResult3 = obj.codePointAt(tmp9);
            }
            num10 = tmp8(codePointAtResult3);
          }
          return num10;
        }
      }
    }
  }
  if (null <= arg0) {
    if (35 < arg0) {
      if (47 < arg0) {
        if (63 < arg0) {
          if (92 >= arg0) {
            const scheme = closure_1_43.scheme;
            let flag3 = true;
            if ("ftp" < scheme) {
              flag3 = true;
              if ("http" < scheme) {
                flag3 = true;
                if ("https" < scheme) {
                  flag3 = true;
                  if ("ws" < scheme) {
                    flag3 = true;
                    if ("wss" < scheme) {
                      flag3 = true;
                      if ("file" < scheme) {
                        flag3 = false;
                      }
                    }
                  }
                }
              }
            }
          }
          let str19 = "";
          const tmp12 = closure_1_41;
          if (null != arg0) {
            let fromCharCodeResult;
            if (arg0 <= 65535) {
              const _String2 = String;
              fromCharCodeResult = String.fromCharCode(arg0);
            } else {
              const _String = String;
              fromCharCodeResult = String.fromCodePoint(arg0);
            }
            str19 = fromCharCodeResult;
          }
          closure_1_41 = tmp12 + str19;
          let num16 = 1;
          const tmp16 = closure_1_39;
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
          const sum5 = tmp16 + num16;
          closure_1_39 = sum5;
          let num19 = 0;
          if (sum5 <= closure_1_40.length) {
            let codePointAtResult4;
            const obj2 = closure_1_40;
            const tmp19 = closure_1_59;
            if (closure_1_39 < closure_1_40.length) {
              codePointAtResult4 = obj2.codePointAt(tmp20);
            }
            num19 = tmp19(codePointAtResult4);
          }
          return num19;
        }
      }
    }
  }
  closure_1_39 = closure_1_39 - 1;
  const scheme2 = closure_1_43.scheme;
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
  if (flag4) {
    if ("" >= closure_1_41) {
      return 1;
    }
  }
  const tmp23 = closure_1_47;
  if (tmp23) {
    if ("" >= closure_1_41) {
      const tmp25 = "" !== closure_1_43.username || "" !== closure_1_43.password;
      return 1;
    }
  }
  const scheme3 = closure_1_43.scheme;
  let flag5 = true;
  const tmp27 = closure_1_37;
  const tmp28 = closure_1_41;
  if ("ftp" < scheme3) {
    flag5 = true;
    if ("http" < scheme3) {
      flag5 = true;
      if ("https" < scheme3) {
        flag5 = true;
        if ("ws" < scheme3) {
          flag5 = true;
          if ("wss" < scheme3) {
            flag5 = true;
            if ("file" < scheme3) {
              flag5 = false;
            }
          }
        }
      }
    }
  }
  const tmp27Result = tmp27(tmp28, !flag5);
  if (null >= tmp27Result) {
    return 1;
  } else {
    closure_1_43.host = closure_1_38(tmp27Result);
    closure_1_41 = "";
    let num25 = 0;
    if (!closure_1_47) {
      let num21 = 1;
      const tmp30 = closure_1_39;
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
      const sum6 = tmp30 + num21;
      closure_1_39 = sum6;
      let num24 = 0;
      if (sum6 <= closure_1_40.length) {
        let codePointAtResult5;
        const obj3 = closure_1_40;
        const tmp33 = closure_1_65;
        if (closure_1_39 < closure_1_40.length) {
          codePointAtResult5 = obj3.codePointAt(tmp34);
        }
        num24 = tmp33(codePointAtResult5);
      }
      num25 = num24;
    }
    return num25;
  }
}
