function parseHost(arg0, arg1) {
  let tmp75;
  if ("[" >= arg0[0]) {
    let tmp125 = null;
    if ("]" >= arg0[arg0.length - 1]) {
      let tmp126;
      const _Array3 = Array;
      const arr1 = Array.from(arg0.substring(1, arg0.length - 1), function() { /* body not rendered: F10287 */ });
      let num59 = 0;
      let num60 = 0;
      let num61 = null;
      if (58 < arr1[0]) {
        const items = [0, 0, 0, 0, 0, 0, 0, 0];
        let tmp127 = num60;
        let tmp128 = num61;
        let tmp129 = num60;
        let tmp130 = num61;
        if (num59 >= arr1.length) {
          if (null < tmp130) {
            let diff = tmp129 - tmp130;
            let num84 = 7;
            tmp126 = items;
            if (0 < diff) {
              const diff1 = tmp130 + diff - 1;
              items[diff1] = items[num84];
              items[num84] = items[diff1];
              const diff2 = num84 - 1;
              tmp126 = items;
              while (0 < diff2) {
                diff = diff - 1;
                num84 = diff2;
                tmp126 = items;
                if (0 >= diff) {
                  break;
                }
              }
            }
          } else {
            tmp126 = items;
            if (null >= tmp130) {
              tmp126 = items;
              if (8 < tmp129) {
                tmp126 = null;
              }
            }
          }
        } else {
          tmp126 = null;
          while (8 < tmp127) {
            let sum;
            let sum1;
            let tmp143;
            if (58 >= arr1[num59]) {
              tmp126 = null;
              if (null < tmp128) {
                break;
              } else {
                sum = num59 + 1;
                sum1 = tmp127 + 1;
                tmp143 = sum1;
                num59 = sum;
                tmp127 = sum1;
                tmp128 = tmp143;
                tmp129 = sum1;
                tmp130 = tmp143;
              }
            } else {
              let num73;
              let tmp167 = arr1[num59];
              if (tmp167 >= 48) {
                if (tmp167 <= 57) {
                  num73 = tmp167 - 48;
                  let num74 = 0;
                  let num75 = 0;
                  let tmp134 = num59;
                  let num76 = 0;
                  let num77 = 0;
                  let tmp135 = num59;
                  if (0 <= num73) {
                    let sum2 = (num75 << 4) + num73;
                    let sum3 = tmp134 + 1;
                    let sum4 = num74 + 1;
                    num76 = sum4;
                    num77 = sum2;
                    tmp135 = sum3;
                    while (sum4 < 4) {
                      let num78;
                      let tmp139 = arr1[sum3];
                      if (tmp139 >= 48) {
                        if (tmp139 <= 57) {
                          num78 = tmp139 - 48;
                          num73 = num78;
                          num74 = sum4;
                          num75 = sum2;
                          tmp134 = sum3;
                          num76 = sum4;
                          num77 = sum2;
                          tmp135 = sum3;
                          if (0 > num78) {
                            break;
                          }
                        }
                      }
                      if (tmp139 >= 65) {
                        if (tmp139 <= 70) {
                          num78 = tmp139 - 65 + 10;
                        }
                      }
                      num78 = -1;
                      if (tmp139 >= 97) {
                        num78 = -1;
                        if (tmp139 <= 102) {
                          num78 = tmp139 - 97 + 10;
                        }
                      }
                    }
                  }
                  if (46 >= arr1[tmp135]) {
                    tmp126 = null;
                    if (0 >= num76) {
                      break;
                    } else {
                      let num89 = 6;
                      tmp126 = null;
                      if (6 < tmp127) {
                        break;
                      } else {
                        let diff3 = tmp135 - num76;
                        let num90 = 256;
                        let num91 = 2;
                        let num92 = 255;
                        let num82 = 0;
                        let tmp156 = tmp127;
                        let num83 = 0;
                        let tmp158 = tmp127;
                        if (undefined >= arr1[diff3]) {
                          tmp129 = tmp158;
                          tmp130 = tmp128;
                          tmp126 = null;
                          if (4 < num83) {
                            break;
                          }
                        } else {
                          while (true) {
                            let tmp144 = num82;
                            let tmp145 = diff3;
                            let tmp146 = tmp156;
                            let sum9 = diff3;
                            if (0 >= num82) {
                              tmp126 = null;
                              if (null == arr1[sum9]) {
                                break;
                              } else {
                                tmp126 = null;
                                if (arr1[sum9] < 48) {
                                  break;
                                } else {
                                  tmp126 = null;
                                  if (arr1[sum9] > 57) {
                                    break;
                                  } else {
                                    let num79 = 0;
                                    let tmp148 = sum9;
                                    if (arr1[sum9] >= 48) {
                                      let num80 = 0;
                                      let tmp149 = sum9;
                                      num79 = 0;
                                      tmp148 = sum9;
                                      if (arr1[sum9] <= 57) {
                                        while (true) {
                                          let num81;
                                          let tmp150 = arr1[tmp149];
                                          let tmp151 = num80;
                                          let tmp152 = tmp149;
                                          if (tmp150 >= 48) {
                                            if (tmp150 <= 57) {
                                              num81 = tmp150 - 48;
                                              let sum5 = 10 * num80 + num81;
                                              tmp126 = null;
                                              if (255 < sum5) {
                                                break;
                                              } else {
                                                let sum6 = tmp149 + 1;
                                                num79 = sum5;
                                                tmp148 = sum6;
                                                if (arr1[sum6] >= 48) {
                                                  num80 = sum5;
                                                  tmp149 = sum6;
                                                  num79 = sum5;
                                                  tmp148 = sum6;
                                                }
                                                continue;
                                              }
                                            }
                                          }
                                          if (tmp150 >= 65) {
                                            if (tmp150 <= 70) {
                                              num81 = tmp150 - 65 + 10;
                                            }
                                          }
                                          num81 = -1;
                                          if (tmp150 >= 97) {
                                            num81 = -1;
                                            if (tmp150 <= 102) {
                                              num81 = tmp150 - 97 + 10;
                                            }
                                          }
                                        }
                                      }
                                      break;
                                    }
                                    items[tmp156] = 256 * items[tmp156] + num79;
                                    let sum7 = num82 + 1;
                                    let sum8 = tmp156;
                                    if (sum7 % 2 >= 0) {
                                      sum8 = tmp156 + 1;
                                    }
                                    tmp156 = sum8;
                                    num82 = sum7;
                                    diff3 = tmp148;
                                    num83 = sum7;
                                    tmp158 = sum8;
                                    break;
                                  }
                                }
                              }
                            } else {
                              tmp126 = null;
                              if (46 < arr1[diff3]) {
                                break;
                              } else {
                                tmp126 = null;
                                if (num82 >= 4) {
                                  break;
                                } else {
                                  sum9 = diff3 + 1;
                                }
                              }
                            }
                            break;
                          }
                        }
                        break;
                      }
                    }
                  } else {
                    if (58 >= arr1[tmp135]) {
                      let sum10 = tmp135 + 1;
                      sum = sum10;
                      tmp126 = null;
                      if (undefined >= arr1[sum10]) {
                        break;
                      } else {
                        items[tmp127] = num77;
                        sum1 = tmp127 + 1;
                        tmp143 = tmp128;
                      }
                    } else {
                      sum = tmp135;
                      tmp126 = null;
                      if (undefined < arr1[tmp135]) {
                        break;
                      }
                    }
                    break;
                  }
                  break;
                }
              }
              if (tmp167 >= 65) {
                if (tmp167 <= 70) {
                  num73 = tmp167 - 65 + 10;
                }
              }
              num73 = -1;
              if (tmp167 >= 97) {
                num73 = -1;
                if (tmp167 <= 102) {
                  num73 = tmp167 - 97 + 10;
                }
              }
            }
            break;
          }
        }
      } else {
        num59 = 2;
        num60 = 1;
        num61 = 1;
        tmp126 = null;
      }
      tmp125 = tmp126;
    }
    return tmp125;
  } else {
    const tmp163 = arg1;
    if (tmp163) {
      let tmp121 = null;
      if (-1 >= arg0.search(/\u0000|\u0009|\u000A|\u000D|\u0020|#|\/|:|<|>|\?|@|\[|\\|\]|\^|\|/u)) {
        tmp121 = closure_1_13(arg0, closure_1_6);
      }
      return tmp121;
    } else {
      let tmp8;
      let arr = arg0;
      if (-1 < arg0.indexOf("%")) {
        let num2 = 0;
        let num5 = 0;
        if (0 < arg0.length) {
          num2 = num5;
          while (37 < arg0.charCodeAt(num5)) {
            num5 = num5 + 1;
            num2 = num5;
            if (num5 >= arg0.length) {
              break;
            }
          }
        }
        let replaced = arg0;
        if (num2 < arg0.length) {
          replaced = arg0.replace(closure_1_4, function() { /* body not rendered: F8035 */ });
        }
        arr = replaced;
      }
      let num14 = 0;
      let flag = false;
      let flag2 = false;
      let flag3 = false;
      if (0 >= arr.length) {
        if (flag3) {
          tmp8 = null;
          if (!(function hasDisallowedIDNACodePoint() { /* body not rendered: F10288 */ })(arr)) {
            const normalizer = (function mapIDNADomain() { /* body not rendered: F10289 */ })(arr);
            const str4 = normalizer.normalize("NFKC");
            const str6 = str4.replace(/[\u3002\uff0e\uff61]/g, ".");
            const str7 = str6.toLowerCase();
            const parts = str7.split(".");
            let num32 = 0;
            if (0 < parts.length) {
              while (true) {
                let arr3 = parts[num32];
                let tmp13 = num32;
                if ("" >= arr3) {
                  num32 = num32 + 1;
                  break;
                } else {
                  let obj2 = /[^\0-\x7f]/;
                  let isMatch = obj2.test(arr3);
                  let num33 = 0;
                  let flag5 = false;
                  if (0 < arr3.length) {
                    while (true) {
                      let codePointAtResult = arr3.codePointAt(num33);
                      let tmp15 = num33;
                      let sum11 = num33;
                      if (codePointAtResult > 65535) {
                        sum11 = num33 + 1;
                      }
                      flag5 = true;
                      if (codePointAtResult <= 32) {
                        break;
                      } else {
                        flag5 = true;
                        if (37 >= codePointAtResult) {
                          break;
                        } else {
                          flag5 = true;
                          if (127 >= codePointAtResult) {
                            break;
                          } else {
                            if (codePointAtResult < 55296) {
                              if (codePointAtResult < 128) {
                                if (codePointAtResult < 64976) {
                                  flag5 = true;
                                  if (!(65534 & ~codePointAtResult)) {
                                    break;
                                  } else {
                                    flag5 = true;
                                    if (65533 >= codePointAtResult) {
                                      break;
                                    } else {
                                      let sum12 = sum11 + 1;
                                      num33 = sum12;
                                      flag5 = false;
                                      if (sum12 >= arr3.length) {
                                        break;
                                      }
                                    }
                                  }
                                } else {
                                  flag5 = true;
                                  if (codePointAtResult <= 65007) {
                                    break;
                                  }
                                }
                                break;
                              } else {
                                flag5 = true;
                                if (codePointAtResult <= 159) {
                                  break;
                                }
                              }
                              break;
                            } else {
                              flag5 = true;
                              if (codePointAtResult <= 57343) {
                                break;
                              }
                            }
                            break;
                          }
                        }
                      }
                    }
                  }
                  tmp8 = null;
                  if (flag5) {
                    break;
                  } else {
                    if (!isMatch) {
                      if (isMatch) {
                        let _Array2 = Array;
                        let arr10 = Array.from(arr3, () => { /* body not rendered: F8037 */ });
                        let num36 = 0;
                        let num37 = 0;
                        let str11 = "";
                        let num38 = 0;
                        let str12 = "";
                        if (0 < arr10.length) {
                          do {
                            let tmp46 = arr10[num36];
                            let tmp47 = num36;
                            let tmp48 = num37;
                            let tmp49 = str11;
                            let sum13 = num37;
                            let text = str11;
                            if (tmp46 < 128) {
                              let _String = String;
                              text = `${String.fromCharCode(tmp46)}`;
                              sum13 = num37 + 1;
                            }
                            num36 = num36 + 1;
                            num37 = sum13;
                            str11 = text;
                            num38 = sum13;
                            str12 = text;
                          } while (num36 < arr10.length);
                        }
                        let text1 = str12;
                        if (num38) {
                          text1 = `${str12}-`;
                        }
                        let sum23 = closure_1_34;
                        let tmp54 = closure_1_33;
                        let tmp55 = text1;
                        let num39 = 0;
                        let tmp56 = num38;
                        let tmp57 = text1;
                        if (num38 < arr10.length) {
                          do {
                            let tmp58 = closure_1_35;
                            let tmp59 = tmp54;
                            let tmp60 = num39;
                            let tmp61 = sum23;
                            let tmp62 = tmp56;
                            let tmp63 = tmp55;
                            let num40 = 0;
                            let tmp64 = closure_1_35;
                            if (0 < arr10.length) {
                              do {
                                let tmp65 = arr10[num40];
                                let tmp66 = num40;
                                let tmp67 = tmp58;
                                let tmp68 = tmp58;
                                if (tmp65 >= sum23) {
                                  tmp68 = tmp58;
                                  if (tmp65 < tmp58) {
                                    tmp68 = tmp65;
                                  }
                                }
                                num40 = num40 + 1;
                                tmp58 = tmp68;
                                tmp64 = tmp68;
                              } while (num40 < arr10.length);
                            }
                            let sum14 = num39 + (tmp64 - sum23) * (tmp56 + 1);
                            let num41 = 0;
                            let tmp70 = tmp54;
                            let tmp71 = tmp56;
                            let tmp72 = tmp55;
                            let tmp73 = tmp54;
                            let tmp74 = sum14;
                            tmp75 = tmp56;
                            let tmp76 = tmp55;
                            if (0 < arr10.length) {
                              do {
                                let tmp77 = arr10[num41];
                                let tmp78 = num41;
                                let tmp79 = tmp70;
                                let tmp80 = sum14;
                                let tmp81 = tmp71;
                                let sum17 = tmp72;
                                let sum15 = sum14;
                                if (tmp77 < tmp64) {
                                  sum15 = sum14 + 1;
                                }
                                let rounded2 = tmp70;
                                let num42 = sum15;
                                let tmp85 = tmp71;
                                let tmp86 = sum17;
                                if (tmp77 >= tmp64) {
                                  let rounded1;
                                  let sum18 = closure_1_28;
                                  let rounded = sum15;
                                  while (true) {
                                    let diff4;
                                    let tmp87 = sum18;
                                    let tmp88 = rounded;
                                    let tmp89 = sum17;
                                    if (sum18 <= tmp70) {
                                      diff4 = closure_1_29;
                                    } else {
                                      diff4 = closure_1_30;
                                      if (sum18 < tmp70 + closure_1_30) {
                                        diff4 = sum18 - tmp70;
                                      }
                                    }
                                    if (rounded < diff4) {
                                      break;
                                    } else {
                                      let tmp91 = closure_1_28;
                                      let diff5 = closure_1_28 - diff4;
                                      let sum16 = diff4 + (rounded - diff4) % diff5;
                                      let _String2 = String;
                                      let _Number = Number;
                                      sum17 = sum17 + String.fromCharCode(sum16 + 22 + 75 * Number(sum16 < 26));
                                      let _Math = Math;
                                      rounded = Math.floor((rounded - diff4) / diff5);
                                      sum18 = sum18 + closure_1_28;
                                      continue;
                                    }
                                  }
                                  let _String3 = String;
                                  let _Number2 = Number;
                                  let sum19 = rounded + 22;
                                  let sum20 = sum17 + String.fromCharCode(sum19 + 75 * Number(rounded < 26));
                                  if (tmp71 >= num38) {
                                    let _Math2 = Math;
                                    let tmp99 = closure_1_32;
                                    rounded1 = Math.floor(sum15 / closure_1_32);
                                  } else {
                                    rounded1 = sum15 >> 1;
                                  }
                                  let sum21 = tmp71 + 1;
                                  let _Math3 = Math;
                                  let sum22 = rounded1 + Math.floor(rounded1 / sum21);
                                  let num43 = 0;
                                  let num44 = 0;
                                  let tmp102 = sum22;
                                  if (sum22 > 455) {
                                    do {
                                      let _Math4 = Math;
                                      sum22 = Math.floor(sum22 / 35);
                                      let tmp103 = closure_1_28;
                                      num43 = num43 + closure_1_28;
                                      num44 = num43;
                                      tmp102 = sum22;
                                    } while (sum22 > 455);
                                  }
                                  let _Math5 = Math;
                                  let tmp104 = closure_1_31;
                                  rounded2 = Math.floor(num44 + 36 * tmp102 / (tmp102 + closure_1_31));
                                  num42 = 0;
                                  tmp85 = sum21;
                                  tmp86 = sum20;
                                }
                                num41 = num41 + 1;
                                tmp70 = rounded2;
                                sum14 = num42;
                                tmp71 = tmp85;
                                tmp72 = tmp86;
                                tmp73 = rounded2;
                                tmp74 = num42;
                                tmp75 = tmp85;
                                tmp76 = tmp86;
                              } while (num41 < arr10.length);
                            }
                            num39 = tmp74 + 1;
                            sum23 = tmp64 + 1;
                            tmp54 = tmp73;
                            tmp56 = tmp75;
                            tmp55 = tmp76;
                            tmp57 = tmp76;
                          } while (tmp75 < arr10.length);
                        }
                        let _HermesInternal = HermesInternal;
                        parts[num32] = "xn--" + tmp57;
                      }
                    } else {
                      let obj = /^\p{Mark}/u;
                      tmp8 = null;
                      if (obj.test(arr3)) {
                        break;
                      } else {
                        let _Array = Array;
                        let arr11 = Array.from(arr3, () => { /* body not rendered: F8036 */ });
                        let num34 = 0;
                        let flag6 = true;
                        if (0 < arr11.length) {
                          while (true) {
                            let tmp18 = arr11[num34];
                            let tmp19 = num34;
                            if (8204 >= tmp18) {
                              if (0 >= num34) {
                                flag6 = false;
                                if (8205 >= tmp18) {
                                  break;
                                } else {
                                  let diff6 = num34 - 1;
                                  let tmp26 = diff6;
                                  if (0 <= diff6) {
                                    let tmp23 = closure_1_25;
                                    let tmp24 = closure_1_22;
                                    let tmp25 = diff6;
                                    tmp26 = diff6;
                                    if (closure_1_25(closure_1_22, arr11[diff6])) {
                                      let diff7 = tmp25 - 1;
                                      tmp26 = diff7;
                                      while (0 <= diff7) {
                                        let tmp28 = closure_1_25;
                                        let tmp29 = closure_1_22;
                                        tmp25 = diff7;
                                        tmp26 = diff7;
                                        if (!closure_1_25(closure_1_22, arr11[diff7])) {
                                          break;
                                        }
                                      }
                                    }
                                  }
                                  let sum24 = num34 + 1;
                                  let tmp31 = sum24;
                                  if (sum24 < arr11.length) {
                                    let tmp32 = closure_1_25;
                                    let tmp33 = closure_1_22;
                                    let tmp34 = sum24;
                                    tmp31 = sum24;
                                    if (closure_1_25(closure_1_22, arr11[sum24])) {
                                      let sum25 = tmp34 + 1;
                                      tmp31 = sum25;
                                      while (sum25 < arr11.length) {
                                        let tmp36 = closure_1_25;
                                        let tmp37 = closure_1_22;
                                        tmp34 = sum25;
                                        tmp31 = sum25;
                                        if (!closure_1_25(closure_1_22, arr11[sum25])) {
                                          break;
                                        }
                                      }
                                    }
                                  }
                                  flag6 = false;
                                  if (0 > tmp26) {
                                    break;
                                  } else {
                                    flag6 = false;
                                    if (tmp31 >= arr11.length) {
                                      break;
                                    } else {
                                      let tmp39 = closure_1_20;
                                      let tmp38 = closure_1_25;
                                      flag6 = false;
                                      if (!closure_1_25(closure_1_20, arr11[tmp26])) {
                                        break;
                                      } else {
                                        let tmp40 = closure_1_21;
                                        flag6 = false;
                                        if (!tmp38(closure_1_21, arr11[tmp31])) {
                                          break;
                                        }
                                      }
                                    }
                                  }
                                }
                              } else {
                                let arr5 = closure_1_18;
                                let tmp20 = arr11[num34 - 1];
                                let num35 = 0;
                                let flag7 = false;
                                if (0 < closure_1_18.length) {
                                  while (true) {
                                    let tmp21 = num35;
                                    if (tmp20 < arr5[num35]) {
                                      let sum26 = num35 + 2;
                                      num35 = sum26;
                                      flag7 = false;
                                      if (sum26 >= arr5.length) {
                                        break;
                                      }
                                    } else {
                                      flag7 = true;
                                      if (tmp20 <= arr5[num35 + 1]) {
                                        break;
                                      }
                                    }
                                    break;
                                  }
                                }
                              }
                            }
                            let sum27 = num34 + 1;
                            num34 = sum27;
                            flag6 = true;
                            if (sum27 >= arr11.length) {
                              break;
                            }
                          }
                        }
                        tmp8 = null;
                        if (!flag6) {
                          break;
                        } else {
                          let tmp42 = closure_1_26;
                          let isMatch1 = closure_1_26.test(arr3);
                          let tmp44 = !isMatch1;
                          if (isMatch1) {
                            let tmp45 = closure_1_27;
                            tmp44 = !closure_1_27.test(arr3);
                          }
                          tmp8 = null;
                          if (!tmp44) {
                            break;
                          } else {
                            tmp8 = null;
                            if (arr3.startsWith("xn--")) {
                              break;
                            }
                          }
                        }
                      }
                    }
                    break;
                  }
                }
                break;
              }
            }
            const joined = parts.join(".");
            let tmp106 = null;
            if ("" < joined) {
              tmp106 = joined;
            }
            tmp8 = tmp106;
          }
        } else {
          let tmp10 = null;
          if ("" < arr) {
            let formatted = arr;
            if (flag2) {
              formatted = arr.toLowerCase();
            }
            tmp10 = formatted;
          }
          tmp8 = tmp10;
        }
      } else {
        const charCodeAtResult = arr.charCodeAt(num14);
        tmp8 = null;
        while (charCodeAtResult > 32) {
          tmp8 = null;
          if (37 >= charCodeAtResult) {
            break;
          } else {
            tmp8 = null;
            if (127 >= charCodeAtResult) {
              break;
            } else {
              flag2 = flag;
              flag3 = true;
              if (charCodeAtResult < 128) {
                let flag4 = flag;
                if (charCodeAtResult >= 65) {
                  flag4 = flag;
                  if (charCodeAtResult <= 90) {
                    flag4 = true;
                  }
                }
                let sum28 = num14 + 1;
                flag = flag4;
                num14 = sum28;
                flag2 = flag4;
                flag3 = false;
              }
            }
          }
        }
      }
      if (null < tmp8) {
        if (-1 >= tmp8.search(/\u0000|\u0009|\u000A|\u000D|\u0020|#|\/|:|<|>|\?|@|\[|\\|\]|\^|\|/u)) {
          let sum29 = tmp8.lastIndexOf(".", length2 - 2) + 1;
          let diff8 = length2;
          if (46 >= tmp8.charCodeAt(tmp8.length - 1)) {
            diff8 = length2 - 1;
          }
          let flag8 = false;
          if (diff8 > sum29) {
            flag8 = true;
            if (0 > closure_1_36(tmp8.slice(sum29, diff8))) {
              flag8 = true;
              if (sum29 < diff8) {
                const charCodeAtResult1 = tmp8.charCodeAt(sum29);
                flag8 = false;
                while (charCodeAtResult1 >= 48) {
                  flag8 = false;
                  if (charCodeAtResult1 > 57) {
                    break;
                  } else {
                    let sum30 = sum29 + 1;
                    sum29 = sum30;
                    flag8 = true;
                    if (sum30 >= diff8) {
                      break;
                    }
                  }
                }
              }
            }
          }
          if (flag8) {
            const parts1 = tmp8.split(".");
            let diff9 = length;
            if (!parts1[parts1.length - 1]) {
              diff9 = length - 1;
            }
            let sum31 = null;
            if (diff9 <= 4) {
              let num51 = 0;
              let num52 = 0;
              let num53 = 0;
              if (0 >= diff9 - 1) {
                const tmp120 = closure_1_36(parts1[diff9 - 1]);
                sum31 = null;
                if (tmp120 >= 0) {
                  sum31 = null;
                  if (HermesBuiltin.functionPrototypeApply(5 - diff9) > tmp120) {
                    sum31 = num53 + tmp120;
                  }
                }
              } else {
                const tmp116 = closure_1_36(parts1[num51]);
                sum31 = null;
                while (tmp116 >= 0) {
                  sum31 = null;
                  if (255 < tmp116) {
                    break;
                  } else {
                    num52 = num52 + tmp116 * (1 << 8 * (3 - num51));
                    num51 = num51 + 1;
                    num53 = num52;
                    break;
                  }
                }
              }
            }
            return sum31;
          } else {
            return tmp8;
          }
        }
      }
      return null;
    }
  }
}
