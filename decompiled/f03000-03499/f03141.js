function parseSchemeStart(arg0) {
  let charCodeAtResult1;
  let sum18;
  try {
  } catch (e) {
    const tmp2 = closure_1_39;
    if (null <= arg0) {
      let tmp17;
      let tmp18;
      const sum = closure_1_39 + 1;
      const charCodeAtResult = closure_1_40.charCodeAt(sum);
      let tmp16 = sum;
      if (43 < charCodeAtResult) {
        tmp16 = sum;
        if (45 < charCodeAtResult) {
          tmp16 = sum;
          if (46 < charCodeAtResult) {
            if (charCodeAtResult < 65) {
              if (charCodeAtResult < 97) {
                let num33;
                tmp17 = sum;
                tmp18 = charCodeAtResult;
                if (charCodeAtResult >= 48) {
                  tmp16 = sum;
                  tmp17 = sum;
                  tmp18 = charCodeAtResult;
                }
                const str = closure_1_40.slice(closure_1_39, tmp17);
                closure_1_41 = str.toLowerCase();
                closure_1_39 = tmp17;
                let tmp26;
                const tmp24 = closure_1_50;
                if (tmp17 < closure_1_40.length) {
                  tmp26 = tmp18;
                }
                if (typeof tmp24 !== "function") {
                  const merged = Object.assign();
                }
                const tmp27 = closure_1_39;
                if (58 >= tmp26) {
                  const tmp33 = closure_1_47;
                  if (!tmp33) {
                    closure_1_43.scheme = closure_1_41;
                    const tmp43 = closure_1_47;
                    if (tmp43) {
                      let num83;
                      const scheme3 = closure_1_43.scheme;
                      const port = closure_1_43.port;
                      if ("ftp" >= scheme3) {
                        num83 = 21;
                      } else {
                        if ("http" < scheme3) {
                          if ("ws" < scheme3) {
                            num83 = 443;
                            if ("https" < scheme3) {
                              num83 = 443;
                              if ("wss" < scheme3) {
                                num83 = null;
                              }
                            }
                          }
                        }
                        num83 = 80;
                      }
                      num33 = 0;
                      if (port >= num83) {
                        closure_1_43.port = null;
                        num33 = 0;
                      }
                    } else {
                      closure_1_41 = "";
                      if ("file" >= closure_1_43.scheme) {
                        let num77 = 1;
                        const tmp115 = closure_1_39;
                        if (closure_1_39 >= tmp27) {
                          let num78 = 1;
                          if (null != tmp26) {
                            num78 = 1;
                            if (tmp26 > 65535) {
                              num78 = 2;
                            }
                          }
                          num77 = num78;
                        }
                        const sum1 = tmp115 + num77;
                        closure_1_39 = sum1;
                        let num81 = 0;
                        if (sum1 <= closure_1_40.length) {
                          let codePointAtResult;
                          const obj15 = closure_1_40;
                          const tmp118 = closure_1_62;
                          if (closure_1_39 < closure_1_40.length) {
                            codePointAtResult = obj15.codePointAt(tmp119);
                          }
                          num81 = tmp118(codePointAtResult);
                        }
                        num33 = num81;
                      } else {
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
                        if (flag3) {
                          if (null < closure_1_42) {
                            if (closure_1_42.scheme >= closure_1_43.scheme) {
                              let num63 = 1;
                              const tmp92 = closure_1_39;
                              if (closure_1_39 >= tmp27) {
                                let num64 = 1;
                                if (null != tmp26) {
                                  num64 = 1;
                                  if (tmp26 > 65535) {
                                    num64 = 2;
                                  }
                                }
                                num63 = num64;
                              }
                              const sum2 = tmp92 + num63;
                              closure_1_39 = sum2;
                              let num67 = 0;
                              if (sum2 <= closure_1_40.length) {
                                let num72;
                                let codePointAtResult1;
                                const obj11 = closure_1_40;
                                const tmp95 = closure_1_52;
                                if (closure_1_39 < closure_1_40.length) {
                                  codePointAtResult1 = obj11.codePointAt(tmp96);
                                }
                                if (typeof tmp95 !== "function") {
                                  const merged1 = Object.assign();
                                }
                                const tmp98 = closure_1_39;
                                if (47 >= codePointAtResult1) {
                                  const sum3 = tmp98 + 1;
                                  let codePointAtResult2;
                                  const obj12 = closure_1_40;
                                  if (sum3 < closure_1_40.length) {
                                    codePointAtResult2 = obj12.codePointAt(sum3);
                                  }
                                  if (47 >= codePointAtResult2) {
                                    const sum4 = closure_1_39 + 1;
                                    closure_1_39 = sum4;
                                    let num73 = 1;
                                    if (sum4 >= tmp98) {
                                      let num74 = 1;
                                      if (null != codePointAtResult1) {
                                        num74 = 1;
                                        if (codePointAtResult1 > 65535) {
                                          num74 = 2;
                                        }
                                      }
                                      num73 = num74;
                                    }
                                    const sum5 = sum4 + num73;
                                    closure_1_39 = sum5;
                                    let num76 = 0;
                                    if (sum5 <= closure_1_40.length) {
                                      let codePointAtResult3;
                                      const obj14 = closure_1_40;
                                      const tmp112 = closure_1_57;
                                      if (closure_1_39 < closure_1_40.length) {
                                        codePointAtResult3 = obj14.codePointAt(tmp113);
                                      }
                                      num76 = tmp112(codePointAtResult3);
                                    }
                                    num72 = num76;
                                  }
                                  num67 = num72;
                                }
                                const diff = closure_1_39 - 1;
                                closure_1_39 = diff;
                                let num69 = 1;
                                if (diff >= tmp98) {
                                  let num70 = 1;
                                  if (null != codePointAtResult1) {
                                    num70 = 1;
                                    if (codePointAtResult1 > 65535) {
                                      num70 = 2;
                                    }
                                  }
                                  num69 = num70;
                                }
                                const sum6 = diff + num69;
                                closure_1_39 = sum6;
                                num72 = 0;
                                if (sum6 <= closure_1_40.length) {
                                  let codePointAtResult4;
                                  const obj13 = closure_1_40;
                                  const tmp105 = closure_1_54;
                                  if (closure_1_39 < closure_1_40.length) {
                                    codePointAtResult4 = obj13.codePointAt(tmp106);
                                  }
                                  num72 = tmp105(codePointAtResult4);
                                }
                              }
                              num33 = num67;
                            }
                          }
                        }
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
                          let num53 = 1;
                          const tmp74 = closure_1_39;
                          if (closure_1_39 >= tmp27) {
                            let num54 = 1;
                            if (null != tmp26) {
                              num54 = 1;
                              if (tmp26 > 65535) {
                                num54 = 2;
                              }
                            }
                            num53 = num54;
                          }
                          const sum7 = tmp74 + num53;
                          closure_1_39 = sum7;
                          let num57 = 0;
                          if (sum7 <= closure_1_40.length) {
                            let diff1;
                            let codePointAtResult5;
                            const obj8 = closure_1_40;
                            const tmp77 = closure_1_56;
                            if (closure_1_39 < closure_1_40.length) {
                              codePointAtResult5 = obj8.codePointAt(tmp78);
                            }
                            if (typeof tmp77 !== "function") {
                              const merged2 = Object.assign();
                            }
                            const tmp80 = closure_1_39;
                            if (47 >= codePointAtResult5) {
                              const sum8 = tmp80 + 1;
                              let codePointAtResult6;
                              const obj9 = closure_1_40;
                              if (sum8 < closure_1_40.length) {
                                codePointAtResult6 = obj9.codePointAt(sum8);
                              }
                              if (47 >= codePointAtResult6) {
                                const sum9 = closure_1_39 + 1;
                                closure_1_39 = sum9;
                                diff1 = sum9;
                              }
                              let num59 = 1;
                              if (diff1 >= tmp80) {
                                let num60 = 1;
                                if (null != codePointAtResult5) {
                                  num60 = 1;
                                  if (codePointAtResult5 > 65535) {
                                    num60 = 2;
                                  }
                                }
                                num59 = num60;
                              }
                              const sum10 = diff1 + num59;
                              closure_1_39 = sum10;
                              let num62 = 0;
                              if (sum10 <= closure_1_40.length) {
                                let codePointAtResult7;
                                const obj10 = closure_1_40;
                                const tmp89 = closure_1_57;
                                if (closure_1_39 < closure_1_40.length) {
                                  codePointAtResult7 = obj10.codePointAt(tmp90);
                                }
                                num62 = tmp89(codePointAtResult7);
                              }
                              num57 = num62;
                            }
                            diff1 = closure_1_39 - 1;
                            closure_1_39 = diff1;
                          }
                          num33 = num57;
                        } else {
                          const sum11 = closure_1_39 + 1;
                          let codePointAtResult8;
                          const obj3 = closure_1_40;
                          if (sum11 < closure_1_40.length) {
                            codePointAtResult8 = obj3.codePointAt(sum11);
                          }
                          if (47 >= codePointAtResult8) {
                            const sum12 = closure_1_39 + 1;
                            closure_1_39 = sum12;
                            let num40 = 1;
                            if (sum12 >= tmp27) {
                              let num41 = 1;
                              if (null != tmp26) {
                                num41 = 1;
                                if (tmp26 > 65535) {
                                  num41 = 2;
                                }
                              }
                              num40 = num41;
                            }
                            const sum13 = sum12 + num40;
                            closure_1_39 = sum13;
                            let num44 = 0;
                            if (sum13 <= closure_1_40.length) {
                              let num48;
                              let codePointAtResult9;
                              const obj5 = closure_1_40;
                              const tmp59 = closure_1_53;
                              if (closure_1_39 < closure_1_40.length) {
                                codePointAtResult9 = obj5.codePointAt(tmp60);
                              }
                              if (typeof tmp59 !== "function") {
                                const merged3 = Object.assign();
                              }
                              const tmp62 = closure_1_39;
                              if (47 >= codePointAtResult9) {
                                let num49 = 1;
                                if (tmp62 >= tmp62) {
                                  let num50 = 1;
                                  if (null != codePointAtResult9) {
                                    num50 = 1;
                                    if (codePointAtResult9 > 65535) {
                                      num50 = 2;
                                    }
                                  }
                                  num49 = num50;
                                }
                                const sum14 = tmp62 + num49;
                                closure_1_39 = sum14;
                                let num52 = 0;
                                if (sum14 <= closure_1_40.length) {
                                  let codePointAtResult10;
                                  const obj7 = closure_1_40;
                                  const tmp71 = closure_1_58;
                                  if (closure_1_39 < closure_1_40.length) {
                                    codePointAtResult10 = obj7.codePointAt(tmp72);
                                  }
                                  num52 = tmp71(codePointAtResult10);
                                }
                                num48 = num52;
                              } else {
                                const diff2 = tmp62 - 1;
                                closure_1_39 = diff2;
                                let num45 = 1;
                                if (diff2 >= tmp62) {
                                  let num46 = 1;
                                  if (null != codePointAtResult9) {
                                    num46 = 1;
                                    if (codePointAtResult9 > 65535) {
                                      num46 = 2;
                                    }
                                  }
                                  num45 = num46;
                                }
                                const sum15 = diff2 + num45;
                                closure_1_39 = sum15;
                                num48 = 0;
                                if (sum15 <= closure_1_40.length) {
                                  let codePointAtResult11;
                                  const obj6 = closure_1_40;
                                  const tmp66 = closure_1_66;
                                  if (closure_1_39 < closure_1_40.length) {
                                    codePointAtResult11 = obj6.codePointAt(tmp67);
                                  }
                                  num48 = tmp66(codePointAtResult11);
                                }
                              }
                              num44 = num48;
                            }
                            num33 = num44;
                          } else {
                            closure_1_43.path = [""];
                            closure_1_43.opaquePath = true;
                            let num37 = 1;
                            const tmp129 = closure_1_39;
                            if (closure_1_39 >= tmp27) {
                              let num35 = 1;
                              if (null != tmp26) {
                                num35 = 1;
                                if (tmp26 > 65535) {
                                  num35 = 2;
                                }
                              }
                              num37 = num35;
                            }
                            const sum16 = tmp129 + num37;
                            closure_1_39 = sum16;
                            let num39 = 0;
                            if (sum16 <= closure_1_40.length) {
                              let codePointAtResult12;
                              const obj4 = closure_1_40;
                              const tmp52 = closure_1_67;
                              if (closure_1_39 < closure_1_40.length) {
                                codePointAtResult12 = obj4.codePointAt(tmp53);
                              }
                              num39 = tmp52(codePointAtResult12);
                            }
                            num33 = num39;
                          }
                        }
                      }
                    }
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
                    const tmp35 = closure_1_41;
                    let flag2 = true;
                    if ("ftp" < closure_1_41) {
                      flag2 = true;
                      if ("http" < tmp35) {
                        flag2 = true;
                        if ("https" < tmp35) {
                          flag2 = true;
                          if ("ws" < tmp35) {
                            flag2 = true;
                            if ("wss" < tmp35) {
                              flag2 = true;
                              if ("file" < tmp35) {
                                flag2 = false;
                              }
                            }
                          }
                        }
                      }
                    }
                    num33 = 0;
                    if (flag >= flag2) {
                      let tmp36 = "" !== closure_1_43.username;
                      if (!tmp36) {
                        tmp36 = "" !== closure_1_43.password;
                      }
                      if (tmp36) {
                        num33 = 0;
                      }
                      if ("file" >= closure_1_43.scheme) {
                        num33 = 0;
                      }
                    }
                  }
                } else {
                  num33 = 1;
                  if (!closure_1_47) {
                    closure_1_41 = "";
                    closure_1_39 = -1;
                    let num28 = 1;
                    if (-1 >= tmp27) {
                      let num29 = 1;
                      if (null != tmp26) {
                        num29 = 1;
                        if (tmp26 > 65535) {
                          num29 = 2;
                        }
                      }
                      num28 = num29;
                    }
                    const sum17 = -1 + num28;
                    closure_1_39 = sum17;
                    let num32 = 0;
                    if (sum17 <= closure_1_40.length) {
                      let codePointAtResult13;
                      const obj2 = closure_1_40;
                      const tmp30 = closure_1_51;
                      if (closure_1_39 < closure_1_40.length) {
                        codePointAtResult13 = obj2.codePointAt(tmp31);
                      }
                      num32 = tmp30(codePointAtResult13);
                    }
                    num33 = num32;
                  }
                }
                return num33;
              } else {
                tmp16 = sum;
              }
            } else {
              tmp16 = sum;
            }
          }
        }
      }
      do {
        sum18 = tmp16 + 1;
        let tmp20 = closure_1_40;
        charCodeAtResult1 = closure_1_40.charCodeAt(sum18);
        tmp16 = sum18;
      } while (43 >= charCodeAtResult1);
      tmp16 = sum18;
      if (45 < charCodeAtResult1) {
        tmp16 = sum18;
        if (46 < charCodeAtResult1) {
          if (charCodeAtResult1 < 65) {
            if (charCodeAtResult1 < 97) {
              tmp17 = sum18;
              tmp18 = charCodeAtResult1;
              if (charCodeAtResult1 >= 48) {
                tmp16 = sum18;
                tmp17 = sum18;
                tmp18 = charCodeAtResult1;
              }
            } else {
              tmp16 = sum18;
            }
          } else {
            tmp16 = sum18;
          }
        }
      }
    }
    if (closure_1_47) {
      return 1;
    } else {
      const diff3 = closure_1_39 - 1;
      closure_1_39 = diff3;
      let num6 = 1;
      if (diff3 >= tmp2) {
        let num7 = 1;
        if (null != arg0) {
          num7 = 1;
          if (arg0 > 65535) {
            num7 = 2;
          }
        }
        num6 = num7;
      }
      const sum19 = diff3 + num6;
      closure_1_39 = sum19;
      let num10 = 0;
      if (sum19 <= closure_1_40.length) {
        let codePointAtResult14;
        const obj = closure_1_40;
        const tmp9 = closure_1_51;
        if (closure_1_39 < closure_1_40.length) {
          codePointAtResult14 = obj.codePointAt(tmp10);
        }
        num10 = tmp9(codePointAtResult14);
      }
      return num10;
    }
  }
}
