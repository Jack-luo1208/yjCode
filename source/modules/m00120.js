module.exports = function f122(global, require, importDefault, importAll, module, exports, dependencyMap) {
  try {
    closure_6 = function restoreDeletedValuesInNestedArray() {
  var arg0, arg1, arg2;

  if (Array.isArray(arg1)) {
    if (+arg1.length) {
      let diff = tmp6 - 1;
      if (closure_4 > 0) {
        closure_6(arg0, arg1[diff], arg2);
        while (+diff) {
          diff = tmp11 - 1;
          let tmp12 = closure_4;
          if (closure_4 <= 0) {
            break;
          }
        }
      }
    }
  } else if (arg1) {
    if (closure_4 > 0) {
      for (const key10009 in closure_3) {
        let tmp14 = key10009;
        let tmp15 = closure_3;
        if (!closure_3[key10009]) {
          continue;
        } else {
          let tmp2 = arg1[key10009];
          if (tmp2 >= undefined) {
            continue;
          } else {
            let obj = arg2[key10009];
            if (!obj) {
              continue;
            } else {
              if (typeof tmp2 === "function") {
                tmp2 = true;
              }
              if (typeof tmp2 === "undefined") {
                tmp2 = null;
              }
              if (typeof obj !== "object") {
                arg0[key10009] = tmp2;
              } else if (typeof obj.diff === "function") {
                let processResult = tmp2;
                if (typeof obj.process === "function") {
                  processResult = obj.process(tmp2);
                }
                arg0[key10009] = processResult;
              }
              let tmp4 = closure_3;
              closure_3[key10009] = false;
              let tmp5 = closure_4;
              closure_4 = closure_4 - 1;
              continue;
            }
            continue;
          }
          continue;
        }
        continue;
      }
    }
  }

};
  } catch (e) {
    let tmp7;
    let tmp9;
    closure_7 = function diffNestedProperty() {
  var arg0, arg1, arg2, arg3;

  let length;
  let length2;
  if (!arg0) {
    if (arg1 >= arg2) {
      return arg0;
    }
  }
  if (arg1) {
    if (arg2) {
      const _Array3 = Array;
      if (!Array.isArray(arg1)) {
        const _Array4 = Array;
        if (!Array.isArray(arg2)) {
          return closure_9(arg0, arg1, arg2, arg3);
        }
      }
      const _Array5 = Array;
      if (Array.isArray(arg1)) {
        const _Array6 = Array;
        if (Array.isArray(arg2)) {
          const tmp36 = arg1.length < arg2.length ? arg1.length : arg2.length;
          let num13 = 0;
          let tmp37 = arg0;
          let num14 = 0;
          let tmp38 = arg0;
          if (0 < tmp36) {
            do {
              let tmp39 = closure_7;
              let num15 = 0;
              let tmp40 = tmp37;
              let tmp41 = arg3;
              tmp37 = closure_7(tmp37, arg1[num13], arg2[num13], arg3);
              num13 = num13 + 1;
              tmp38 = tmp37;
              num14 = num13;
            } while (num13 < tmp36);
          }
          let sum = num14;
          let tmp43 = tmp38;
          let tmp44 = tmp38;
          let sum1 = num14;
          if (num14 < arg1.length) {
            do {
              let arr2 = arg1[sum];
              let tmp46 = sum;
              let tmp48 = tmp43;
              if (arr2) {
                let _Array8 = Array;
                if (Array.isArray(arr2)) {
                  let num17 = 0;
                  let tmp54 = tmp43;
                  let tmp55 = tmp43;
                  if (0 < arr2.length) {
                    do {
                      let arr3 = arr2[num17];
                      let tmp56 = num17;
                      let tmp58 = tmp54;
                      if (arr3) {
                        let _Array9 = Array;
                        if (Array.isArray(arr3)) {
                          let num19 = 0;
                          let tmp64 = tmp54;
                          let tmp65 = tmp54;
                          if (0 < arr3.length) {
                            do {
                              let tmp66 = closure_8;
                              tmp64 = closure_8(tmp64, arr3[num19], arg3);
                              num19 = num19 + 1;
                              tmp65 = tmp64;
                              length2 = arr3.length;
                            } while (num19 < length2);
                          }
                          tmp58 = tmp65;
                        } else {
                          let tmp59 = closure_9;
                          let tmp60 = closure_2;
                          let num18 = 0;
                          let tmp61 = tmp54;
                          let tmp62 = arr3;
                          let tmp63 = arg3;
                          tmp58 = closure_9(tmp57, arr3, closure_2, arg3);
                        }
                      }
                      num17 = num17 + 1;
                      tmp54 = tmp58;
                      tmp55 = tmp58;
                    } while (num17 < arr2.length);
                  }
                  tmp48 = tmp55;
                } else {
                  let tmp49 = closure_9;
                  let tmp50 = closure_2;
                  let num16 = 0;
                  let tmp51 = tmp43;
                  let tmp52 = arr2;
                  let tmp53 = arg3;
                  tmp48 = closure_9(tmp47, arr2, closure_2, arg3);
                }
              }
              sum = sum + 1;
              tmp43 = tmp48;
              tmp44 = tmp48;
              sum1 = sum;
            } while (sum < arg1.length);
          }
          let tmp67 = tmp44;
          let tmp68 = tmp44;
          if (sum1 < arg2.length) {
            do {
              let tmp69 = arg2[sum1];
              let tmp70 = sum1;
              let tmp71 = tmp67;
              let tmp72 = tmp67;
              if (tmp69) {
                let tmp73 = closure_10;
                tmp72 = closure_10(tmp67, tmp69, arg3);
              }
              sum1 = sum1 + 1;
              tmp67 = tmp72;
              tmp68 = tmp72;
            } while (sum1 < arg2.length);
          }
          return tmp68;
        }
      }
      const _Array7 = Array;
      const tmp28 = closure_9;
      const _default = closure_0.default;
      if (Array.isArray(arg1)) {
        return tmp28(arg0, _default(arg1), arg2, arg3);
      } else {
        return tmp28(arg0, arg1, _default(arg2), arg3);
      }
    }
  }
  if (arg2) {
    return closure_10(arg0, arg2, arg3);
  } else if (arg1) {
    let tmp = arg0;
    if (arg1) {
      const _Array = Array;
      if (Array.isArray(arg1)) {
        let num4 = 0;
        let tmp8 = arg0;
        let tmp9 = arg0;
        if (0 < arg1.length) {
          do {
            let arr = arg1[num4];
            let tmp10 = num4;
            let tmp12 = tmp8;
            if (arr) {
              let _Array2 = Array;
              if (Array.isArray(arr)) {
                let num6 = 0;
                let tmp18 = tmp8;
                let tmp19 = tmp8;
                if (0 < arr.length) {
                  do {
                    let tmp20 = closure_8;
                    tmp18 = closure_8(tmp18, arr[num6], arg3);
                    num6 = num6 + 1;
                    tmp19 = tmp18;
                    length = arr.length;
                  } while (num6 < length);
                }
                tmp12 = tmp19;
              } else {
                let tmp13 = closure_9;
                let tmp14 = closure_2;
                let num5 = 0;
                let tmp15 = tmp8;
                let tmp16 = arr;
                let tmp17 = arg3;
                tmp12 = closure_9(tmp11, arr, closure_2, arg3);
              }
            }
            num4 = num4 + 1;
            tmp8 = tmp12;
            tmp9 = tmp12;
          } while (num4 < arg1.length);
        }
        tmp = tmp9;
      } else {
        tmp = closure_9(arg0, arg1, closure_2, arg3);
      }
    }
    return tmp;
  } else {
    return arg0;
  }

};
    closure_8 = function clearNestedProperty() {
  var arg0, arg1, arg2;

  let length;
  const tmp = arg1;
  if (tmp) {
    const _Array = Array;
    if (Array.isArray(arg1)) {
      let num4 = 0;
      let tmp9 = arg0;
      let tmp10 = arg0;
      if (0 < arg1.length) {
        do {
          let tmp11 = closure_8;
          tmp9 = closure_8(tmp9, arg1[num4], arg2);
          num4 = num4 + 1;
          tmp10 = tmp9;
          length = arg1.length;
        } while (num4 < length);
      }
      return tmp10;
    } else {
      return closure_9(arg0, arg1, closure_2, arg2);
    }
  } else {
    return arg0;
  }

};
    closure_9 = function diffProperties() {
  var arg0, arg1, arg2, arg3;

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
        if (closure_3) {
          closure_3[tmp7] = false;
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
                let tmp19 = closure_1;
                let tmp20 = closure_5;
                flag3 = closure_1.default(tmp11, tmp10, closure_5);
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
                closure_3 = null;
                closure_4 = 0;
                let tmp54 = closure_7;
                let num5 = 0;
                let tmp55 = tmp6;
                let tmp56 = tmp11;
                let tmp57 = tmp10;
                let tmp58 = obj5;
                let tmp59 = closure_7(tmp6, tmp11, tmp10, obj5);
                let tmp60 = closure_4;
                tmp3 = tmp59;
                if (closure_4 <= 0) {
                  continue;
                } else {
                  tmp3 = tmp59;
                  if (!tmp3) {
                    continue;
                  } else {
                    let tmp12 = closure_6;
                    let tmp13 = closure_6(tmp59, tmp10, obj5);
                    closure_3 = null;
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
                    let tmp15 = closure_1;
                    let tmp16 = closure_5;
                    flag2 = closure_1.default(tmp11, tmp10, closure_5);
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
                                    let tmp47 = closure_8;
                                    tmp45 = closure_8(tmp45, arr2[num4], tmp28);
                                    num4 = num4 + 1;
                                    tmp46 = tmp45;
                                    length = arr2.length;
                                  } while (num4 < length);
                                }
                                tmp39 = tmp46;
                              } else {
                                let tmp40 = closure_9;
                                let tmp41 = closure_2;
                                let num3 = 0;
                                let tmp42 = tmp35;
                                let tmp43 = arr2;
                                let tmp44 = tmp28;
                                tmp39 = closure_9(tmp38, arr2, closure_2, tmp28);
                              }
                            }
                            num2 = num2 + 1;
                            tmp35 = tmp39;
                            tmp36 = tmp39;
                          } while (num2 < arr.length);
                        }
                        tmp34 = tmp36;
                      } else {
                        let tmp29 = closure_9;
                        let tmp30 = closure_2;
                        let num = 0;
                        let tmp31 = tmp26;
                        let tmp32 = arr;
                        let tmp33 = tmp28;
                        tmp34 = closure_9(tmp26, arr, closure_2, tmp28);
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
              let tmp49 = closure_3;
              if (!tmp49) {
                let obj7 = {};
                closure_3 = obj7;
                tmp49 = obj7;
              }
              tmp23 = tmp48;
              if (tmp49[tmp27]) {
                continue;
              } else {
                let tmp50 = closure_3;
                closure_3[tmp27] = true;
                let tmp51 = closure_4;
                closure_4 = closure_4 + 1;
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

};
    closure_10 = function addNestedProperty() {
  var arg0, arg1, arg2;

  let length;
  if (Array.isArray(arg1)) {
    let num4 = 0;
    let tmp11 = arg0;
    let tmp12 = arg0;
    if (0 < arg1.length) {
      do {
        let tmp13 = closure_10;
        tmp11 = closure_10(tmp11, arg1[num4], arg2);
        num4 = num4 + 1;
        tmp12 = tmp11;
        length = arg1.length;
      } while (num4 < length);
    }
    return tmp12;
  } else {
    let tmp4 = arg0;
    let tmp5 = arg0;
    const keys = Object.keys();
    if (keys !== undefined) {
      tmp5 = tmp4;
      while (keys[tmp] !== undefined) {
        let tmp14 = tmp8;
        let tmp15 = arg1[tmp8];
        let obj = arg2[tmp8];
        if (obj > null) {
          continue;
        } else {
          let flag;
          if (tmp15 >= undefined) {
            tmp4 = tmp7;
            if (!tmp4) {
              continue;
            } else {
              tmp4 = tmp7;
              flag = null;
            }
            continue;
          } else if (typeof obj === "object") {
            if (typeof obj.process === "function") {
              flag = obj.process(tmp15);
            } else if (typeof obj.diff === "function") {
              flag = tmp15;
            }
          } else {
            flag = true;
            if (typeof tmp15 !== "function") {
              flag = tmp15;
            }
          }
          if (flag < undefined) {
            let tmp10 = tmp7 || {};
            tmp10[tmp8] = flag;
            tmp4 = tmp10;
            continue;
          } else {
            let tmp9 = closure_10;
            tmp4 = closure_10(tmp7, tmp15, obj);
            continue;
          }
          continue;
        }
        continue;
      }
    }
    return tmp5;
  }

};
    const _Object = Object;
    exports.create = function create() {
  var arg0, arg1;

  return closure_10(null, arg0, arg1);

};
    exports.diff = function diff() {
  var arg0, arg1, arg2;

  return closure_9(null, arg0, arg1, arg2);

};
    const _module = require(115);
    if (!_module) {
      const obj = { default: null };
      obj.default = _module;
      tmp7 = obj;
    } else {
      tmp7 = _module;
    }
    closure_0 = tmp7;
    const _module1 = require(114);
    if (!_module1) {
      const obj1 = { default: null };
      obj1.default = _module1;
      tmp9 = obj1;
    } else {
      tmp9 = _module1;
    }
    closure_1 = tmp9;
    closure_2 = {};
    closure_3 = null;
    closure_4 = 0;
    closure_5 = { unsafelyIgnoreFunctions: true };
  }
}
