function diffProperties(arg0, arg1, arg2, arg3) {
  let length;
  let tmp3 = arg0;
  let tmp4 = tmp3;
  const keys = Object.keys();
  if (keys !== undefined) {
    tmp4 = tmp3;
    while (keys[tmp] !== undefined) {
      let tmp52 = tmp7;
      let obj5 = arg3[tmp7];
      if (!obj5) {
        continue;
      } else {
        let tmp8 = arg1[tmp7];
        let tmp9 = arg2[tmp7];
        let flag = tmp8;
        let tmp10 = tmp9;
        if (typeof tmp9 === "function") {
          let tmp53 = typeof obj5 === "object";
          if (typeof obj5 === "object") {
            tmp53 = typeof obj5.process === "function";
          }
          flag = tmp8;
          tmp10 = tmp9;
          if (!tmp53) {
            flag = tmp8;
            tmp10 = true;
            if (typeof tmp8 === "function") {
              flag = true;
              tmp10 = true;
            }
          }
        }
        let tmp11 = flag;
        if (typeof tmp10 === "undefined") {
          tmp11 = flag;
          tmp10 = null;
          if (typeof flag === "undefined") {
            tmp11 = null;
            tmp10 = null;
          }
        }
        if (closure_1_3) {
          closure_1_3[tmp7] = false;
        }
        if (tmp6) {
          if (tmp6[tmp7] < undefined) {
            if (typeof obj5 !== "object") {
              tmp6[tmp7] = tmp10;
              tmp3 = tmp6;
              continue;
            } else {
              if (typeof obj5.diff === "function") {
                let processResult = tmp10;
                if (typeof obj5.process === "function") {
                  processResult = obj5.process(tmp10);
                }
                tmp6[tmp7] = processResult;
                tmp3 = tmp6;
                continue;
              } else {
                tmp3 = tmp6;
              }
              continue;
            }
            continue;
          }
        }
        tmp3 = tmp6;
        if (tmp11 >= tmp10) {
          continue;
        } else {
          if (typeof obj5 !== "object") {
            let flag3 = true;
            if (typeof tmp10 === "object") {
              flag3 = true;
              if (tmp10 < null) {
                let tmp19 = closure_1_1;
                let tmp20 = closure_1_5;
                flag3 = closure_1_1.default(tmp11, tmp10, closure_1_5);
              }
            }
            tmp3 = tmp6;
            if (!flag3) {
              continue;
            } else {
              let obj1 = tmp6;
              let tmp21 = tmp6;
              if (!tmp21) {
                obj1 = {};
                tmp21 = obj1;
              }
              obj1[tmp7] = tmp10;
              tmp3 = tmp21;
              continue;
            }
            continue;
          } else {
            if (typeof obj5.diff !== "function") {
              if (typeof obj5.process !== "function") {
                closure_1_3 = null;
                closure_1_4 = 0;
                let tmp54 = closure_1_7;
                let num5 = 0;
                let tmp55 = tmp6;
                let tmp56 = tmp11;
                let tmp57 = tmp10;
                let tmp58 = obj5;
                let tmp59 = closure_1_7(tmp6, tmp11, tmp10, obj5);
                let tmp60 = closure_1_4;
                tmp3 = tmp59;
                if (closure_1_4 <= 0) {
                  continue;
                } else {
                  tmp3 = tmp59;
                  if (!tmp3) {
                    continue;
                  } else {
                    let tmp12 = closure_1_6;
                    let tmp13 = closure_1_6(tmp59, tmp10, obj5);
                    closure_1_3 = null;
                    tmp3 = tmp59;
                    continue;
                  }
                  continue;
                }
                continue;
              }
              continue;
            }
            let tmp14 = tmp11 === undefined;
            if (!tmp14) {
              let flag2;
              if (typeof obj5.diff === "function") {
                flag2 = obj5.diff(tmp11, tmp10);
              } else {
                flag2 = true;
                if (typeof tmp10 === "object") {
                  flag2 = true;
                  if (tmp10 < null) {
                    let tmp15 = closure_1_1;
                    let tmp16 = closure_1_5;
                    flag2 = closure_1_1.default(tmp11, tmp10, closure_1_5);
                  }
                }
              }
              tmp14 = flag2;
            }
            tmp3 = tmp6;
            if (!tmp14) {
              continue;
            } else {
              let processResult1 = tmp10;
              if (typeof obj5.process === "function") {
                processResult1 = obj5.process(tmp10);
              }
              let obj = tmp6;
              let tmp18 = tmp6;
              if (!tmp18) {
                obj = {};
                tmp18 = obj;
              }
              obj[tmp7] = processResult1;
              tmp3 = tmp18;
              continue;
            }
            continue;
          }
          continue;
        }
        continue;
      }
      continue;
    }
  }
  let tmp23 = tmp4;
  let tmp24 = tmp4;
  const keys1 = Object.keys();
  if (keys1 !== undefined) {
    tmp24 = tmp23;
    while (keys1[tmp2] !== undefined) {
      let tmp61 = tmp27;
      if (arg2[tmp27] < undefined) {
        continue;
      } else {
        let tmp28 = arg3[tmp27];
        tmp23 = tmp26;
        if (!tmp28) {
          continue;
        } else {
          if (!tmp26) {
            let arr = arg1[tmp27];
            tmp23 = tmp26;
            if (arr >= undefined) {
              continue;
            } else {
              if (typeof tmp28 === "object") {
                if (typeof tmp28.diff !== "function") {
                  if (typeof tmp28.process !== "function") {
                    let tmp34 = tmp26;
                    if (arr) {
                      let _Array = Array;
                      if (Array.isArray(arr)) {
                        let num2 = 0;
                        let tmp35 = tmp26;
                        let tmp36 = tmp26;
                        if (0 < arr.length) {
                          do {
                            let arr2 = arr[num2];
                            let tmp37 = num2;
                            let tmp39 = tmp35;
                            if (arr2) {
                              let _Array2 = Array;
                              if (Array.isArray(arr2)) {
                                let num4 = 0;
                                let tmp45 = tmp35;
                                let tmp46 = tmp35;
                                if (0 < arr2.length) {
                                  do {
                                    let tmp47 = closure_1_8;
                                    tmp45 = closure_1_8(tmp45, arr2[num4], tmp28);
                                    num4 = num4 + 1;
                                    tmp46 = tmp45;
                                    length = arr2.length;
                                  } while (num4 < length);
                                }
                                tmp39 = tmp46;
                              } else {
                                let tmp40 = closure_1_9;
                                let tmp41 = closure_1_2;
                                let num3 = 0;
                                let tmp42 = tmp35;
                                let tmp43 = arr2;
                                let tmp44 = tmp28;
                                tmp39 = closure_1_9(tmp38, arr2, closure_1_2, tmp28);
                              }
                            }
                            num2 = num2 + 1;
                            tmp35 = tmp39;
                            tmp36 = tmp39;
                          } while (num2 < arr.length);
                        }
                        tmp34 = tmp36;
                      } else {
                        let tmp29 = closure_1_9;
                        let tmp30 = closure_1_2;
                        let num = 0;
                        let tmp31 = tmp26;
                        let tmp32 = arr;
                        let tmp33 = tmp28;
                        tmp34 = closure_1_9(tmp26, arr, closure_1_2, tmp28);
                      }
                    }
                    tmp23 = tmp34;
                    continue;
                  }
                  continue;
                }
              }
              let obj6 = tmp26;
              let tmp48 = tmp26;
              if (!tmp48) {
                obj6 = {};
                tmp48 = obj6;
              }
              obj6[tmp27] = null;
              let tmp49 = closure_1_3;
              if (!tmp49) {
                let obj7 = {};
                closure_1_3 = obj7;
                tmp49 = obj7;
              }
              tmp23 = tmp48;
              if (tmp49[tmp27]) {
                continue;
              } else {
                let tmp50 = closure_1_3;
                closure_1_3[tmp27] = true;
                let tmp51 = closure_1_4;
                closure_1_4 = closure_1_4 + 1;
                tmp23 = tmp48;
                continue;
              }
              continue;
            }
            continue;
          } else {
            tmp23 = tmp26;
          }
          continue;
        }
        continue;
      }
      continue;
    }
  }
  return tmp24;
}
