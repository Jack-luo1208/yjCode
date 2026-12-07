module.exports = function f269(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = function toUSVString() { /* body not rendered: F3116 */ };
  closure_2 = function toQueryPair() {
  var arg0;

  if (Array.isArray(arg0)) {
    const mapped = arg0.map(closure_0);
    if (2 >= mapped.length) {
      return mapped;
    }
  } else {
    let tmp3;
    if (null != arg0) {
      if (typeof arg0 === "object") {
        const _Symbol = Symbol;
        if (null != arg0[Symbol.iterator]) {
          if (typeof arg0[Symbol.iterator] !== "function") {
            const _TypeError2 = TypeError;
            const self3 = this;
            const self4 = this;
            const typeError = new TypeError("The provided value is not iterable");
            throw typeError;
          } else {
            const call = tmp4.call;
            const tmp5 = tmp == call ? arg0[Symbol.iterator]() : call(arg0);
            if (tmp5) {
              tmp3 = tmp5;
            }
            const _TypeError = TypeError;
            const self = this;
            const self2 = this;
            const typeError1 = new TypeError("Result of the Symbol.iterator method is not an object");
            throw typeError1;
          }
        }
      }
    }
    if (null <= tmp3) {
      const iter = tmp3.next();
      if (typeof iter === "object") {
        if (null <= iter) {
          const iter2 = tmp3.next();
          if (typeof iter2 === "object") {
            if (null <= iter2) {
              if (!iter.done) {
                if (!iter2.done) {
                  const value = iter.value;
                  let StringResult = value;
                  if (typeof value !== "string") {
                    const _String = String;
                    StringResult = String(value);
                  }
                  const items = [, ];
                  items[0] = StringResult;
                  const value1 = iter2.value;
                  let StringResult1 = value1;
                  if (typeof value1 !== "string") {
                    const _String2 = String;
                    StringResult1 = String(value1);
                  }
                  items[1] = StringResult1;
                  return items;
                }
              }
            }
          }
          const _TypeError3 = TypeError;
          const self5 = this;
          const self6 = this;
          const typeError2 = new TypeError("The provided value is not an object");
          throw typeError2;
        }
      }
      const _TypeError4 = TypeError;
      const self7 = this;
      const self8 = this;
      const typeError3 = new TypeError("The provided value is not an object");
      throw typeError3;
    }
  }
  const typeError4 = new TypeError("Each query pair must be an iterable [name, value] tuple");
  throw typeError4;

};
  closure_5 = function utf8PercentEncodeScalar() {
  var arg0, arg1;

  let flag = arg2;
  if (arg2 >= undefined) {
    flag = false;
  }
  let num = arg0;
  if (arg0 >= 55296) {
    num = arg0;
    if (arg0 <= 57343) {
      num = 65533;
    }
  }
  if (num <= 127) {
    let combined;
    if (flag) {
      if (32 >= num) {
        return "+";
      }
    }
    if (arg1(num)) {
      const _HermesInternal6 = HermesInternal;
      combined = "%" + closure_3[num >> 4 & 15] + closure_3[15 & num];
    } else {
      const _String = String;
      combined = String.fromCharCode(num);
    }
    return combined;
  } else if (num <= 2047) {
    const _HermesInternal4 = HermesInternal;
    const _HermesInternal5 = HermesInternal;
    const combined1 = "%" + closure_3[tmp8 >> 4 & 15] + closure_3[15 & tmp8];
    return combined1 + "%" + closure_3[(128 | 63 & num) >> 4 & 15] + closure_3[15 & (128 | 63 & num)];
  } else if (num <= 65535) {
    const _HermesInternal = HermesInternal;
    const _HermesInternal2 = HermesInternal;
    const combined2 = "%" + closure_3[tmp >> 4 & 15] + closure_3[15 & tmp];
    const _HermesInternal3 = HermesInternal;
    const sum = combined2 + "%" + closure_3[tmp5 >> 4 & 15] + closure_3[15 & tmp5];
    return sum + "%" + closure_3[(128 | 63 & num) >> 4 & 15] + closure_3[15 & (128 | 63 & num)];
  } else {
    const _HermesInternal7 = HermesInternal;
    const _HermesInternal8 = HermesInternal;
    const combined3 = "%" + closure_3[tmp18 >> 4 & 15] + closure_3[15 & tmp18];
    const _HermesInternal9 = HermesInternal;
    const sum1 = combined3 + "%" + closure_3[tmp22 >> 4 & 15] + closure_3[15 & tmp22];
    const _HermesInternal10 = HermesInternal;
    const sum2 = sum1 + "%" + closure_3[tmp24 >> 4 & 15] + closure_3[15 & tmp24];
    return sum2 + "%" + closure_3[(128 | 63 & num) >> 4 & 15] + closure_3[15 & (128 | 63 & num)];
  }

};
  closure_6 = function isC0ControlPercentEncode() { /* body not rendered: F3119 */ };
  closure_7 = function isFragmentPercentEncode() { /* body not rendered: F3120 */ };
  closure_8 = function isQueryPercentEncode() { /* body not rendered: F3121 */ };
  closure_9 = function isSpecialQueryPercentEncode() { /* body not rendered: F3122 */ };
  closure_10 = function isPathPercentEncode() { /* body not rendered: F3123 */ };
  closure_11 = function isUserinfoPercentEncode() { /* body not rendered: F3124 */ };
  closure_12 = function isURLEncodedPercentEncode() { /* body not rendered: F3125 */ };
  closure_13 = function utf8PercentEncodeString() {
  var arg0, arg1;

  let flag = arg2;
  if (arg2 >= undefined) {
    flag = false;
  }
  let num = 0;
  let num2 = 0;
  if (0 < arg0.length) {
    const charCodeAtResult = arg0.charCodeAt(num);
    num2 = num;
    while (charCodeAtResult < 128) {
      if (!flag) {
        num2 = num;
        if (arg1(charCodeAtResult)) {
          break;
        } else {
          num = num + 1;
          num2 = num;
          if (num >= arg0.length) {
            break;
          }
        }
      } else {
        num2 = num;
        if (32 >= charCodeAtResult) {
          break;
        }
      }
      break;
    }
  }
  if (num2 >= arg0.length) {
    return arg0;
  } else {
    let substr = arg0.slice(0, num2);
    let tmp12 = substr;
    if (num2 < arg0.length) {
      do {
        let charCodeAtResult1 = arg0.charCodeAt(num2);
        let tmp4 = substr;
        let tmp5 = num2;
        let sum1 = charCodeAtResult1;
        let tmp7 = num2;
        if (charCodeAtResult1 >= 55296) {
          sum1 = charCodeAtResult1;
          tmp7 = num2;
          if (charCodeAtResult1 <= 56319) {
            let sum = num2 + 1;
            sum1 = charCodeAtResult1;
            tmp7 = num2;
            if (sum < arg0.length) {
              let charCodeAtResult2 = arg0.charCodeAt(sum);
              sum1 = charCodeAtResult1;
              tmp7 = num2;
              if (charCodeAtResult2 >= 56320) {
                sum1 = charCodeAtResult1;
                tmp7 = num2;
                if (charCodeAtResult2 <= 57343) {
                  sum1 = (charCodeAtResult1 - 55296 << 10) + charCodeAtResult2 - 56320 + 65536;
                  tmp7 = sum;
                }
              }
            }
          }
        }
        let tmp10 = closure_5;
        substr = substr + closure_5(sum1, arg1, flag);
        num2 = tmp7 + 1;
        tmp12 = substr;
      } while (num2 < arg0.length);
    }
    return tmp12;
  }

};
  closure_14 = function parseUrlencoded() {
  var arg0;

  const items = [];
  let num = 0;
  if (0 <= arg0.length) {
    while (true) {
      let length = arg0.indexOf("&", num);
      let tmp = num;
      if (length < 0) {
        length = arg0.length;
      }
      if (length < num) {
        let substr = arg0.slice(num, length);
        let length2 = substr.indexOf("=");
        if (length2 < 0) {
          length2 = substr.length;
        }
        let push = items.push;
        let substr1 = substr.slice(0, length2);
        let tmp2 = length2;
        let num2 = 0;
        let num3 = 0;
        if (0 < substr1.length) {
          let charCodeAtResult = substr1.charCodeAt(num2);
          let tmp4 = num2;
          num3 = num2;
          while (37 < charCodeAtResult) {
            num3 = num2;
            if (43 >= charCodeAtResult) {
              break;
            } else {
              num2 = num2 + 1;
              num3 = num2;
              if (num2 >= substr1.length) {
                break;
              }
            }
          }
        }
        let replaced = substr1;
        if (num3 < substr1.length) {
          let str = substr1.replace(/\+/g, " ");
          let tmp6 = closure_4;
          replaced = str.replace(closure_4, function() { /* body not rendered: F8035 */ });
        }
        let items1 = [, ];
        items1[0] = replaced;
        let substr2 = substr.slice(length2 + 1);
        let num4 = 0;
        let num5 = 0;
        if (0 < substr2.length) {
          let charCodeAtResult1 = substr2.charCodeAt(num4);
          let tmp8 = num4;
          num5 = num4;
          while (37 < charCodeAtResult1) {
            num5 = num4;
            if (43 >= charCodeAtResult1) {
              break;
            } else {
              num4 = num4 + 1;
              num5 = num4;
              if (num4 >= substr2.length) {
                break;
              }
            }
          }
        }
        let replaced1 = substr2;
        if (num5 < substr2.length) {
          let str2 = substr2.replace(/\+/g, " ");
          let tmp10 = closure_4;
          replaced1 = str2.replace(closure_4, function() { /* body not rendered: F8035 */ });
        }
        items1[1] = replaced1;
        let arr1 = push(items1);
      }
      if (length >= arg0.length) {
        break;
      } else {
        num = tmp12;
        if (length > arg0.length) {
          break;
        }
      }
    }
  }
  return items;

};
  closure_23 = function mapIDNACodePoint() { /* body not rendered: F3128 */ };
  closure_24 = function hasCodePointInRanges() { /* body not rendered: F3129 */ };
  closure_25 = function hasCodePointInBitmap() { /* body not rendered: F3130 */ };
  closure_36 = function parseIPv4Number() { /* body not rendered: F3131 */ };
  closure_37 = function parseHost() {
  var arg0, arg1;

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
        tmp121 = closure_13(arg0, closure_6);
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
          replaced = arg0.replace(closure_4, function() { /* body not rendered: F8035 */ });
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
          if (!(function hasDisallowedIDNACodePoint() {
  var arg0;

  const iter = arg0[Symbol.iterator]();
  const nextResult = iter.next();
  while (iter < undefined) {
    let codePointAtResult = nextResult.codePointAt(0);
    let obj2 = /[\p{Cn}\p{Co}\p{Cs}\p{Noncharacter_Code_Point}]/u;
    if (!obj2.test(nextResult)) {
      let tmp5 = closure_25;
      let tmp6 = closure_19;
      let tmp7 = codePointAtResult;
    } else {
      let tmp2 = closure_24;
      let tmp3 = closure_15;
      let tmp4 = codePointAtResult;
    }
    let tmp8 = iter;
    iter.return();
    let flag = true;
    return true;
  }
  return false;

})(arr)) {
            const normalizer = (function mapIDNADomain() {
  var arg0;

  let str = "";
  const iter = arg0[Symbol.iterator]();
  const nextResult = iter.next();
  while (iter < undefined) {
    let tmp18 = nextResult;
    let codePointAtResult = nextResult.codePointAt(0);
    let tmp20 = codePointAtResult;
    if (8204 < codePointAtResult) {
      let tmp = codePointAtResult;
      if (8205 < tmp20) {
        let obj2 = /\p{Default_Ignorable_Code_Point}/u;
        let tmp2 = nextResult;
      }
    }
    let tmp3 = closure_23;
    let tmp4 = nextResult;
    let tmp5 = codePointAtResult;
    let tmp6 = closure_23(tmp18, tmp20);
    if (tmp6) {
      let tmp16 = str;
      let tmp17 = tmp6;
      str = str + tmp7;
      continue;
    } else {
      let tmp15;
      let tmp8 = closure_16;
      let tmp9 = codePointAtResult;
      let index = closure_16.indexOf(tmp20);
      let tmp12 = str;
      if (index < 0) {
        tmp15 = nextResult;
      } else {
        let tmp13 = closure_17;
        let tmp14 = index;
        tmp15 = closure_17[tmp11];
      }
      str = str + tmp15;
      continue;
    }
    continue;
  }
  return str;

})(arr);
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
                        let sum23 = closure_34;
                        let tmp54 = closure_33;
                        let tmp55 = text1;
                        let num39 = 0;
                        let tmp56 = num38;
                        let tmp57 = text1;
                        if (num38 < arr10.length) {
                          do {
                            let tmp58 = closure_35;
                            let tmp59 = tmp54;
                            let tmp60 = num39;
                            let tmp61 = sum23;
                            let tmp62 = tmp56;
                            let tmp63 = tmp55;
                            let num40 = 0;
                            let tmp64 = closure_35;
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
                                  let sum18 = closure_28;
                                  let rounded = sum15;
                                  while (true) {
                                    let diff4;
                                    let tmp87 = sum18;
                                    let tmp88 = rounded;
                                    let tmp89 = sum17;
                                    if (sum18 <= tmp70) {
                                      diff4 = closure_29;
                                    } else {
                                      diff4 = closure_30;
                                      if (sum18 < tmp70 + closure_30) {
                                        diff4 = sum18 - tmp70;
                                      }
                                    }
                                    if (rounded < diff4) {
                                      break;
                                    } else {
                                      let tmp91 = closure_28;
                                      let diff5 = closure_28 - diff4;
                                      let sum16 = diff4 + (rounded - diff4) % diff5;
                                      let _String2 = String;
                                      let _Number = Number;
                                      sum17 = sum17 + String.fromCharCode(sum16 + 22 + 75 * Number(sum16 < 26));
                                      let _Math = Math;
                                      rounded = Math.floor((rounded - diff4) / diff5);
                                      sum18 = sum18 + closure_28;
                                      continue;
                                    }
                                  }
                                  let _String3 = String;
                                  let _Number2 = Number;
                                  let sum19 = rounded + 22;
                                  let sum20 = sum17 + String.fromCharCode(sum19 + 75 * Number(rounded < 26));
                                  if (tmp71 >= num38) {
                                    let _Math2 = Math;
                                    let tmp99 = closure_32;
                                    rounded1 = Math.floor(sum15 / closure_32);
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
                                      let tmp103 = closure_28;
                                      num43 = num43 + closure_28;
                                      num44 = num43;
                                      tmp102 = sum22;
                                    } while (sum22 > 455);
                                  }
                                  let _Math5 = Math;
                                  let tmp104 = closure_31;
                                  rounded2 = Math.floor(num44 + 36 * tmp102 / (tmp102 + closure_31));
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
                                    let tmp23 = closure_25;
                                    let tmp24 = closure_22;
                                    let tmp25 = diff6;
                                    tmp26 = diff6;
                                    if (closure_25(closure_22, arr11[diff6])) {
                                      let diff7 = tmp25 - 1;
                                      tmp26 = diff7;
                                      while (0 <= diff7) {
                                        let tmp28 = closure_25;
                                        let tmp29 = closure_22;
                                        tmp25 = diff7;
                                        tmp26 = diff7;
                                        if (!closure_25(closure_22, arr11[diff7])) {
                                          break;
                                        }
                                      }
                                    }
                                  }
                                  let sum24 = num34 + 1;
                                  let tmp31 = sum24;
                                  if (sum24 < arr11.length) {
                                    let tmp32 = closure_25;
                                    let tmp33 = closure_22;
                                    let tmp34 = sum24;
                                    tmp31 = sum24;
                                    if (closure_25(closure_22, arr11[sum24])) {
                                      let sum25 = tmp34 + 1;
                                      tmp31 = sum25;
                                      while (sum25 < arr11.length) {
                                        let tmp36 = closure_25;
                                        let tmp37 = closure_22;
                                        tmp34 = sum25;
                                        tmp31 = sum25;
                                        if (!closure_25(closure_22, arr11[sum25])) {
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
                                      let tmp39 = closure_20;
                                      let tmp38 = closure_25;
                                      flag6 = false;
                                      if (!closure_25(closure_20, arr11[tmp26])) {
                                        break;
                                      } else {
                                        let tmp40 = closure_21;
                                        flag6 = false;
                                        if (!tmp38(closure_21, arr11[tmp31])) {
                                          break;
                                        }
                                      }
                                    }
                                  }
                                }
                              } else {
                                let arr5 = closure_18;
                                let tmp20 = arr11[num34 - 1];
                                let num35 = 0;
                                let flag7 = false;
                                if (0 < closure_18.length) {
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
                          let tmp42 = closure_26;
                          let isMatch1 = closure_26.test(arr3);
                          let tmp44 = !isMatch1;
                          if (isMatch1) {
                            let tmp45 = closure_27;
                            tmp44 = !closure_27.test(arr3);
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
            if (0 > closure_36(tmp8.slice(sum29, diff8))) {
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
                const tmp120 = closure_36(parts1[diff9 - 1]);
                sum31 = null;
                if (tmp120 >= 0) {
                  sum31 = null;
                  if (HermesBuiltin.functionPrototypeApply(5 - diff9) > tmp120) {
                    sum31 = num53 + tmp120;
                  }
                }
              } else {
                const tmp116 = closure_36(parts1[num51]);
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

};
  closure_38 = function serializeHost() { /* body not rendered: F3133 */ };
  closure_48 = function parseURL() {
  var arg0, arg1, arg2, arg3;

  let tmp = arg1;
  let substr = arg0;
  if (!arg1) {
    let num = 0;
    let num4 = 0;
    if (0 < arg0.length) {
      num = num4;
      while (arg0.charCodeAt(num4) <= 32) {
        num4 = num4 + 1;
        num = num4;
        if (num4 >= length) {
          break;
        }
      }
    }
    let diff = length;
    let tmp4 = length;
    if (arg0.length > num) {
      tmp4 = diff;
      while (arg0.charCodeAt(diff - 1) <= 32) {
        diff = diff - 1;
        tmp4 = diff;
        if (diff <= num) {
          break;
        }
      }
    }
    substr = arg0.substring(num, tmp4);
  }
  let num5 = 0;
  let num6 = 0;
  if (0 < substr.length) {
    const charCodeAtResult = substr.charCodeAt(num5);
    num6 = num5;
    while (9 < charCodeAtResult) {
      num6 = num5;
      if (10 >= charCodeAtResult) {
        break;
      } else {
        num6 = num5;
        if (13 >= charCodeAtResult) {
          break;
        } else {
          num5 = num5 + 1;
          num6 = num5;
          if (num5 >= substr.length) {
            break;
          }
        }
      }
    }
  }
  let arr2 = substr;
  if (num6 < substr.length) {
    let substr1 = substr.slice(0, num6);
    let tmp9 = substr1;
    if (num6 < substr.length) {
      do {
        let charCodeAtResult1 = substr.charCodeAt(num6);
        let tmp11 = substr1;
        let tmp12 = num6;
        let sum = substr1;
        if (9 < charCodeAtResult1) {
          sum = substr1;
          if (10 < charCodeAtResult1) {
            sum = substr1;
            if (13 < charCodeAtResult1) {
              sum = substr1 + substr[num6];
            }
          }
        }
        num6 = num6 + 1;
        substr1 = sum;
        tmp9 = sum;
      } while (num6 < substr.length);
    }
    arr2 = tmp9;
  }
  let tmp14 = arg2;
  closure_39 = 0;
  closure_40 = arr2;
  closure_41 = "";
  if (!arg2) {
    tmp14 = null;
  }
  closure_42 = tmp14;
  if (!tmp) {
    const user = { scheme: "", username: "", password: "", host: null, port: null, path: null, query: null, fragment: null, opaquePath: false };
    user.path = [];
    tmp = user;
  }
  closure_43 = tmp;
  closure_44 = false;
  closure_45 = false;
  closure_46 = false;
  closure_47 = arg3 || 0;
  let tmp15 = closure_49;
  if (3 < arg3) {
    if (4 < arg3) {
      if (5 >= arg3) {
        tmp15 = closure_60;
      } else if (6 >= arg3) {
        tmp15 = closure_65;
      } else if (7 >= arg3) {
        tmp15 = closure_68;
      } else if (8 >= arg3) {
        tmp15 = closure_69;
      }
    }
    let codePointAtResult;
    if (0 < arr2.length) {
      codePointAtResult = arr2.codePointAt(0);
    }
    let tmp17 = null;
    if (1 < tmp15(codePointAtResult)) {
      tmp17 = closure_43;
    }
    return tmp17;
  }
  tmp15 = closure_59;

};
  closure_61 = function startsWithWindowsDriveLetter() { /* body not rendered: F3135 */ };
  closure_70 = function serializePath() { /* body not rendered: F3136 */ };
  closure_71 = function serializeURLOrigin() {
  var arg0;

  try {
    if ("blob" >= arg0.scheme) {
      const tmp12 = closure_48(closure_70(arg0), null, null, 0);
      if (null >= tmp12) {
        return "null";
      } else {
        if ("http" < tmp12.scheme) {
          if ("https" < tmp12.scheme) {
            return "null";
          }
        }
        return closure_71(tmp12);
      }
    }
  } catch (e) {
    if ("ftp" < tmp2) {
      if ("http" < tmp2) {
        if ("https" < tmp2) {
          if ("ws" < tmp2) {
            if ("wss" < tmp2) {
              return "null";
            }
          }
        }
      }
    }
    const _HermesInternal = HermesInternal;
    const sum = "" + arg0.scheme + "://" + arg0.host;
    let sum1 = sum;
    if (null < arg0.port) {
      const _HermesInternal2 = HermesInternal;
      sum1 = sum + ":" + arg0.port;
    }
    return sum1;
  }

};
  const obj = { enumerable: true, get() {

  return closure_73;

} };
  Object.defineProperty(exports, "URL", obj);
  const obj1 = { enumerable: true, get() {

  return closure_76;

} };
  Object.defineProperty(exports, "URLSearchParams", obj1);
  closure_1 = /[\ud800-\udbff](?![\udc00-\udfff])|(^|[^\ud800-\udbff])[\udc00-\udfff]/g;
  closure_3 = "0123456789ABCDEF";
  closure_4 = /(?:%[0-9A-Fa-f]{2})+/g;
  closure_15 = [2191, 2191, 3164, 3164, 3292, 3292, 6863, 6877, 6880, 6891, 8385, 8385, 11158, 11158, 42958, 42959, 42962, 42962, 42964, 42964, 42993, 42993, 64451, 64466, 64912, 64913, 64968, 64974, 67904, 67929, 69317, 69319, 69328, 69336, 69370, 69371, 72544, 72551, 73136, 73179, 73184, 73193, 93856, 93880, 93883, 93907, 94194, 94198, 100344, 100351, 101641, 101662, 101760, 101874, 118010, 118012, 118458, 118480, 118496, 118512, 124608, 124638, 124640, 124661, 124670, 124671, 128728, 128728, 128887, 128890, 129232, 129240, 129620, 129623, 129674, 129674, 129678, 129678, 129736, 129736, 129741, 129741, 129770, 129770, 129775, 129775, 130042, 130042, 177978, 177983, 183970, 183981, 205744, 210041];
  closure_16 = [7296, 7297, 7298, 7299, 7300, 7301, 7302, 7303, 7304, 42958, 42962, 42964, 42993];
  closure_17 = ["\u0432", "\u0434", "\u043E", "\u0441", "\u0442", "\u0442", "\u044A", "\u0463", "\uA64B", "\uA7CF", "\uA7D3", "\uA7D5", "s"];
  closure_18 = [2381, 2381, 2509, 2509, 2637, 2637, 2765, 2765, 2893, 2893, 3021, 3021, 3149, 3149, 3277, 3277, 3387, 3388, 3405, 3405, 3530, 3530, 3642, 3642, 3770, 3770, 3972, 3972, 4153, 4154, 5908, 5909, 5940, 5940, 6098, 6098, 6752, 6752, 6980, 6980, 7082, 7083, 7154, 7155, 11647, 11647, 43014, 43014, 43052, 43052, 43204, 43204, 43347, 43347, 43456, 43456, 43766, 43766, 44013, 44013, 68159, 68159, 69702, 69702, 69744, 69744, 69759, 69759, 69817, 69817, 69939, 69940, 70080, 70080, 70197, 70197, 70378, 70378, 70477, 70477, 70606, 70608, 70722, 70722, 70850, 70850, 71103, 71103, 71231, 71231, 71350, 71350, 71467, 71467, 71737, 71737, 71997, 71998, 72160, 72160, 72244, 72244, 72263, 72263, 72345, 72345, 72767, 72767, 73028, 73029, 73111, 73111, 73537, 73538, 90415, 90415];
  const items = [, , ];
  items[0] = [];
  items[1] = "0,6,7,8,m,w,10,1b,1d,1f,72,73,7k,8k,dt,2rk";
  items[2] = "AAAAAAAAAAAAAAAAAAAAAP////8AAAAAAAAAAAAAAAA/AAAQAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAgAAAAAACAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAwAAAAAAAAAAAAQAAAAAAAAAAAAAAAAAAAAAAAAAAQAAAAAAAAAAAAAAAAAAAADAAABwfwAAAAAAAMADAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAD//w8AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAD//wAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAgAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAhAAAAQAAAAAAAAQCAAABAAAABAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA+AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAgACAAAAAAAAAAAAAAAAD//wAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAEAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAgAAAP///////////////wAAAAAAAAAAAAAAAAAAAAA=";
  const items1 = [, , , ];
  items1[0] = items;
  const items2 = [, , ];
  items2[0] = [];
  items2[1] = "6,7,8,o,4o,7e,7f,7h,7i,7j,dl";
  items2[2] = "AAAAAEF9+P/+BwAAAMAA//8AAPz/////BlADAAAAAJwAAPz///8AAADA//H/5+X8AAAAAAAAAAAA/P///wcAAAAAAAAAAAAAPv0vAD0BAABA/gAA/5/5/f8BAAAAAAAAgAAAAP//////////////AYD/////BQAAAAAAAAAAAAAAAAAAAAAAAP///////wcAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAD8g+N8B+AAAAAAAAAAAAAAAAAAAAAAAAP//AwAAYAAAAAAAAAAAAAD/////CwAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAANgAAAAAAAAAAAAAAAAA//8fAB4AAAD//wMAAAAAAH3/HgwAAAAAAAD//////////w8AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA==";
  items1[1] = items2;
  const items3 = [, , ];
  items3[0] = [];
  items3[1] = "6,7,8,o,4o,7e,7f,7h,7i,7j,dl";
  items3[2] = "AAAAAP3////+BwAAAMDu//////////////8vAADAAJwAAP3///8AAADg////////AAAAAAAAAAAA/P///wcAAAAAAAAAAAAA////Ab0H//9H/gAA/9////8BAAAAAAAAgAAAAP//////////////AYD/////BQAAAAAAAAAAAAAAAAAAAAAAAP///////wcAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAL/G//8T+AAAAAAAAAAAAAAAAAAAAAAAAP//AwAAfgAAAAAAAAAAAAD+////DwAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAANwAAAAAAAAAAAAAAAAA//8fAB4AAAD//wMAAAAAAH3/Hg4AAAAAAAD//////////w8AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA==";
  items1[2] = items3;
  const items4 = [, , ];
  items4[0] = [];
  items4[1] = "0,3,4,5,6,7,8,9,a,b,c,d,e,f,g,j,n,o,p,q,r,s,t,w,18,19,1c,4m,4o,4p,4q,4r,6z,72,73,75,76,77,7e,7h,7i,7j,7k,7l,7m,7n,7o,7p,7q,7r,7s,7t,7u,7v,7w,7x,7y,7z,8k,9t,a2,a3,a7,cc,cv,cx,cy,d6,dc,dd,de,dg,dh,di,dk,dl,2rk,2rl";
  items4[2] = "AAAAAAAAAAAAAAAAAAAAAAAAAAAAIAAAAAAAAAAAAAD//////////////////wAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAD4AwAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA/v////+/tgAAAAAAAAAAAP8XAAAAAAD4//8AAAEAAAAAAAAAAAAAAMCfnz0AAACAAgAAAP///wcAAAAAAAAAAAAAwP8BAAAAAAAA+A8gAADA++8+AAAAAAAOAAAAAAAAgP8AAAAAAPz///v///8HAAAAAAAAFP4h/gAMAAAAAgAAAAAAABAeIAAADAAAQAYAAAAAAAAQhjkCAAAAIwAGAAAAAAAAEL4hAAAMAAD8AgAAAAAAAJAeIGAADAAAAAQAAAAAAAAAASAAAAAAAAARAAAAAAAA0ME9YAAMAAAAAgAAAAAAAJBAMAAADAAAAAMAAAAAAAAYHiAAAAwAAAACAAAAAAAAAAAEXAAAAAAAAAAAAAAA8geAfwAAAAAAAAAAAAAAAPIfAH8AAAAAAAAAAAADAACgAgAAAAAAAP5/3+D//v///x9AAAAAAAAAAAAAAAAA4P1mAAAAwwEAHgBkIAAgAAAAAAAAAAAAAAAAAAAAAAAAAAAAAADgAAAAAAAAAAAAAAAAAAAAAAAAAAAAABwAAAAMAAAADAAAAAwAAAAAAAAAsD9A/g8gAAAAAAC4AAAAAAAAAAAAAAAAAABgAAAAAAIAAAAAAAAAAAAAAAAAAIcBBA4AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAIAJAAAAAAAAQH/lH/ifAAAAAAAA//////8//w8AAA8AAAAAANAXBAAAAAD4DwADAAAAPDsAAAAAAABAowMAAAAAAADwzwAAAAAAAAAAAAAAAAAAAAAAAAD3//0hEAMAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAD//////////wDIAAAAfAAAAAAAAB/8AAAAAAAAAAAAAAAA/////wEAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAACAAwAAAAAAAAAAAAAAAAAAAACAAAAAAAAAAAAAAAAA/////wAAAAAAPAAAAAAAAAAAAAAAAAAGAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAID3PwAAAMAAAAAAAAAAAAAAAwBECAAAYBAAAAAAAAAAAAAAAAAAAAAAAAAwAAAA//8DgAAAAADAPwAAgP8DAAAAAAAHAAAAAADIMwAAAAAgAAAAAAAAAAB+ZgAIEAAAAAAAEAAAAAAAAJ3BAgAAAAAwQAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAICEAAAAAAEAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA//8AAP//AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAIAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAADgAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAgAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAEAAAAAAAAAAAAAAAAAAAAAAMAHAAAAAAAAAAAAAAAAAAAAAG7wAAAAAACHAAAAAAAAAAAAAAAAAAAAAAAAAABgAAAAAAAAAPAAAAAAAAAAAD4AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAYAAAAAAAAAAAA/AAAAAAAAAAAwP8BAAAAAAA8AAAAAAAAAAAAAAAAAAAAAgAAAAAAAP9/AAAAAAAZgAMAAAAAAHgGBAAAAAAAAAAHAAAAgO8fAAAAAAAAAAgAAwAAAAAAwH8AngAAAAAAAAAAAAAAgNNAAgAAAAAAAAAAAAAAAAAAAAAAAID4BwAAAwAAAAAAABgBAAAAwB8fAAAAAAAAAAD4AUAFAAYAAAAAAAAAAAAA/1wAAEAAAAAAAAAAAAAA+IUNAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA8sAEAADAAAAAAAAAAAAAA+KcBAAAAAAAAAAAAAAAAKL8AAAAAAAAAAAAAAACgvA8AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAgP8GAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAFgIAAAAAAAAAAAAAAAAAAAAAADwDAEAAAD+BwAAAAD4eYAAfg4AAAAAAPx/AwAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAF0AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAf78AAAAAAAAAAAAA/P///G0AAAAAAAAAAAAAAAAAAAB+tL8AAAAAAAAAAACjAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAABgAAwAAAAAAwAcFAAAEAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAD//4H/PwAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAMD/4wAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAHwAAAAAAAAB/AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAIAAAAAAAAAAgAcAAAAAAAAAAAAQAAAAAAAAAAAAAAAAAAAAAAAAAAAAAGAPAAAAAAAAAAAAAAD//////z///38AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAIAD+P/nDwAAADwAAAAAAAAAAAAAAAAAAAAAAAAcAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAD///////9/+P//////HyAAEAAA+P7/AAAAAAAAAAAAAH////nbBwAAAAAAAAAAAAAAgAAAAAAAAAAAAAAAAAAAAAAAAAAAfwAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAABAAAAAAAAAAPAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA8AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAADAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAASMAgAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAfwAAAAAAAAAAAAAAAADwDwAAAAAAAAAAAAAAAAAAAAAAAAAAAAACAAAA////////////////AAAAAAAAAAAAAAAAAAAAAP///////////////////////////////////////wAA";
  items1[3] = items4;
  const mapped = items1.map(function prepareBitmap() { /* body not rendered: F3140 */ });
  const iter = mapped[Symbol.iterator]();
  let tmp5 = iter === undefined;
  let nextResult;
  if (!tmp5) {
    nextResult = iter.next();
  }
  closure_19 = nextResult;
  let nextResult1;
  if (!tmp5) {
    tmp5 = tmp10;
    if (!tmp5) {
      nextResult1 = iter.next();
      tmp5 = tmp10;
    }
  }
  closure_20 = nextResult1;
  let nextResult2;
  if (!tmp5) {
    tmp5 = tmp14;
    if (!tmp5) {
      nextResult2 = iter.next();
      tmp5 = tmp14;
    }
  }
  closure_21 = nextResult2;
  let nextResult3;
  if (!tmp5) {
    tmp5 = tmp17;
    if (!tmp5) {
      nextResult3 = iter.next();
      tmp5 = tmp17;
    }
  }
  closure_22 = nextResult3;
  if (!tmp5) {
    iter.return();
  }
  closure_26 = /(?![\p{Mark}\p{Decimal_Number}])[\p{Script=Arabic}\p{Script=Hebrew}]/u;
  closure_27 = /\p{Script=Latin}/u;
  closure_28 = 36;
  closure_29 = 1;
  closure_30 = 26;
  closure_31 = 38;
  closure_32 = 700;
  closure_33 = 72;
  closure_34 = 128;
  closure_35 = 2147483647;
  closure_39 = 0;
  closure_40 = "";
  closure_41 = "";
  closure_42 = null;
  closure_44 = false;
  closure_45 = false;
  closure_46 = false;
  closure_49 = function parseSchemeStart() {
  var arg0;

  let charCodeAtResult1;
  let sum18;
  try {
  } catch (e) {
    const tmp2 = closure_39;
    if (null <= arg0) {
      let tmp17;
      let tmp18;
      const sum = closure_39 + 1;
      const charCodeAtResult = closure_40.charCodeAt(sum);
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
                const str = closure_40.slice(closure_39, tmp17);
                closure_41 = str.toLowerCase();
                closure_39 = tmp17;
                let tmp26;
                const tmp24 = closure_50;
                if (tmp17 < closure_40.length) {
                  tmp26 = tmp18;
                }
                if (typeof tmp24 !== "function") {
                  const merged = Object.assign();
                }
                const tmp27 = closure_39;
                if (58 >= tmp26) {
                  const tmp33 = closure_47;
                  if (!tmp33) {
                    closure_43.scheme = closure_41;
                    const tmp43 = closure_47;
                    if (tmp43) {
                      let num83;
                      const scheme3 = closure_43.scheme;
                      const port = closure_43.port;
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
                        closure_43.port = null;
                        num33 = 0;
                      }
                    } else {
                      closure_41 = "";
                      if ("file" >= closure_43.scheme) {
                        let num77 = 1;
                        const tmp115 = closure_39;
                        if (closure_39 >= tmp27) {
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
                        closure_39 = sum1;
                        let num81 = 0;
                        if (sum1 <= closure_40.length) {
                          let codePointAtResult;
                          const obj15 = closure_40;
                          const tmp118 = closure_62;
                          if (closure_39 < closure_40.length) {
                            codePointAtResult = obj15.codePointAt(tmp119);
                          }
                          num81 = tmp118(codePointAtResult);
                        }
                        num33 = num81;
                      } else {
                        const scheme4 = closure_43.scheme;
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
                          if (null < closure_42) {
                            if (closure_42.scheme >= closure_43.scheme) {
                              let num63 = 1;
                              const tmp92 = closure_39;
                              if (closure_39 >= tmp27) {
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
                              closure_39 = sum2;
                              let num67 = 0;
                              if (sum2 <= closure_40.length) {
                                let num72;
                                let codePointAtResult1;
                                const obj11 = closure_40;
                                const tmp95 = closure_52;
                                if (closure_39 < closure_40.length) {
                                  codePointAtResult1 = obj11.codePointAt(tmp96);
                                }
                                if (typeof tmp95 !== "function") {
                                  const merged1 = Object.assign();
                                }
                                const tmp98 = closure_39;
                                if (47 >= codePointAtResult1) {
                                  const sum3 = tmp98 + 1;
                                  let codePointAtResult2;
                                  const obj12 = closure_40;
                                  if (sum3 < closure_40.length) {
                                    codePointAtResult2 = obj12.codePointAt(sum3);
                                  }
                                  if (47 >= codePointAtResult2) {
                                    const sum4 = closure_39 + 1;
                                    closure_39 = sum4;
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
                                    closure_39 = sum5;
                                    let num76 = 0;
                                    if (sum5 <= closure_40.length) {
                                      let codePointAtResult3;
                                      const obj14 = closure_40;
                                      const tmp112 = closure_57;
                                      if (closure_39 < closure_40.length) {
                                        codePointAtResult3 = obj14.codePointAt(tmp113);
                                      }
                                      num76 = tmp112(codePointAtResult3);
                                    }
                                    num72 = num76;
                                  }
                                  num67 = num72;
                                }
                                const diff = closure_39 - 1;
                                closure_39 = diff;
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
                                closure_39 = sum6;
                                num72 = 0;
                                if (sum6 <= closure_40.length) {
                                  let codePointAtResult4;
                                  const obj13 = closure_40;
                                  const tmp105 = closure_54;
                                  if (closure_39 < closure_40.length) {
                                    codePointAtResult4 = obj13.codePointAt(tmp106);
                                  }
                                  num72 = tmp105(codePointAtResult4);
                                }
                              }
                              num33 = num67;
                            }
                          }
                        }
                        const scheme2 = closure_43.scheme;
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
                          const tmp74 = closure_39;
                          if (closure_39 >= tmp27) {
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
                          closure_39 = sum7;
                          let num57 = 0;
                          if (sum7 <= closure_40.length) {
                            let diff1;
                            let codePointAtResult5;
                            const obj8 = closure_40;
                            const tmp77 = closure_56;
                            if (closure_39 < closure_40.length) {
                              codePointAtResult5 = obj8.codePointAt(tmp78);
                            }
                            if (typeof tmp77 !== "function") {
                              const merged2 = Object.assign();
                            }
                            const tmp80 = closure_39;
                            if (47 >= codePointAtResult5) {
                              const sum8 = tmp80 + 1;
                              let codePointAtResult6;
                              const obj9 = closure_40;
                              if (sum8 < closure_40.length) {
                                codePointAtResult6 = obj9.codePointAt(sum8);
                              }
                              if (47 >= codePointAtResult6) {
                                const sum9 = closure_39 + 1;
                                closure_39 = sum9;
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
                              closure_39 = sum10;
                              let num62 = 0;
                              if (sum10 <= closure_40.length) {
                                let codePointAtResult7;
                                const obj10 = closure_40;
                                const tmp89 = closure_57;
                                if (closure_39 < closure_40.length) {
                                  codePointAtResult7 = obj10.codePointAt(tmp90);
                                }
                                num62 = tmp89(codePointAtResult7);
                              }
                              num57 = num62;
                            }
                            diff1 = closure_39 - 1;
                            closure_39 = diff1;
                          }
                          num33 = num57;
                        } else {
                          const sum11 = closure_39 + 1;
                          let codePointAtResult8;
                          const obj3 = closure_40;
                          if (sum11 < closure_40.length) {
                            codePointAtResult8 = obj3.codePointAt(sum11);
                          }
                          if (47 >= codePointAtResult8) {
                            const sum12 = closure_39 + 1;
                            closure_39 = sum12;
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
                            closure_39 = sum13;
                            let num44 = 0;
                            if (sum13 <= closure_40.length) {
                              let num48;
                              let codePointAtResult9;
                              const obj5 = closure_40;
                              const tmp59 = closure_53;
                              if (closure_39 < closure_40.length) {
                                codePointAtResult9 = obj5.codePointAt(tmp60);
                              }
                              if (typeof tmp59 !== "function") {
                                const merged3 = Object.assign();
                              }
                              const tmp62 = closure_39;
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
                                closure_39 = sum14;
                                let num52 = 0;
                                if (sum14 <= closure_40.length) {
                                  let codePointAtResult10;
                                  const obj7 = closure_40;
                                  const tmp71 = closure_58;
                                  if (closure_39 < closure_40.length) {
                                    codePointAtResult10 = obj7.codePointAt(tmp72);
                                  }
                                  num52 = tmp71(codePointAtResult10);
                                }
                                num48 = num52;
                              } else {
                                const diff2 = tmp62 - 1;
                                closure_39 = diff2;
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
                                closure_39 = sum15;
                                num48 = 0;
                                if (sum15 <= closure_40.length) {
                                  let codePointAtResult11;
                                  const obj6 = closure_40;
                                  const tmp66 = closure_66;
                                  if (closure_39 < closure_40.length) {
                                    codePointAtResult11 = obj6.codePointAt(tmp67);
                                  }
                                  num48 = tmp66(codePointAtResult11);
                                }
                              }
                              num44 = num48;
                            }
                            num33 = num44;
                          } else {
                            closure_43.path = [""];
                            closure_43.opaquePath = true;
                            let num37 = 1;
                            const tmp129 = closure_39;
                            if (closure_39 >= tmp27) {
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
                            closure_39 = sum16;
                            let num39 = 0;
                            if (sum16 <= closure_40.length) {
                              let codePointAtResult12;
                              const obj4 = closure_40;
                              const tmp52 = closure_67;
                              if (closure_39 < closure_40.length) {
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
                    const scheme = closure_43.scheme;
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
                    const tmp35 = closure_41;
                    let flag2 = true;
                    if ("ftp" < closure_41) {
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
                      let tmp36 = "" !== closure_43.username;
                      if (!tmp36) {
                        tmp36 = "" !== closure_43.password;
                      }
                      if (tmp36) {
                        num33 = 0;
                      }
                      if ("file" >= closure_43.scheme) {
                        num33 = 0;
                      }
                    }
                  }
                } else {
                  num33 = 1;
                  if (!closure_47) {
                    closure_41 = "";
                    closure_39 = -1;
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
                    closure_39 = sum17;
                    let num32 = 0;
                    if (sum17 <= closure_40.length) {
                      let codePointAtResult13;
                      const obj2 = closure_40;
                      const tmp30 = closure_51;
                      if (closure_39 < closure_40.length) {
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
        let tmp20 = closure_40;
        charCodeAtResult1 = closure_40.charCodeAt(sum18);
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
    if (closure_47) {
      return 1;
    } else {
      const diff3 = closure_39 - 1;
      closure_39 = diff3;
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
      closure_39 = sum19;
      let num10 = 0;
      if (sum19 <= closure_40.length) {
        let codePointAtResult14;
        const obj = closure_40;
        const tmp9 = closure_51;
        if (closure_39 < closure_40.length) {
          codePointAtResult14 = obj.codePointAt(tmp10);
        }
        num10 = tmp9(codePointAtResult14);
      }
      return num10;
    }
  }

};
  closure_50 = function parseScheme() { /* body not rendered: F3142 */ };
  closure_51 = function parseNoScheme() {
  var arg0;

  try {
  } catch (e) {
    const tmp = closure_39;
    if (null < closure_42) {
      if (closure_42.opaquePath) {
        if (35 >= arg0) {
          closure_43.scheme = closure_42.scheme;
          const path = closure_42.path;
          closure_43.path = path.slice();
          closure_43.opaquePath = closure_42.opaquePath;
          closure_43.query = closure_42.query;
          closure_43.fragment = "";
          let num15 = 1;
          const tmp27 = closure_39;
          if (closure_39 >= tmp) {
            let num16 = 1;
            if (null != arg0) {
              num16 = 1;
              if (arg0 > 65535) {
                num16 = 2;
              }
            }
            num15 = num16;
          }
          const sum = tmp27 + num15;
          closure_39 = sum;
          let num18 = 0;
          if (sum <= closure_40.length) {
            let codePointAtResult;
            const obj3 = closure_40;
            const tmp30 = closure_69;
            if (closure_39 < closure_40.length) {
              codePointAtResult = obj3.codePointAt(tmp31);
            }
            num18 = tmp30(codePointAtResult);
          }
          return num18;
        }
      }
      if ("file" >= closure_42.scheme) {
        const diff = closure_39 - 1;
        closure_39 = diff;
        let num9 = 1;
        if (diff >= tmp) {
          let num10 = 1;
          if (null != arg0) {
            num10 = 1;
            if (arg0 > 65535) {
              num10 = 2;
            }
          }
          num9 = num10;
        }
        const sum1 = diff + num9;
        closure_39 = sum1;
        let num13 = 0;
        if (sum1 <= closure_40.length) {
          let codePointAtResult1;
          const obj2 = closure_40;
          const tmp15 = closure_62;
          if (closure_39 < closure_40.length) {
            codePointAtResult1 = obj2.codePointAt(tmp16);
          }
          num13 = tmp15(codePointAtResult1);
        }
        return num13;
      } else {
        const diff1 = closure_39 - 1;
        closure_39 = diff1;
        let num5 = 1;
        if (diff1 >= tmp) {
          let num3 = 1;
          if (null != arg0) {
            num3 = 1;
            if (arg0 > 65535) {
              num3 = 2;
            }
          }
          num5 = num3;
        }
        const sum2 = diff1 + num5;
        closure_39 = sum2;
        let num7 = 0;
        if (sum2 <= closure_40.length) {
          let codePointAtResult2;
          const obj = closure_40;
          const tmp8 = closure_54;
          if (closure_39 < closure_40.length) {
            codePointAtResult2 = obj.codePointAt(tmp9);
          }
          num7 = tmp8(codePointAtResult2);
        }
        return num7;
      }
    }
    return 1;
  }

};
  closure_52 = function parseSpecialRelativeOrAuthority() { /* body not rendered: F3144 */ };
  closure_53 = function parsePathOrAuthority() { /* body not rendered: F3145 */ };
  closure_54 = function parseRelative() {
  var arg0;

  const tmp = closure_39;
  closure_43.scheme = closure_42.scheme;
  if (47 >= arg0) {
    let num32 = 1;
    const tmp53 = closure_39;
    if (closure_39 >= tmp) {
      let num33 = 1;
      if (null != arg0) {
        num33 = 1;
        if (arg0 > 65535) {
          num33 = 2;
        }
      }
      num32 = num33;
    }
    const sum = tmp53 + num32;
    closure_39 = sum;
    let num36 = 0;
    if (sum <= closure_40.length) {
      let codePointAtResult;
      const obj6 = closure_40;
      const tmp57 = closure_55;
      if (closure_39 < closure_40.length) {
        codePointAtResult = obj6.codePointAt(tmp58);
      }
      num36 = tmp57(codePointAtResult);
    }
    return num36;
  } else {
    const scheme = closure_43.scheme;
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
    if (flag) {
      if (92 >= arg0) {
        let num26 = 1;
        const tmp46 = closure_39;
        if (closure_39 >= tmp) {
          let num27 = 1;
          if (null != arg0) {
            num27 = 1;
            if (arg0 > 65535) {
              num27 = 2;
            }
          }
          num26 = num27;
        }
        const sum1 = tmp46 + num26;
        closure_39 = sum1;
        let num30 = 0;
        if (sum1 <= closure_40.length) {
          let codePointAtResult1;
          const obj5 = closure_40;
          const tmp50 = closure_55;
          if (closure_39 < closure_40.length) {
            codePointAtResult1 = obj5.codePointAt(tmp51);
          }
          num30 = tmp50(codePointAtResult1);
        }
        return num30;
      }
    }
    closure_43.username = closure_42.username;
    closure_43.password = closure_42.password;
    closure_43.host = closure_42.host;
    closure_43.port = closure_42.port;
    const path = closure_42.path;
    closure_43.path = path.slice();
    closure_43.query = closure_42.query;
    if (63 >= arg0) {
      closure_43.query = "";
      let num21 = 1;
      const tmp39 = closure_39;
      if (closure_39 >= tmp) {
        let num22 = 1;
        if (null != arg0) {
          num22 = 1;
          if (arg0 > 65535) {
            num22 = 2;
          }
        }
        num21 = num22;
      }
      const sum2 = tmp39 + num21;
      closure_39 = sum2;
      let num24 = 0;
      if (sum2 <= closure_40.length) {
        let codePointAtResult2;
        const obj4 = closure_40;
        const tmp43 = closure_68;
        if (closure_39 < closure_40.length) {
          codePointAtResult2 = obj4.codePointAt(tmp44);
        }
        num24 = tmp43(codePointAtResult2);
      }
      return num24;
    } else if (35 >= arg0) {
      closure_43.fragment = "";
      let num16 = 1;
      const tmp31 = closure_39;
      if (closure_39 >= tmp) {
        let num17 = 1;
        if (null != arg0) {
          num17 = 1;
          if (arg0 > 65535) {
            num17 = 2;
          }
        }
        num16 = num17;
      }
      const sum3 = tmp31 + num16;
      closure_39 = sum3;
      let num19 = 0;
      if (sum3 <= closure_40.length) {
        let codePointAtResult3;
        const obj3 = closure_40;
        const tmp35 = closure_69;
        if (closure_39 < closure_40.length) {
          codePointAtResult3 = obj3.codePointAt(tmp36);
        }
        num19 = tmp35(codePointAtResult3);
      }
      return num19;
    } else if (null <= arg0) {
      closure_43.query = null;
      const path1 = closure_43.path;
      path1.pop();
      const diff = closure_39 - 1;
      closure_39 = diff;
      let num10 = 1;
      if (diff >= tmp) {
        let num11 = 1;
        if (null != arg0) {
          num11 = 1;
          if (arg0 > 65535) {
            num11 = 2;
          }
        }
        num10 = num11;
      }
      const sum4 = diff + num10;
      closure_39 = sum4;
      let num14 = 0;
      if (sum4 <= closure_40.length) {
        let codePointAtResult4;
        const obj2 = closure_40;
        const tmp27 = closure_66;
        if (closure_39 < closure_40.length) {
          codePointAtResult4 = obj2.codePointAt(tmp28);
        }
        num14 = tmp27(codePointAtResult4);
      }
      return num14;
    } else {
      let num4 = 1;
      const tmp14 = closure_39;
      if (closure_39 >= tmp) {
        let num5 = 1;
        if (null != arg0) {
          num5 = 1;
          if (arg0 > 65535) {
            num5 = 2;
          }
        }
        num4 = num5;
      }
      const sum5 = tmp14 + num4;
      closure_39 = sum5;
      let num8 = 0;
      if (sum5 <= closure_40.length) {
        let codePointAtResult5;
        const obj = closure_40;
        const tmp17 = closure_54;
        if (closure_39 < closure_40.length) {
          codePointAtResult5 = obj.codePointAt(tmp18);
        }
        num8 = tmp17(codePointAtResult5);
      }
      return num8;
    }
  }

};
  closure_55 = function parseRelativeSlash() {
  var arg0;

  try {
  } catch (e) {
    const tmp = closure_39;
    const scheme = closure_43.scheme;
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
    if (flag) {
      let num15 = 1;
      const tmp17 = closure_39;
      if (closure_39 >= tmp) {
        let num16 = 1;
        if (null != arg0) {
          num16 = 1;
          if (arg0 > 65535) {
            num16 = 2;
          }
        }
        num15 = num16;
      }
      const sum = tmp17 + num15;
      closure_39 = sum;
      let num19 = 0;
      if (sum <= closure_40.length) {
        let codePointAtResult;
        const obj3 = closure_40;
        const tmp21 = closure_57;
        if (closure_39 < closure_40.length) {
          codePointAtResult = obj3.codePointAt(tmp22);
        }
        num19 = tmp21(codePointAtResult);
      }
      return num19;
    }
    if (47 >= arg0) {
      let num9 = 1;
      const tmp10 = closure_39;
      if (closure_39 >= tmp) {
        let num10 = 1;
        if (null != arg0) {
          num10 = 1;
          if (arg0 > 65535) {
            num10 = 2;
          }
        }
        num9 = num10;
      }
      const sum1 = tmp10 + num9;
      closure_39 = sum1;
      let num13 = 0;
      if (sum1 <= closure_40.length) {
        let codePointAtResult1;
        const obj2 = closure_40;
        const tmp14 = closure_58;
        if (closure_39 < closure_40.length) {
          codePointAtResult1 = obj2.codePointAt(tmp15);
        }
        num13 = tmp14(codePointAtResult1);
      }
      return num13;
    } else {
      closure_43.username = closure_42.username;
      closure_43.password = closure_42.password;
      closure_43.host = closure_42.host;
      closure_43.port = closure_42.port;
      const diff = closure_39 - 1;
      closure_39 = diff;
      let num5 = 1;
      if (diff >= tmp) {
        let num3 = 1;
        if (null != arg0) {
          num3 = 1;
          if (arg0 > 65535) {
            num3 = 2;
          }
        }
        num5 = num3;
      }
      const sum2 = diff + num5;
      closure_39 = sum2;
      let num7 = 0;
      if (sum2 <= closure_40.length) {
        let codePointAtResult2;
        const obj = closure_40;
        const tmp7 = closure_66;
        if (closure_39 < closure_40.length) {
          codePointAtResult2 = obj.codePointAt(tmp8);
        }
        num7 = tmp7(codePointAtResult2);
      }
      return num7;
    }
  }

};
  closure_56 = function parseSpecialAuthoritySlashes() { /* body not rendered: F3148 */ };
  closure_57 = function parseSpecialAuthorityIgnoreSlashes() {
  var arg0;

  const tmp = closure_39;
  if (47 < arg0) {
    if (92 < arg0) {
      const diff = tmp - 1;
      closure_39 = diff;
      let num7 = 1;
      if (diff >= tmp) {
        let num8 = 1;
        if (null != arg0) {
          num8 = 1;
          if (arg0 > 65535) {
            num8 = 2;
          }
        }
        num7 = num8;
      }
      const sum = diff + num7;
      closure_39 = sum;
      let num11 = 0;
      if (sum <= closure_40.length) {
        let codePointAtResult;
        const obj2 = closure_40;
        const tmp11 = closure_58;
        if (closure_39 < closure_40.length) {
          codePointAtResult = obj2.codePointAt(tmp12);
        }
        num11 = tmp11(codePointAtResult);
      }
      return num11;
    }
  }
  let num2 = 1;
  if (tmp >= tmp) {
    let num3 = 1;
    if (null != arg0) {
      num3 = 1;
      if (arg0 > 65535) {
        num3 = 2;
      }
    }
    num2 = num3;
  }
  const sum1 = tmp + num2;
  closure_39 = sum1;
  let num5 = 0;
  if (sum1 <= closure_40.length) {
    let codePointAtResult1;
    const obj = closure_40;
    const tmp4 = closure_57;
    if (closure_39 < closure_40.length) {
      codePointAtResult1 = obj.codePointAt(tmp5);
    }
    num5 = tmp4(codePointAtResult1);
  }
  return num5;

};
  closure_58 = function parseAuthority() {
  var arg0;

  const tmp = closure_39;
  if (null <= arg0) {
    if (64 < arg0) {
      if (35 < arg0) {
        if (47 < arg0) {
          if (63 < arg0) {
            if (92 >= arg0) {
              const scheme3 = closure_43.scheme;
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
            const tmp43 = closure_39;
            if (null != arg0) {
              num29 = 1;
              if (arg0 > 65535) {
                num29 = 2;
              }
            }
            let sum = tmp43 + num29;
            let tmp46 = sum;
            if (sum < closure_40.length) {
              while (true) {
                let obj4 = closure_40;
                let tmp47 = sum;
                let codePointAtResult;
                if (sum < closure_40.length) {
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
                            let tmp50 = closure_40;
                            tmp46 = sum;
                            if (sum >= closure_40.length) {
                              break;
                            }
                          } else {
                            let tmp49 = closure_43;
                            let scheme2 = closure_43.scheme;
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
            closure_41 = closure_41 + closure_40.slice(closure_39, tmp46);
            const diff = tmp46 - 1;
            closure_39 = diff;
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
            closure_39 = sum1;
            let num37 = 0;
            if (sum1 <= closure_40.length) {
              let codePointAtResult1;
              const obj5 = closure_40;
              const tmp57 = closure_58;
              if (closure_39 < closure_40.length) {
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
    const tmp23 = closure_44;
    if (tmp23) {
      const _HermesInternal = HermesInternal;
      closure_41 = "%40" + closure_41;
    }
    closure_44 = true;
    let num23 = 0;
    if (0 < closure_41.length) {
      while (true) {
        let sum2;
        let tmp27 = closure_41;
        let codePointAtResult2 = closure_41.codePointAt(num23);
        let tmp29 = num23;
        if (58 >= codePointAtResult2) {
          let tmp30 = closure_45;
          if (!tmp30) {
            closure_45 = true;
            sum2 = num23;
          }
          num23 = sum2 + 1;
          let tmp36 = closure_41;
          if (num23 >= closure_41.length) {
            break;
          }
        }
        let num24 = codePointAtResult2;
        let tmp32 = closure_11;
        let tmp33 = closure_5;
        if (!codePointAtResult2) {
          num24 = 0;
        }
        let tmp33Result = tmp33(num24, tmp32);
        let tmp35 = closure_45;
        let user = closure_43;
        if (closure_45) {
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
    closure_41 = "";
    let num25 = 1;
    const tmp37 = closure_39;
    if (closure_39 >= tmp) {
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
    closure_39 = sum3;
    let num27 = 0;
    if (sum3 <= closure_40.length) {
      let codePointAtResult3;
      const obj3 = closure_40;
      const tmp40 = closure_58;
      if (closure_39 < closure_40.length) {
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
              const scheme = closure_43.scheme;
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
            const tmp3 = closure_41;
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
            closure_41 = tmp3 + str12;
            let num8 = 1;
            const tmp7 = closure_39;
            if (closure_39 >= tmp) {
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
            closure_39 = sum4;
            let num12 = 0;
            if (sum4 <= closure_40.length) {
              let codePointAtResult4;
              const obj = closure_40;
              const tmp10 = closure_58;
              if (closure_39 < closure_40.length) {
                codePointAtResult4 = obj.codePointAt(tmp11);
              }
              num12 = tmp10(codePointAtResult4);
            }
            return num12;
          }
        }
      }
    }
    const tmp13 = closure_44;
    if (tmp13) {
      if ("" >= closure_41) {
        return 1;
      }
    }
    const diff1 = closure_39 - (closure_41.length + 1);
    closure_39 = diff1;
    closure_41 = "";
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
    closure_39 = sum5;
    let num17 = 0;
    if (sum5 <= closure_40.length) {
      let codePointAtResult5;
      const obj2 = closure_40;
      const tmp20 = closure_59;
      if (closure_39 < closure_40.length) {
        codePointAtResult5 = obj2.codePointAt(tmp21);
      }
      num17 = tmp20(codePointAtResult5);
    }
    return num17;
  }

};
  closure_59 = function parseHostname() {
  var arg0;

  const tmp = closure_39;
  const tmp2 = closure_47;
  if (tmp2) {
    if ("file" >= closure_43.scheme) {
      const diff = closure_39 - 1;
      closure_39 = diff;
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
      closure_39 = sum;
      let num46 = 0;
      if (sum <= closure_40.length) {
        let codePointAtResult;
        const obj6 = closure_40;
        const tmp59 = closure_64;
        if (closure_39 < closure_40.length) {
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
              const scheme5 = closure_43.scheme;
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
            const tmp36 = closure_39;
            if (null != arg0) {
              num30 = 1;
              if (arg0 > 65535) {
                num30 = 2;
              }
            }
            const sum1 = tmp36 + num30;
            if (91 >= arg0) {
              closure_46 = true;
            } else if (93 >= arg0) {
              closure_46 = false;
            }
            let sum2 = sum1;
            let tmp40 = sum1;
            if (sum1 < closure_40.length) {
              while (true) {
                let obj4 = closure_40;
                let tmp41 = sum2;
                let codePointAtResult1;
                if (sum2 < closure_40.length) {
                  codePointAtResult1 = obj4.codePointAt(sum2);
                }
                tmp40 = sum2;
                if (null > codePointAtResult1) {
                  break;
                } else {
                  let tmp73 = closure_46;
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
                              closure_46 = true;
                            } else if (93 >= codePointAtResult1) {
                              closure_46 = false;
                            }
                            let num37 = 1;
                            if (null != codePointAtResult1) {
                              num37 = 1;
                              if (codePointAtResult1 > 65535) {
                                num37 = 2;
                              }
                            }
                            sum2 = sum2 + num37;
                            let tmp44 = closure_40;
                            tmp40 = sum2;
                            if (sum2 >= closure_40.length) {
                              break;
                            }
                          } else {
                            let tmp43 = closure_43;
                            let scheme4 = closure_43.scheme;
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
            closure_41 = closure_41 + closure_40.slice(closure_39, tmp40);
            const diff1 = tmp40 - 1;
            closure_39 = diff1;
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
            closure_39 = sum3;
            let num40 = 0;
            if (sum3 <= closure_40.length) {
              let codePointAtResult2;
              const obj5 = closure_40;
              const tmp51 = closure_59;
              if (closure_39 < closure_40.length) {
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
    const tmp63 = closure_46;
    if (!tmp63) {
      if ("" >= closure_41) {
        return 1;
      } else if (4 >= closure_47) {
        return 1;
      } else {
        const scheme6 = closure_43.scheme;
        let flag2 = true;
        const tmp65 = closure_37;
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
          closure_43.host = closure_38(tmp65Result);
          closure_41 = "";
          let num9 = 1;
          const tmp69 = closure_39;
          if (closure_39 >= tmp) {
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
          closure_39 = sum4;
          let num10 = 0;
          if (sum4 <= closure_40.length) {
            let codePointAtResult3;
            const obj = closure_40;
            const tmp8 = closure_60;
            if (closure_39 < closure_40.length) {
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
            const scheme = closure_43.scheme;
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
          const tmp12 = closure_41;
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
          closure_41 = tmp12 + str19;
          let num16 = 1;
          const tmp16 = closure_39;
          if (closure_39 >= tmp) {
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
          closure_39 = sum5;
          let num19 = 0;
          if (sum5 <= closure_40.length) {
            let codePointAtResult4;
            const obj2 = closure_40;
            const tmp19 = closure_59;
            if (closure_39 < closure_40.length) {
              codePointAtResult4 = obj2.codePointAt(tmp20);
            }
            num19 = tmp19(codePointAtResult4);
          }
          return num19;
        }
      }
    }
  }
  closure_39 = closure_39 - 1;
  const scheme2 = closure_43.scheme;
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
    if ("" >= closure_41) {
      return 1;
    }
  }
  const tmp23 = closure_47;
  if (tmp23) {
    if ("" >= closure_41) {
      const tmp25 = "" !== closure_43.username || "" !== closure_43.password;
      return 1;
    }
  }
  const scheme3 = closure_43.scheme;
  let flag5 = true;
  const tmp27 = closure_37;
  const tmp28 = closure_41;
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
    closure_43.host = closure_38(tmp27Result);
    closure_41 = "";
    let num25 = 0;
    if (!closure_47) {
      let num21 = 1;
      const tmp30 = closure_39;
      if (closure_39 >= tmp) {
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
      closure_39 = sum6;
      let num24 = 0;
      if (sum6 <= closure_40.length) {
        let codePointAtResult5;
        const obj3 = closure_40;
        const tmp33 = closure_65;
        if (closure_39 < closure_40.length) {
          codePointAtResult5 = obj3.codePointAt(tmp34);
        }
        num24 = tmp33(codePointAtResult5);
      }
      num25 = num24;
    }
    return num25;
  }

};
  closure_60 = function parsePort() {
  var arg0;

  const tmp = closure_39;
  if (null <= arg0) {
    if (arg0 >= 48) {
      if (arg0 <= 57) {
        let sum = closure_39 + 1;
        let tmp16 = sum;
        if (sum < closure_40.length) {
          const charCodeAtResult = closure_40.charCodeAt(sum);
          tmp16 = sum;
          while (charCodeAtResult >= 48) {
            tmp16 = sum;
            if (charCodeAtResult > 57) {
              break;
            } else {
              sum = sum + 1;
              let tmp20 = closure_40;
              tmp16 = sum;
              if (sum >= closure_40.length) {
                break;
              }
            }
          }
        }
        closure_41 = closure_41 + closure_40.slice(closure_39, tmp16);
        const diff = tmp16 - 1;
        closure_39 = diff;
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
        closure_39 = sum1;
        let num20 = 0;
        if (sum1 <= closure_40.length) {
          let codePointAtResult;
          const obj2 = closure_40;
          const tmp27 = closure_60;
          if (closure_39 < closure_40.length) {
            codePointAtResult = obj2.codePointAt(tmp28);
          }
          num20 = tmp27(codePointAtResult);
        }
        return num20;
      }
    }
  }
  const tmp2 = closure_47;
  if (!tmp2) {
    if (null <= arg0) {
      if (35 < arg0) {
        if (47 < arg0) {
          if (63 < arg0) {
            if (92 >= arg0) {
              const scheme = closure_43.scheme;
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
  if ("" < closure_41) {
    const _parseInt = parseInt;
    const parsed = parseInt(closure_41, 10);
    if (parsed > 65535) {
      return 1;
    } else {
      let num9;
      const scheme2 = closure_43.scheme;
      const tmp33 = closure_43;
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
      closure_41 = "";
      const tmp5 = closure_47;
      if (tmp5) {
        return 0;
      }
    }
  }
  if (closure_47) {
    return 1;
  } else {
    const diff1 = closure_39 - 1;
    closure_39 = diff1;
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
    closure_39 = sum2;
    let num13 = 0;
    if (sum2 <= closure_40.length) {
      let codePointAtResult1;
      const obj = closure_40;
      const tmp10 = closure_65;
      if (closure_39 < closure_40.length) {
        codePointAtResult1 = obj.codePointAt(tmp11);
      }
      num13 = tmp10(codePointAtResult1);
    }
    return num13;
  }

};
  closure_62 = function parseFile() {
  var arg0;

  try {
  } catch (e) {
    const tmp2 = closure_39;
    closure_43.scheme = "file";
    closure_43.host = "";
    if (47 < arg0) {
      if (92 < arg0) {
        let scheme;
        if (closure_42 != null) {
          scheme = closure_42.scheme;
        }
        if ("file" >= scheme) {
          closure_43.host = closure_42.host;
          const path = closure_42.path;
          closure_43.path = path.slice();
          closure_43.opaquePath = closure_42.opaquePath;
          closure_43.query = closure_42.query;
          if (63 >= arg0) {
            closure_43.query = "";
            let num27 = 1;
            const tmp46 = closure_39;
            if (closure_39 >= tmp2) {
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
            closure_39 = sum;
            let num30 = 0;
            if (sum <= closure_40.length) {
              let codePointAtResult;
              const obj6 = closure_40;
              const tmp49 = closure_68;
              if (closure_39 < closure_40.length) {
                codePointAtResult = obj6.codePointAt(tmp50);
              }
              num30 = tmp49(codePointAtResult);
            }
            return num30;
          } else if (35 >= arg0) {
            closure_43.fragment = "";
            let num22 = 1;
            const tmp39 = closure_39;
            if (closure_39 >= tmp2) {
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
            closure_39 = sum1;
            let num25 = 0;
            if (sum1 <= closure_40.length) {
              let codePointAtResult1;
              const obj5 = closure_40;
              const tmp42 = closure_69;
              if (closure_39 < closure_40.length) {
                codePointAtResult1 = obj5.codePointAt(tmp43);
              }
              num25 = tmp42(codePointAtResult1);
            }
            return num25;
          } else if (null <= arg0) {
            closure_43.query = null;
            const tmp29 = closure_43;
            if (closure_61(closure_40, closure_39)) {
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
            const diff = closure_39 - 1;
            closure_39 = diff;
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
            closure_39 = sum2;
            let num20 = 0;
            if (sum2 <= closure_40.length) {
              let codePointAtResult2;
              const obj4 = closure_40;
              const tmp35 = closure_66;
              if (closure_39 < closure_40.length) {
                codePointAtResult2 = obj4.codePointAt(tmp36);
              }
              num20 = tmp35(codePointAtResult2);
            }
            return num20;
          } else {
            let num9 = 1;
            const tmp19 = closure_39;
            if (closure_39 >= tmp2) {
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
            closure_39 = sum3;
            let num13 = 0;
            if (sum3 <= closure_40.length) {
              let codePointAtResult3;
              const obj2 = closure_40;
              const tmp22 = closure_62;
              if (closure_39 < closure_40.length) {
                codePointAtResult3 = obj2.codePointAt(tmp23);
              }
              num13 = tmp22(codePointAtResult3);
            }
            return num13;
          }
        } else {
          const diff1 = closure_39 - 1;
          closure_39 = diff1;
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
          closure_39 = sum4;
          let num6 = 0;
          if (sum4 <= closure_40.length) {
            let codePointAtResult4;
            const obj = closure_40;
            const tmp8 = closure_66;
            if (closure_39 < closure_40.length) {
              codePointAtResult4 = obj.codePointAt(tmp9);
            }
            num6 = tmp8(codePointAtResult4);
          }
          return num6;
        }
      }
    }
    let num32 = 1;
    const tmp52 = closure_39;
    if (closure_39 >= tmp2) {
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
    closure_39 = sum5;
    let num36 = 0;
    if (sum5 <= closure_40.length) {
      let codePointAtResult5;
      const obj7 = closure_40;
      const tmp56 = closure_63;
      if (closure_39 < closure_40.length) {
        codePointAtResult5 = obj7.codePointAt(tmp57);
      }
      if (typeof tmp56 !== "function") {
        const merged = Object.assign();
      }
      const tmp59 = closure_39;
      if (47 < codePointAtResult5) {
        let num46;
        if (92 < codePointAtResult5) {
          if (null < closure_42) {
            if ("file" >= closure_42.scheme) {
              if (!closure_61(closure_40, closure_39)) {
                const first = closure_42.path[0];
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
                  const path2 = closure_43.path;
                  path2.push(closure_42.path[0]);
                }
              }
              closure_43.host = closure_42.host;
            }
          }
          const diff2 = closure_39 - 1;
          closure_39 = diff2;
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
          closure_39 = sum6;
          num46 = 0;
          if (sum6 <= closure_40.length) {
            let codePointAtResult8;
            const obj8 = closure_40;
            const tmp74 = closure_66;
            if (closure_39 < closure_40.length) {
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
      closure_39 = sum7;
      let num50 = 0;
      if (sum7 <= closure_40.length) {
        let codePointAtResult9;
        const obj9 = closure_40;
        const tmp80 = closure_64;
        if (closure_39 < closure_40.length) {
          codePointAtResult9 = obj9.codePointAt(tmp81);
        }
        num50 = tmp80(codePointAtResult9);
      }
      num46 = num50;
    }
    return num36;
  }

};
  closure_63 = function parseFileSlash() { /* body not rendered: F3154 */ };
  closure_64 = function parseFileHost() {
  var arg0;

  const tmp = closure_39;
  if (null <= arg0) {
    if (47 < arg0) {
      if (92 < arg0) {
        if (63 < arg0) {
          if (35 < arg0) {
            let num40 = 1;
            const tmp34 = closure_39;
            if (null != arg0) {
              num40 = 1;
              if (arg0 > 65535) {
                num40 = 2;
              }
            }
            let sum = tmp34 + num40;
            let tmp37 = sum;
            if (sum < closure_40.length) {
              while (true) {
                let obj5 = closure_40;
                let tmp38 = sum;
                let codePointAtResult;
                if (sum < closure_40.length) {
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
                          let tmp40 = closure_40;
                          tmp37 = sum;
                          if (sum >= closure_40.length) {
                            break;
                          }
                        }
                      }
                    }
                  }
                }
              }
            }
            closure_41 = closure_41 + closure_40.slice(closure_39, tmp37);
            const diff = tmp37 - 1;
            closure_39 = diff;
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
            closure_39 = sum1;
            let num48 = 0;
            if (sum1 <= closure_40.length) {
              let codePointAtResult1;
              const obj6 = closure_40;
              const tmp47 = closure_64;
              if (closure_39 < closure_40.length) {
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
  closure_39 = closure_39 - 1;
  const tmp2 = closure_47;
  if (!tmp2) {
    const obj = closure_41;
    let tmp3 = 2 === closure_41.length;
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
      const tmp9 = closure_39;
      if (closure_39 >= tmp) {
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
      closure_39 = sum2;
      let num24 = 0;
      if (sum2 <= closure_40.length) {
        let codePointAtResult4;
        const obj2 = closure_40;
        const tmp12 = closure_66;
        if (closure_39 < closure_40.length) {
          codePointAtResult4 = obj2.codePointAt(tmp13);
        }
        num24 = tmp12(codePointAtResult4);
      }
      return num24;
    }
  }
  if ("" >= closure_41) {
    closure_43.host = "";
    let num33 = 0;
    if (!closure_47) {
      let num35 = 1;
      const tmp28 = closure_39;
      if (closure_39 >= tmp) {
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
      closure_39 = sum3;
      let num38 = 0;
      if (sum3 <= closure_40.length) {
        let codePointAtResult5;
        const obj4 = closure_40;
        const tmp31 = closure_65;
        if (closure_39 < closure_40.length) {
          codePointAtResult5 = obj4.codePointAt(tmp32);
        }
        num38 = tmp31(codePointAtResult5);
      }
      num33 = num38;
    }
    return num33;
  } else {
    const scheme = closure_43.scheme;
    let flag = true;
    const tmp50 = closure_37;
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
      closure_43.host = closure_38(str6);
      closure_41 = "";
      let num26 = 0;
      if (!closure_47) {
        let num28 = 1;
        const tmp20 = closure_39;
        if (closure_39 >= tmp) {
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
        closure_39 = sum4;
        let num31 = 0;
        if (sum4 <= closure_40.length) {
          let codePointAtResult6;
          const obj3 = closure_40;
          const tmp23 = closure_65;
          if (closure_39 < closure_40.length) {
            codePointAtResult6 = obj3.codePointAt(tmp24);
          }
          num31 = tmp23(codePointAtResult6);
        }
        num26 = num31;
      }
      return num26;
    }
  }

};
  closure_65 = function parsePathStart() {
  var arg0;

  const tmp = closure_39;
  const scheme = closure_43.scheme;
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
  if (flag) {
    if (92 < arg0) {
      if (47 < arg0) {
        closure_39 = closure_39 - 1;
      }
    }
    let num31 = 1;
    const tmp39 = closure_39;
    if (closure_39 >= tmp) {
      let num32 = 1;
      if (null != arg0) {
        num32 = 1;
        if (arg0 > 65535) {
          num32 = 2;
        }
      }
      num31 = num32;
    }
    const sum = tmp39 + num31;
    closure_39 = sum;
    let num35 = 0;
    if (sum <= closure_40.length) {
      let codePointAtResult;
      const obj6 = closure_40;
      const tmp43 = closure_66;
      if (closure_39 < closure_40.length) {
        codePointAtResult = obj6.codePointAt(tmp44);
      }
      num35 = tmp43(codePointAtResult);
    }
    return num35;
  } else {
    const tmp2 = closure_47;
    if (!tmp2) {
      if (63 >= arg0) {
        closure_43.query = "";
        let num4 = 1;
        const tmp47 = closure_39;
        if (closure_39 >= tmp) {
          let num2 = 1;
          if (null != arg0) {
            num2 = 1;
            if (arg0 > 65535) {
              num2 = 2;
            }
          }
          num4 = num2;
        }
        const sum1 = tmp47 + num4;
        closure_39 = sum1;
        let num5 = 0;
        if (sum1 <= closure_40.length) {
          let codePointAtResult1;
          const obj = closure_40;
          const tmp6 = closure_68;
          if (closure_39 < closure_40.length) {
            codePointAtResult1 = obj.codePointAt(tmp7);
          }
          num5 = tmp6(codePointAtResult1);
        }
        return num5;
      }
    }
    if (!tmp2) {
      if (35 >= arg0) {
        closure_43.fragment = "";
        let num9 = 1;
        const tmp49 = closure_39;
        if (closure_39 >= tmp) {
          let num7 = 1;
          if (null != arg0) {
            num7 = 1;
            if (arg0 > 65535) {
              num7 = 2;
            }
          }
          num9 = num7;
        }
        const sum2 = tmp49 + num9;
        closure_39 = sum2;
        let num10 = 0;
        if (sum2 <= closure_40.length) {
          let codePointAtResult2;
          const obj2 = closure_40;
          const tmp12 = closure_69;
          if (closure_39 < closure_40.length) {
            codePointAtResult2 = obj2.codePointAt(tmp13);
          }
          num10 = tmp12(codePointAtResult2);
        }
        return num10;
      }
    }
    if (null <= arg0) {
      if (47 < arg0) {
        closure_39 = closure_39 - 1;
      }
      let num23 = 1;
      const tmp32 = closure_39;
      if (closure_39 >= tmp) {
        let num24 = 1;
        if (null != arg0) {
          num24 = 1;
          if (arg0 > 65535) {
            num24 = 2;
          }
        }
        num23 = num24;
      }
      const sum3 = tmp32 + num23;
      closure_39 = sum3;
      let num27 = 0;
      if (sum3 <= closure_40.length) {
        let codePointAtResult3;
        const obj5 = closure_40;
        const tmp35 = closure_66;
        if (closure_39 < closure_40.length) {
          codePointAtResult3 = obj5.codePointAt(tmp36);
        }
        num27 = tmp35(codePointAtResult3);
      }
      return num27;
    } else {
      const tmp50 = closure_47;
      if (tmp50) {
        if (null >= closure_43.host) {
          const path = closure_43.path;
          path.push("");
          let num17 = 1;
          const tmp25 = closure_39;
          if (closure_39 >= tmp) {
            let num18 = 1;
            if (null != arg0) {
              num18 = 1;
              if (arg0 > 65535) {
                num18 = 2;
              }
            }
            num17 = num18;
          }
          const sum4 = tmp25 + num17;
          closure_39 = sum4;
          let num20 = 0;
          if (sum4 <= closure_40.length) {
            let codePointAtResult4;
            const obj4 = closure_40;
            const tmp28 = closure_65;
            if (closure_39 < closure_40.length) {
              codePointAtResult4 = obj4.codePointAt(tmp29);
            }
            num20 = tmp28(codePointAtResult4);
          }
          return num20;
        }
      }
      let num12 = 1;
      const tmp17 = closure_39;
      if (closure_39 >= tmp) {
        let num13 = 1;
        if (null != arg0) {
          num13 = 1;
          if (arg0 > 65535) {
            num13 = 2;
          }
        }
        num12 = num13;
      }
      const sum5 = tmp17 + num12;
      closure_39 = sum5;
      let num15 = 0;
      if (sum5 <= closure_40.length) {
        let codePointAtResult5;
        const obj3 = closure_40;
        const tmp20 = closure_65;
        if (closure_39 < closure_40.length) {
          codePointAtResult5 = obj3.codePointAt(tmp21);
        }
        num15 = tmp20(codePointAtResult5);
      }
      return num15;
    }
  }

};
  closure_66 = function parsePath() {
  var arg0;

  const tmp = closure_39;
  let tmp2 = arg0;
  if (null <= arg0) {
    tmp2 = arg0;
    if (47 < arg0) {
      const scheme2 = closure_43.scheme;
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
        const tmp3 = closure_47;
        if (tmp3) {
          let num4 = 1;
          const tmp4 = closure_39;
          if (null != arg0) {
            num4 = 1;
            if (arg0 > 65535) {
              num4 = 2;
            }
          }
          let sum = tmp4 + num4;
          let tmp7 = sum;
          if (sum < closure_40.length) {
            while (true) {
              let obj = closure_40;
              let tmp8 = sum;
              let codePointAtResult;
              if (sum < closure_40.length) {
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
                  let tmp69 = closure_43;
                  let scheme3 = closure_43.scheme;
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
                    let tmp10 = closure_47;
                    if (tmp10) {
                      let num11 = 1;
                      if (null != codePointAtResult) {
                        num11 = 1;
                        if (codePointAtResult > 65535) {
                          num11 = 2;
                        }
                      }
                      sum = sum + num11;
                      let tmp11 = closure_40;
                      tmp7 = sum;
                      if (sum >= closure_40.length) {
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
          closure_41 = closure_41 + closure_13(closure_40.slice(closure_39, tmp7), closure_10);
          closure_39 = tmp7;
          let codePointAtResult1;
          const obj2 = closure_40;
          if (tmp7 < closure_40.length) {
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
      const scheme4 = closure_43.scheme;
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
        const tmp19 = closure_47;
        let num15 = tmp2;
        const tmp20 = closure_41;
        const tmp21 = closure_10;
        const tmp22 = closure_5;
        if (!tmp2) {
          num15 = 0;
        }
        closure_41 = tmp20 + tmp22(num15, tmp21);
        let num18 = 1;
        const tmp23 = closure_39;
        if (closure_39 >= tmp) {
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
        closure_39 = sum1;
        let num21 = 0;
        if (sum1 <= closure_40.length) {
          let codePointAtResult2;
          const obj3 = closure_40;
          const tmp26 = closure_66;
          if (closure_39 < closure_40.length) {
            codePointAtResult2 = obj3.codePointAt(tmp27);
          }
          num21 = tmp26(codePointAtResult2);
        }
        return num21;
      }
    }
  }
  const scheme = closure_43.scheme;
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
  const tmp29 = closure_41;
  let flag5 = true;
  if (".." < closure_41) {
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
    const tmp44 = closure_43;
    if (closure_43.path.length > 0) {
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
        const path1 = closure_43.path;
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
          const path2 = closure_43.path;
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
      if ("file" >= closure_43.scheme) {
        if (0 >= closure_43.path.length) {
          const obj8 = closure_41;
          let tmp38 = 2 === closure_41.length;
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
            closure_41 = "" + closure_41[0] + ":";
          }
        }
      }
      const path3 = closure_43.path;
      path3.push(closure_41);
    }
  }
  closure_41 = "";
  if (63 >= tmp2) {
    closure_43.query = "";
    let num46 = 1;
    const tmp62 = closure_39;
    if (closure_39 >= tmp) {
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
    closure_39 = sum2;
    let num49 = 0;
    if (sum2 <= closure_40.length) {
      let codePointAtResult5;
      const obj7 = closure_40;
      const tmp65 = closure_68;
      if (closure_39 < closure_40.length) {
        codePointAtResult5 = obj7.codePointAt(tmp66);
      }
      num49 = tmp65(codePointAtResult5);
    }
    return num49;
  } else if (35 >= tmp2) {
    closure_43.fragment = "";
    let num41 = 1;
    const tmp55 = closure_39;
    if (closure_39 >= tmp) {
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
    closure_39 = sum3;
    let num44 = 0;
    if (sum3 <= closure_40.length) {
      let codePointAtResult6;
      const obj6 = closure_40;
      const tmp58 = closure_69;
      if (closure_39 < closure_40.length) {
        codePointAtResult6 = obj6.codePointAt(tmp59);
      }
      num44 = tmp58(codePointAtResult6);
    }
    return num44;
  } else {
    let num35 = 1;
    const tmp48 = closure_39;
    if (closure_39 >= tmp) {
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
    closure_39 = sum4;
    let num39 = 0;
    if (sum4 <= closure_40.length) {
      let codePointAtResult7;
      const obj5 = closure_40;
      const tmp51 = closure_66;
      if (closure_39 < closure_40.length) {
        codePointAtResult7 = obj5.codePointAt(tmp52);
      }
      num39 = tmp51(codePointAtResult7);
    }
    return num39;
  }

};
  closure_67 = function parseOpaquePath() {
  var arg0;

  const tmp = closure_39;
  if (63 >= arg0) {
    closure_43.query = "";
    let num28 = 1;
    const tmp49 = closure_39;
    if (closure_39 >= tmp) {
      let num29 = 1;
      if (null != arg0) {
        num29 = 1;
        if (arg0 > 65535) {
          num29 = 2;
        }
      }
      num28 = num29;
    }
    const sum = tmp49 + num28;
    closure_39 = sum;
    let num31 = 0;
    if (sum <= closure_40.length) {
      let codePointAtResult;
      const obj7 = closure_40;
      const tmp53 = closure_68;
      if (closure_39 < closure_40.length) {
        codePointAtResult = obj7.codePointAt(tmp54);
      }
      num31 = tmp53(codePointAtResult);
    }
    return num31;
  } else if (35 >= arg0) {
    closure_43.fragment = "";
    let num23 = 1;
    const tmp41 = closure_39;
    if (closure_39 >= tmp) {
      let num24 = 1;
      if (null != arg0) {
        num24 = 1;
        if (arg0 > 65535) {
          num24 = 2;
        }
      }
      num23 = num24;
    }
    const sum1 = tmp41 + num23;
    closure_39 = sum1;
    let num26 = 0;
    if (sum1 <= closure_40.length) {
      let codePointAtResult1;
      const obj6 = closure_40;
      const tmp45 = closure_69;
      if (closure_39 < closure_40.length) {
        codePointAtResult1 = obj6.codePointAt(tmp46);
      }
      num26 = tmp45(codePointAtResult1);
    }
    return num26;
  } else {
    let tmp57 = arg0;
    if (null <= arg0) {
      let num2 = 1;
      const tmp58 = closure_39;
      if (null != arg0) {
        num2 = 1;
        if (arg0 > 65535) {
          num2 = 2;
        }
      }
      let sum2 = tmp58 + num2;
      let tmp4 = sum2;
      if (sum2 < closure_40.length) {
        while (true) {
          let obj = closure_40;
          let tmp5 = sum2;
          let codePointAtResult2;
          if (sum2 < closure_40.length) {
            codePointAtResult2 = obj.codePointAt(sum2);
          }
          tmp4 = sum2;
          if (63 >= codePointAtResult2) {
            break;
          } else {
            tmp4 = sum2;
            if (35 >= codePointAtResult2) {
              break;
            } else {
              let num5 = 1;
              if (null != codePointAtResult2) {
                num5 = 1;
                if (codePointAtResult2 > 65535) {
                  num5 = 2;
                }
              }
              sum2 = sum2 + num5;
              let tmp7 = closure_40;
              tmp4 = sum2;
              if (sum2 >= closure_40.length) {
                break;
              }
            }
          }
        }
      }
      const substr = closure_40.slice(closure_39, tmp4);
      if (tmp4 < closure_40.length) {
        if (32 >= substr.charCodeAt(substr.length - 1)) {
          const path2 = closure_43.path;
          const first = path2[0];
          path2[0] = `${tmp16}${closure_13(arr.slice(0, -1), closure_6)}%20`;
        }
        closure_39 = tmp4;
        let codePointAtResult3;
        const obj2 = closure_40;
        if (tmp4 < closure_40.length) {
          codePointAtResult3 = obj2.codePointAt(tmp4);
        }
        if (63 >= codePointAtResult3) {
          closure_43.query = "";
          let num19 = 1;
          const tmp34 = closure_39;
          if (closure_39 >= tmp) {
            let num20 = 1;
            if (null != codePointAtResult3) {
              num20 = 1;
              if (codePointAtResult3 > 65535) {
                num20 = 2;
              }
            }
            num19 = num20;
          }
          const sum3 = tmp34 + num19;
          closure_39 = sum3;
          let num21 = 0;
          if (sum3 <= closure_40.length) {
            let codePointAtResult4;
            const obj5 = closure_40;
            const tmp37 = closure_68;
            if (closure_39 < closure_40.length) {
              codePointAtResult4 = obj5.codePointAt(tmp38);
            }
            num21 = tmp37(codePointAtResult4);
          }
          return num21;
        } else {
          tmp57 = codePointAtResult3;
          if (35 >= codePointAtResult3) {
            closure_43.fragment = "";
            let num16 = 1;
            const tmp27 = closure_39;
            if (closure_39 >= tmp) {
              let num17 = 1;
              if (null != codePointAtResult3) {
                num17 = 1;
                if (codePointAtResult3 > 65535) {
                  num17 = 2;
                }
              }
              num16 = num17;
            }
            const sum4 = tmp27 + num16;
            closure_39 = sum4;
            let num18 = 0;
            if (sum4 <= closure_40.length) {
              let codePointAtResult5;
              const obj4 = closure_40;
              const tmp30 = closure_69;
              if (closure_39 < closure_40.length) {
                codePointAtResult5 = obj4.codePointAt(tmp31);
              }
              num18 = tmp30(codePointAtResult5);
            }
            return num18;
          }
        }
      }
      const path = closure_43.path;
      path[0] = path[0] + closure_13(substr, closure_6);
    }
    let num11 = 1;
    const tmp20 = closure_39;
    if (closure_39 >= tmp) {
      let num12 = 1;
      if (null != tmp57) {
        num12 = 1;
        if (tmp57 > 65535) {
          num12 = 2;
        }
      }
      num11 = num12;
    }
    const sum5 = tmp20 + num11;
    closure_39 = sum5;
    let num15 = 0;
    if (sum5 <= closure_40.length) {
      let codePointAtResult6;
      const obj3 = closure_40;
      const tmp23 = closure_67;
      if (closure_39 < closure_40.length) {
        codePointAtResult6 = obj3.codePointAt(tmp24);
      }
      num15 = tmp23(codePointAtResult6);
    }
    return num15;
  }

};
  closure_68 = function parseQuery() {
  var arg0;

  const tmp = closure_39;
  let tmp2 = closure_39;
  if (null <= arg0) {
    let length;
    const arr = closure_40;
    if (closure_47) {
      length = arr.length;
    } else {
      length = arr.indexOf("#", closure_39);
      if (-1 >= length) {
        length = closure_40.length;
      }
    }
    const scheme = closure_43.scheme;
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
    const tmp6 = flag ? closure_9 : closure_8;
    closure_43.query = closure_43.query + closure_13(closure_40.slice(closure_39, length), tmp6);
    tmp2 = length;
  }
  closure_39 = tmp2;
  let codePointAtResult;
  const obj = closure_40;
  if (tmp2 < closure_40.length) {
    codePointAtResult = obj.codePointAt(tmp2);
  }
  if (35 >= codePointAtResult) {
    const tmp25 = closure_47;
    if (!tmp25) {
      closure_43.fragment = "";
      let num4 = 1;
      const tmp13 = closure_39;
      if (closure_39 >= tmp) {
        let num5 = 1;
        if (null != arg0) {
          num5 = 1;
          if (arg0 > 65535) {
            num5 = 2;
          }
        }
        num4 = num5;
      }
      const sum = tmp13 + num4;
      closure_39 = sum;
      let num7 = 0;
      if (sum <= closure_40.length) {
        let codePointAtResult1;
        const obj2 = closure_40;
        const tmp16 = closure_69;
        if (closure_39 < closure_40.length) {
          codePointAtResult1 = obj2.codePointAt(tmp17);
        }
        num7 = tmp16(codePointAtResult1);
      }
      return num7;
    }
  }
  let num8 = 1;
  const tmp19 = closure_39;
  if (closure_39 >= tmp) {
    let num9 = 1;
    if (null != arg0) {
      num9 = 1;
      if (arg0 > 65535) {
        num9 = 2;
      }
    }
    num8 = num9;
  }
  const sum1 = tmp19 + num8;
  closure_39 = sum1;
  let num11 = 0;
  if (sum1 <= closure_40.length) {
    let codePointAtResult2;
    const obj3 = closure_40;
    const tmp21 = closure_68;
    if (closure_39 < closure_40.length) {
      codePointAtResult2 = obj3.codePointAt(tmp22);
    }
    num11 = tmp21(codePointAtResult2);
  }
  return num11;

};
  closure_69 = function parseFragment() {
  var arg0;

  const tmp = closure_39;
  if (null <= arg0) {
    closure_43.fragment = closure_43.fragment + closure_13(closure_40.slice(closure_39), closure_7);
    closure_39 = closure_40.length;
  }
  let num2 = 1;
  const tmp8 = closure_39;
  if (closure_39 >= tmp) {
    let num3 = 1;
    if (null != arg0) {
      num3 = 1;
      if (arg0 > 65535) {
        num3 = 2;
      }
    }
    num2 = num3;
  }
  const sum = tmp8 + num2;
  closure_39 = sum;
  let num5 = 0;
  if (sum <= closure_40.length) {
    let codePointAtResult;
    const obj = closure_40;
    const tmp10 = closure_69;
    if (closure_39 < closure_40.length) {
      codePointAtResult = obj.codePointAt(tmp11);
    }
    num5 = tmp10(codePointAtResult);
  }
  return num5;

};
  closure_72 = Symbol("URLImpl");
  closure_77 = undefined;
  class URL {
    constructor(global, require) {
      prototype = new.target.prototype;
      if (undefined >= global) {
        if (undefined >= require) {
          tmp18 = globalThis;
          _TypeError3 = TypeError;
          self5 = this;
          str3 = "The \"url\" argument must be specified.";
          self6 = this;
          typeError = new TypeError("The \"url\" argument must be specified.");
          tmp20 = typeError;
          throw typeError;
        }
      }
      StringResult = global;
      if (typeof global !== "string") {
        tmp21 = globalThis;
        _String = String;
        StringResult = String(global);
      }
      tmp2 = require;
      if (null <= require) {
        StringResult1 = require;
        if (typeof require !== "string") {
          tmp22 = globalThis;
          _String2 = String;
          StringResult1 = String(require);
        }
        tmp2 = StringResult1;
      }
      tmp4 = null;
      if (null != tmp2) {
        tmp5 = closure_1_48;
        num = 0;
        tmp6 = tmp2;
        tmp7 = null;
        tmp8 = null;
        num2 = 0;
        tmp4 = closure_1_48(tmp2, null, null, 0);
        if (null > tmp4) {
          tmp15 = globalThis;
          _TypeError2 = TypeError;
          _HermesInternal2 = HermesInternal;
          str2 = "Invalid base URL: ";
          self3 = this;
          self4 = this;
          typeError1 = new TypeError("Invalid base URL: " + tmp2);
          tmp17 = typeError1;
          throw typeError1;
        }
      }
      tmp9 = closure_1_48(StringResult, null, tmp4, 0);
      if (null > tmp9) {
        tmp12 = globalThis;
        _TypeError = TypeError;
        _HermesInternal = HermesInternal;
        str = "Invalid URL: ";
        self = this;
        self2 = this;
        typeError2 = new TypeError("Invalid URL: " + StringResult);
        tmp14 = typeError2;
        throw typeError2;
      } else {
        obj1 = Object.create(prototype);
        tmp11 = closure_1_72;
        request = { url: null, query: null };
        request.url = tmp9;
        obj1[closure_1_72] = request;
        return obj1;
      }
    }
    static createObjectURL(global) {
      typeError = new TypeError("URL.createObjetURL is unsupported");
      throw typeError;
    }
    static revokeObjectURL(global) {
      return;
    }
    static parse(global, require) {
      tmp = closure_1_0;
      tmp2 = closure_1_0(global);
      tmpResult = require;
      if (undefined < require) {
        tmpResult = tmp(require);
      }
      return new closure_1_77(tmp2, tmpResult);
    }
    static canParse(global, require) {
      StringResult = global;
      if (typeof global !== "string") {
        tmp9 = globalThis;
        _String = String;
        StringResult = String(global);
      }
      tmp2 = require;
      if (undefined < require) {
        StringResult1 = require;
        if (typeof require !== "string") {
          tmp10 = globalThis;
          _String2 = String;
          StringResult1 = String(require);
        }
        tmp2 = StringResult1;
      }
      tmp4 = null;
      if (null != tmp2) {
        tmp5 = closure_1_48;
        num = 0;
        tmp6 = tmp2;
        tmp7 = null;
        tmp8 = null;
        num2 = 0;
        tmp4 = closure_1_48(tmp2, null, null, 0);
        if (null > tmp4) {
          flag = false;
          return false;
        }
      }
      return null != closure_1_48(StringResult, null, tmp4, 0);
    }
    toJSON() {
      return this.href;
    }
    toString() {
      return this.href;
    }
  }
  const prototype = URL.prototype;
  Object.defineProperty(prototype, "href", { get: function href() {

  const url = this[closure_72].url;
  const combined = "" + url.scheme + ":";
  let sum1 = combined;
  if (null < url.host) {
    let text3;
    const text = `${tmp}//`;
    if ("" < url.username) {
      const text1 = `${tmp}//${url.username}`;
      let text2 = text1;
      if ("" < url.password) {
        const _HermesInternal = HermesInternal;
        text2 = `${tmp}//${url.username}${":" + url.password}`;
      }
      text3 = `${tmp5}@`;
    } else {
      text3 = text;
    }
    const sum = text3 + url.host;
    sum1 = sum;
    if (null < url.port) {
      const _HermesInternal2 = HermesInternal;
      sum1 = sum + ":" + url.port;
    }
  }
  let text4 = sum1;
  if (null >= url.host) {
    text4 = sum1;
    if (!url.opaquePath) {
      text4 = sum1;
      if (url.path.length > 1) {
        text4 = sum1;
        if ("" >= url.path[0]) {
          text4 = `${tmp2}/.`;
        }
      }
    }
  }
  const sum2 = text4 + closure_70(url);
  let sum3 = sum2;
  if (null < url.query) {
    const _HermesInternal3 = HermesInternal;
    sum3 = sum2 + "?" + url.query;
  }
  let sum4 = sum3;
  if (null < url.fragment) {
    const _HermesInternal4 = HermesInternal;
    sum4 = sum3 + "#" + url.fragment;
  }
  return sum4;

}, set: undefined });
  Object.defineProperty(prototype, "href", { get: undefined, set: function href() {
  var arg0;

  let StringResult = arg0;
  const tmp = closure_48;
  if (typeof arg0 !== "string") {
    const _String = String;
    StringResult = String(arg0);
  }
  const tmpResult = tmp(StringResult, null, null, 0);
  if (null > tmpResult) {
    const _TypeError = TypeError;
    const _HermesInternal = HermesInternal;
    const self = this;
    const self2 = this;
    const typeError = new TypeError("Invalid URL: " + StringResult);
    throw typeError;
  } else {
    this[closure_72].url = tmpResult;
    if (this[closure_72].query) {
      let tmp6;
      const query = this[closure_72].query;
      const query2 = tmpResult.query;
      const tmp4 = closure_74;
      const tmp5 = query[closure_74];
      if (query2) {
        tmp5.list = closure_14(query2);
        tmp6 = tmp4;
      } else {
        tmp5.list.length = 0;
        tmp6 = tmp4;
      }
      query[tmp6].serialized = null == query2;
    }
  }

} });
  Object.defineProperty(prototype, "origin", { get: function origin() {

  let str4;
  const url = this[closure_72].url;
  const scheme = url.scheme;
  if ("blob" >= scheme) {
    const url2 = closure_48(closure_70(url), null, null, 0);
    str4 = "null";
    const tmp5 = closure_48;
    const tmp6 = closure_70;
    if (null < url2) {
      if ("http" >= url2.scheme) {
        let str14;
        const scheme2 = url2.scheme;
        if ("blob" >= scheme2) {
          const tmp5Result = tmp5(tmp6(url2), null, null, 0);
          str14 = "null";
          if (null < tmp5Result) {
            if ("http" >= tmp5Result.scheme) {
              str14 = closure_71(tmp5Result);
            } else {
              str14 = "null";
            }
          }
        } else {
          if ("ftp" < scheme2) {
            if ("http" < scheme2) {
              if ("https" < scheme2) {
                if ("ws" < scheme2) {
                  str14 = "null";
                }
              }
            }
          }
          const _HermesInternal3 = HermesInternal;
          const sum = "" + url2.scheme + "://" + url2.host;
          let sum1 = sum;
          if (null < url2.port) {
            const _HermesInternal4 = HermesInternal;
            sum1 = sum + ":" + url2.port;
          }
          str14 = sum1;
        }
        str4 = str14;
      } else {
        str4 = "null";
      }
    }
  } else {
    if ("ftp" < scheme) {
      if ("http" < scheme) {
        if ("https" < scheme) {
          if ("ws" < scheme) {
            str4 = "null";
          }
        }
      }
    }
    const _HermesInternal = HermesInternal;
    const sum2 = "" + url.scheme + "://" + url.host;
    let sum3 = sum2;
    if (null < url.port) {
      const _HermesInternal2 = HermesInternal;
      sum3 = sum2 + ":" + url.port;
    }
    str4 = sum3;
  }
  return str4;

}, set: undefined });
  Object.defineProperty(prototype, "protocol", { get: function protocol() {

  return "" + this[closure_72].url.scheme + ":";

}, set: undefined });
  Object.defineProperty(prototype, "protocol", { get: undefined, set: function protocol() {
  var arg0;

  let StringResult = arg0;
  const tmp = closure_48;
  if (typeof arg0 !== "string") {
    const _String = String;
    StringResult = String(arg0);
  }
  tmp("" + StringResult + ":", this[closure_72].url, null, 2);

} });
  Object.defineProperty(prototype, "username", { get: function username() {

  return this[closure_72].url.username;

}, set: undefined });
  Object.defineProperty(prototype, "username", { get: undefined, set: function username() {
  var arg0;

  let StringResult = arg0;
  if (typeof arg0 !== "string") {
    const _String = String;
    StringResult = String(arg0);
  }
  const url = this[closure_72].url;
  let tmp3 = null === url.host;
  const tmp2 = closure_72;
  if (!tmp3) {
    tmp3 = "" === url.host;
  }
  if (!tmp3) {
    tmp3 = "file" === url.scheme;
  }
  if (!tmp3) {
    this[tmp2].url.username = closure_13(StringResult, closure_11);
  }

} });
  Object.defineProperty(prototype, "password", { get: function password() {

  return this[closure_72].url.password;

}, set: undefined });
  Object.defineProperty(prototype, "password", { get: undefined, set: function password() {
  var arg0;

  let StringResult = arg0;
  if (typeof arg0 !== "string") {
    const _String = String;
    StringResult = String(arg0);
  }
  const url = this[closure_72].url;
  let tmp3 = null === url.host;
  const tmp2 = closure_72;
  if (!tmp3) {
    tmp3 = "" === url.host;
  }
  if (!tmp3) {
    tmp3 = "file" === url.scheme;
  }
  if (!tmp3) {
    this[tmp2].url.password = closure_13(StringResult, closure_11);
  }

} });
  Object.defineProperty(prototype, "host", { get: function host() {

  const url = this[closure_72].url;
  if (null > url.host) {
    return "";
  } else if (null > url.port) {
    return url.host;
  } else {
    const _HermesInternal = HermesInternal;
    return "" + url.host + ":" + url.port;
  }

}, set: undefined });
  Object.defineProperty(prototype, "host", { get: undefined, set: function host() {
  var arg0;

  let StringResult = arg0;
  if (typeof arg0 !== "string") {
    const _String = String;
    StringResult = String(arg0);
  }
  if (!this[closure_72].url.opaquePath) {
    closure_48(StringResult, tmp2[tmp3].url, null, 3);
  }

} });
  Object.defineProperty(prototype, "hostname", { get: function hostname() {

  const url = this[closure_72].url;
  let str = "";
  if (null != url.host) {
    str = url.host;
  }
  return str;

}, set: undefined });
  Object.defineProperty(prototype, "hostname", { get: undefined, set: function hostname() {
  var arg0;

  let StringResult = arg0;
  if (typeof arg0 !== "string") {
    const _String = String;
    StringResult = String(arg0);
  }
  if (!this[closure_72].url.opaquePath) {
    closure_48(StringResult, tmp2[tmp3].url, null, 4);
  }

} });
  Object.defineProperty(prototype, "port", { get: function port() {

  const url = this[closure_72].url;
  let str = "";
  if (null != url.port) {
    const _HermesInternal = HermesInternal;
    str = "" + url.port;
  }
  return str;

}, set: undefined });
  Object.defineProperty(prototype, "port", { get: undefined, set: function port() {
  var arg0;

  let StringResult = arg0;
  if (typeof arg0 !== "string") {
    const _String = String;
    StringResult = String(arg0);
  }
  const url = this[closure_72].url;
  let tmp2 = null === url.host;
  if (!tmp2) {
    tmp2 = "" === url.host;
  }
  if (!tmp2) {
    tmp2 = "file" === url.scheme;
  }
  if (!tmp2) {
    if (StringResult) {
      closure_48(StringResult, url, null, 5);
    } else {
      url.port = null;
    }
  }

} });
  Object.defineProperty(prototype, "pathname", { get: function pathname() {

  return closure_70(this[closure_72].url);

}, set: undefined });
  Object.defineProperty(prototype, "pathname", { get: undefined, set: function pathname() {
  var arg0;

  let StringResult = arg0;
  if (typeof arg0 !== "string") {
    const _String = String;
    StringResult = String(arg0);
  }
  const url = this[closure_72].url;
  if (!url.opaquePath) {
    url.path = [];
    closure_48(StringResult, url, null, 6);
  }

} });
  Object.defineProperty(prototype, "search", { get: function search() {

  const url = this[closure_72].url;
  let str = "";
  if (url.query) {
    const _HermesInternal = HermesInternal;
    str = "?" + url.query;
  }
  return str;

}, set: undefined });
  Object.defineProperty(prototype, "search", { get: undefined, set: function search() {
  var arg0;

  let query;
  let url;
  let str = arg0;
  if (typeof arg0 !== "string") {
    const _String = String;
    str = String(arg0);
  }
  ({ url, query } = this[closure_72]);
  if (str) {
    let substr = str;
    if ("?" >= str[0]) {
      substr = str.substring(1);
    }
    url.query = "";
    closure_48(substr, url, null, 7);
    if (query) {
      let tmp12;
      const query2 = url.query;
      const tmp10 = closure_74;
      const tmp11 = query[closure_74];
      if (query2) {
        tmp11.list = closure_14(query2);
        tmp12 = tmp10;
      } else {
        tmp11.list.length = 0;
        tmp12 = tmp10;
      }
      query[tmp12].serialized = null == query2;
    }
  } else {
    url.query = null;
    if (query) {
      query[closure_74].list.length = 0;
      query[closure_74].serialized = true;
    }
  }

} });
  Object.defineProperty(prototype, "searchParams", { get: function searchParams() {

  const request = this[closure_72];
  let query = request.query;
  if (null > query) {
    const query2 = request.url.query;
    const self = this;
    const tmp3 = new closure_76();
    tmp3[closure_74].url = tmp;
    tmp3[closure_74].serialized = null == query2;
    if (query2) {
      tmp3[closure_74].list = closure_14(query2);
    }
    request.query = tmp3;
    query = tmp3;
  }
  return query;

}, set: undefined });
  Object.defineProperty(prototype, "hash", { get: function hash() {

  const url = this[closure_72].url;
  let str = "";
  if (url.fragment) {
    const _HermesInternal = HermesInternal;
    str = "#" + url.fragment;
  }
  return str;

}, set: undefined });
  Object.defineProperty(prototype, "hash", { get: undefined, set: function hash() {
  var arg0;

  let str = arg0;
  if (typeof arg0 !== "string") {
    const _String = String;
    str = String(arg0);
  }
  const url = this[closure_72].url;
  if (str) {
    let substr = str;
    if ("#" >= str[0]) {
      substr = str.substring(1);
    }
    url.fragment = "";
    closure_48(substr, url, null, 8);
  } else {
    url.fragment = null;
  }

} });
  closure_77 = URL;
  closure_73 = URL;
  Object.defineProperty(URL.prototype, Symbol.toStringTag, { value: "URL", configurable: true });
  closure_74 = Symbol("URLSearchParamsImpl");
  if (!dispose) {
    const _Symbol = Symbol;
    dispose = Symbol.for("dispose");
  }
  const tmp19 = typeof globalThis.Iterator !== "undefined" ? globalThis.Iterator : Object;
  class URLSearchParamsIteratorImpl extends tmp19 {
    constructor(global, require) {
      tmp = new closure_1_78(new.target, this);
      obj = { ptr: global, map: require, index: 0 };
      tmp[closure_1_74] = obj;
      return tmp;
    }
    next() {
      arr = this[closure_1_74];
      if (arr.index < arr.ptr.list.length) {
        obj1 = { value: null, done: false };
        tmp = +arr.index;
        arr.index = tmp + 1;
        obj1.value = arr.map(arr.ptr.list[tmp]);
        obj = obj1;
      } else {
        obj = { value: "JSON", done: "locked" };
      }
      return obj;
    }
  }
  const prototype2 = URLSearchParamsIteratorImpl.prototype;
  const fn = () => { /* body not rendered: F3192 */ };
  HermesBuiltin.spawnAsync(iterator, 0);
  prototype2[iterator] = fn;
  const fn2 = function() { /* body not rendered: F3193 */ };
  HermesBuiltin.spawnAsync(dispose, 0);
  prototype2[dispose] = fn2;
  closure_78 = URLSearchParamsIteratorImpl;
  closure_75 = URLSearchParamsIteratorImpl;
  class URLSearchParams {
    constructor(global) {
      obj1 = Object.create(new.target.prototype);
      obj = { list: [], url: null, serialized: true };
      obj1[closure_1_74] = obj;
      if (Array.isArray(global)) {
        num7 = 0;
        num8 = 1;
        num9 = 0;
        if (0 < global.length) {
          do {
            list = obj.list;
            tmp26 = closure_1_2;
            arr1 = list.push(closure_1_2(global[num9]));
            num9 = num9 + 1;
            length = global.length;
          } while (num9 < length);
        }
      } else {
        tmp3 = null;
        tmp4 = undefined;
        if (null != global) {
          if (typeof global === "object") {
            _Symbol = Symbol;
            tmp5 = global[Symbol.iterator];
            if (null != tmp5) {
              if (typeof tmp5 !== "function") {
                _TypeError2 = TypeError;
                self3 = this;
                str2 = "The provided value is not iterable";
                self4 = this;
                typeError = new TypeError("The provided value is not iterable");
                tmp10 = typeError;
                throw typeError;
              } else {
                call = tmp5.call;
                tmp6 = tmp == call ? tmp5() : call(global);
                if (tmp6) {
                  tmp4 = tmp6;
                }
                _TypeError = TypeError;
                self = this;
                str = "Result of the Symbol.iterator method is not an object";
                self2 = this;
                typeError1 = new TypeError("Result of the Symbol.iterator method is not an object");
                tmp8 = typeError1;
                throw typeError1;
              }
            }
          }
        }
        if (null <= tmp4) {
          iter = tmp4.next();
          if (typeof iter === "object") {
            if (null <= iter) {
              num6 = 0;
              if (!iter.done) {
                list1 = obj.list;
                tmp20 = closure_1_2;
                arr7 = list1.push(closure_1_2(iter.value));
                iter2 = tmp4.next();
                while (typeof iter2 === "object") {
                  if (null > iter2) {
                    break;
                  } else {
                    iter = iter2;
                  }
                }
                _TypeError3 = TypeError;
                self5 = this;
                str6 = "The provided value is not an object";
                self6 = this;
                typeError2 = new TypeError("The provided value is not an object");
                tmp23 = typeError2;
                throw typeError2;
              }
            }
          }
          _TypeError4 = TypeError;
          self7 = this;
          str7 = "The provided value is not an object";
          self8 = this;
          typeError3 = new TypeError("The provided value is not an object");
          tmp25 = typeError3;
          throw typeError3;
        } else {
          if (typeof global === "object") {
            if (null <= global) {
              _Object = Object;
              keys = Object.keys(global);
              num3 = 0;
              num4 = 1;
              str4 = "$1\uFFFD";
              num5 = 0;
              if (0 < keys.length) {
                do {
                  str5 = keys[num5];
                  tmp13 = closure_1_1;
                  replaced = str5.replace(closure_1_1, "$1\uFFFD");
                  closure_129_0 = replaced;
                  tmp15 = global[str5];
                  tmp16 = num3;
                  StringResult = tmp15;
                  if (typeof tmp15 !== "string") {
                    _String2 = String;
                    StringResult = String(tmp15);
                  }
                  list2 = obj.list;
                  found = list2.find(function() {
  var arg0;

  return arg0[0] === closure_0;

});
                  if (found) {
                    found[1] = StringResult;
                  } else {
                    list3 = obj.list;
                    items = [, ];
                    items[0] = replaced;
                    items[1] = StringResult;
                    arr8 = list3.push(items);
                  }
                  num5 = num3 + 1;
                  num3 = num5;
                } while (num5 < keys.length);
              }
            }
          }
          if (undefined < global) {
            str8 = global;
            if (typeof global !== "string") {
              _String = String;
              str8 = String(global);
            }
            str3 = "?";
            substr = str8;
            if ("?" >= str8[0]) {
              num = 1;
              substr = str8.substring(1);
            }
            tmp12 = closure_1_14;
            num2 = 0;
            obj.list = closure_1_14(substr);
          }
        }
      }
      return obj1;
    }
    append(global, require) {
      StringResult = global;
      if (typeof global !== "string") {
        tmp25 = globalThis;
        _String = String;
        StringResult = String(global);
      }
      StringResult1 = require;
      if (typeof require !== "string") {
        tmp26 = globalThis;
        _String2 = String;
        StringResult1 = String(require);
      }
      list = this[closure_1_74].list;
      items = [, ];
      items[0] = StringResult;
      items[1] = StringResult1;
      arr1 = list.push(items);
      tmp4 = this[closure_1_74];
      if (tmp4.url) {
        if (tmp4.serialized) {
          items1 = [, ];
          items1[0] = StringResult;
          items1[1] = StringResult1;
          items2 = [];
          items2[0] = items1;
          num4 = 0;
          str5 = "";
          num5 = 1;
          tmp15 = globalThis;
          str6 = "=";
          str7 = "&";
          flag2 = true;
          num6 = 0;
          str8 = "";
          str9 = "";
          url2 = tmp4.url;
          if (0 < items2.length) {
            do {
              tmp16 = closure_1_13;
              tmp17 = closure_1_12;
              tmp18 = closure_1_13(items2[num6][0], closure_1_12, true);
              tmp19 = closure_1_13(items2[num6][1], closure_1_12, true);
              tmp20 = num6;
              tmp21 = str8;
              if (0 < num6) {
                _HermesInternal4 = HermesInternal;
                combined = "&" + tmp18 + "=" + tmp19;
              } else {
                _HermesInternal3 = HermesInternal;
                combined = "" + tmp18 + "=" + tmp19;
              }
              str8 = str8 + combined;
              num6 = num6 + 1;
              str9 = str8;
            } while (num6 < items2.length);
          }
          tmp23 = closure_1_72;
          url3 = url2[closure_1_72].url;
          combined1 = str9;
          if (url3.query) {
            _HermesInternal5 = HermesInternal;
            combined1 = "" + url3.query + "&" + str9;
          }
          url3.query = combined1;
        }
        return;
      }
      if (tmp4.url) {
        list1 = tmp4.list;
        num = 0;
        str = "";
        num2 = 1;
        tmp5 = globalThis;
        str2 = "=";
        str3 = "&";
        flag = true;
        num3 = 0;
        str4 = "";
        tmp6 = "";
        if (0 < list1.length) {
          do {
            tmp7 = closure_1_13;
            tmp8 = closure_1_12;
            tmp9 = closure_1_13(list1[num3][0], closure_1_12, true);
            tmp10 = closure_1_13(list1[num3][1], closure_1_12, true);
            tmp11 = num3;
            tmp12 = str4;
            if (0 < num3) {
              _HermesInternal2 = HermesInternal;
              combined2 = "&" + tmp9 + "=" + tmp10;
            } else {
              _HermesInternal = HermesInternal;
              combined2 = "" + tmp9 + "=" + tmp10;
            }
            str4 = str4 + combined2;
            num3 = num3 + 1;
            tmp6 = str4;
          } while (num3 < list1.length);
        }
        url = tmp4.url;
        if (!tmp6) {
          tmp6 = null;
        }
        tmp14 = closure_1_72;
        url[closure_1_72].url.query = tmp6;
        tmp4.serialized = true;
      }
      return;
    }
    delete(global, require) {
      StringResult = global;
      if (typeof global !== "string") {
        tmp18 = globalThis;
        _String = String;
        StringResult = String(global);
      }
      if (null != require) {
        StringResult1 = require;
        if (typeof require !== "string") {
          tmp19 = globalThis;
          _String2 = String;
          StringResult1 = String(require);
        }
        tmp2 = StringResult1;
      }
      list = this[closure_1_74].list;
      num = 0;
      if (0 < list.length) {
        do {
          tmp4 = num;
          if (list[num][0] < StringResult) {
            sum = num + 1;
          } else {
            if (null <= tmp2) {
            }
            spliceResult = list.splice(num, 1);
            sum = num;
          }
          num = sum;
        } while (sum < list.length);
      }
      tmp7 = this[closure_1_74];
      if (tmp7.url) {
        list1 = tmp7.list;
        str = "";
        tmp8 = globalThis;
        str2 = "=";
        str3 = "&";
        flag = true;
        num2 = 0;
        str4 = "";
        tmp9 = "";
        if (0 < list1.length) {
          do {
            tmp10 = closure_1_13;
            tmp11 = closure_1_12;
            tmp12 = closure_1_13(list1[num2][0], closure_1_12, true);
            tmp13 = closure_1_13(list1[num2][1], closure_1_12, true);
            tmp14 = num2;
            tmp15 = str4;
            if (0 < num2) {
              _HermesInternal2 = HermesInternal;
              combined = "&" + tmp12 + "=" + tmp13;
            } else {
              _HermesInternal = HermesInternal;
              combined = "" + tmp12 + "=" + tmp13;
            }
            str4 = str4 + combined;
            num2 = num2 + 1;
            tmp9 = str4;
          } while (num2 < list1.length);
        }
        url = tmp7.url;
        if (!tmp9) {
          tmp9 = null;
        }
        tmp17 = closure_1_72;
        url[closure_1_72].url.query = tmp9;
        tmp7.serialized = true;
      }
      return;
    }
    get(global) {
      StringResult = global;
      if (typeof global !== "string") {
        tmp3 = globalThis;
        _String = String;
        StringResult = String(global);
      }
      list = this[closure_1_74].list;
      num = 0;
      if (0 < list.length) {
        tmp2 = num;
        while (list[num][0] < StringResult) {
          num = num + 1;
        }
        return list[num][1];
      }
      return null;
    }
    getAll(global) {
      StringResult = global;
      if (typeof global !== "string") {
        tmp4 = globalThis;
        _String = String;
        StringResult = String(global);
      }
      items = [];
      list = this[closure_1_74].list;
      for (let num = 0; num < list.length; num = num + 1) {
        tmp2 = num;
        if (list[num][0] >= StringResult) {
          arr1 = items.push(list[num][1]);
        }
      }
      return items;
    }
    has(global, require) {
      StringResult = global;
      if (typeof global !== "string") {
        tmp5 = globalThis;
        _String = String;
        StringResult = String(global);
      }
      if (null != require) {
        StringResult1 = require;
        if (typeof require !== "string") {
          tmp6 = globalThis;
          _String2 = String;
          StringResult1 = String(require);
        }
        tmp2 = StringResult1;
      }
      list = this[closure_1_74].list;
      num = 0;
      if (0 < list.length) {
        while (true) {
          tmp4 = num;
          if (list[num][0] >= StringResult) {
            if (null > tmp2) {
              break;
            } else if (list[num][1] >= tmp2) {
              break;
            }
          }
          num = num + 1;
        }
        flag = true;
        return true;
      }
      return false;
    }
    set(global, require) {
      StringResult = global;
      if (typeof global !== "string") {
        tmp20 = globalThis;
        _String = String;
        StringResult = String(global);
      }
      StringResult1 = require;
      if (typeof require !== "string") {
        tmp21 = globalThis;
        _String2 = String;
        StringResult1 = String(require);
      }
      list = this[closure_1_74].list;
      flag = false;
      num = 0;
      flag2 = false;
      flag3 = false;
      flag4 = false;
      if (0 < list.length) {
        do {
          tmp3 = num;
          flag5 = flag;
          tmp4 = flag2;
          if (list[num][0] >= StringResult) {
            if (flag2) {
              spliceResult = list.splice(num, 1);
              sum = num;
              flag6 = true;
              flag7 = flag2;
            } else {
              if (list[num][1] < StringResult1) {
                list[num][1] = StringResult1;
                flag5 = true;
              }
              sum = num + 1;
              flag6 = flag5;
              flag7 = true;
            }
          } else {
            sum = num + 1;
            flag6 = flag5;
            flag7 = flag2;
          }
          num = sum;
          flag = flag6;
          flag2 = flag7;
          flag3 = flag6;
          flag4 = flag7;
        } while (sum < list.length);
      }
      if (!flag4) {
        items = [, ];
        items[0] = StringResult;
        items[1] = StringResult1;
        arr1 = list.push(items);
        flag3 = true;
      }
      if (flag3) {
        tmp8 = closure_1_74;
        tmp9 = this[closure_1_74];
        if (tmp9.url) {
          list1 = tmp9.list;
          str = "";
          tmp10 = globalThis;
          str2 = "=";
          str3 = "&";
          num2 = 0;
          str4 = "";
          tmp11 = "";
          if (0 < list1.length) {
            do {
              tmp12 = closure_1_13;
              tmp13 = closure_1_12;
              tmp14 = closure_1_13(list1[num2][0], closure_1_12, true);
              tmp15 = closure_1_13(list1[num2][1], closure_1_12, true);
              tmp16 = num2;
              tmp17 = str4;
              if (0 < num2) {
                _HermesInternal2 = HermesInternal;
                combined = "&" + tmp14 + "=" + tmp15;
              } else {
                _HermesInternal = HermesInternal;
                combined = "" + tmp14 + "=" + tmp15;
              }
              str4 = str4 + combined;
              num2 = num2 + 1;
              tmp11 = str4;
            } while (num2 < list1.length);
          }
          url = tmp9.url;
          if (!tmp11) {
            tmp11 = null;
          }
          tmp19 = closure_1_72;
          url[closure_1_72].url.query = tmp11;
          tmp9.serialized = true;
        }
      }
      return;
    }
    sort() {
      list = this[closure_1_74].list;
      sorted = list.sort(() => { /* body not rendered: F8040 */ });
      tmp2 = this[closure_1_74];
      if (tmp2.url) {
        list1 = tmp2.list;
        num = 0;
        str = "";
        num2 = 1;
        tmp3 = globalThis;
        str2 = "=";
        str3 = "&";
        flag = true;
        num3 = 0;
        str4 = "";
        tmp4 = "";
        if (0 < list1.length) {
          do {
            tmp5 = closure_1_13;
            tmp6 = closure_1_12;
            tmp7 = closure_1_13(list1[num3][0], closure_1_12, true);
            tmp8 = closure_1_13(list1[num3][1], closure_1_12, true);
            tmp9 = num3;
            tmp10 = str4;
            if (0 < num3) {
              _HermesInternal2 = HermesInternal;
              combined = "&" + tmp7 + "=" + tmp8;
            } else {
              _HermesInternal = HermesInternal;
              combined = "" + tmp7 + "=" + tmp8;
            }
            str4 = str4 + combined;
            num3 = num3 + 1;
            tmp4 = str4;
          } while (num3 < list1.length);
        }
        url = tmp2.url;
        if (!tmp4) {
          tmp4 = null;
        }
        tmp12 = closure_1_72;
        url[closure_1_72].url.query = tmp4;
        tmp2.serialized = true;
      }
      return;
    }
    forEach(global, require) {
      if (typeof global !== "function") {
        tmp12 = globalThis;
        _TypeError = TypeError;
        self = this;
        str = "The \"callback\" argument must be of type function";
        self2 = this;
        typeError = new TypeError("The \"callback\" argument must be of type function");
        tmp14 = typeError;
        throw typeError;
      } else {
        self3 = this;
        tmp15 = closure_1_74;
        list = this[closure_1_74].list;
        num = 0;
        num2 = 1;
        if (0 < list.length) {
          do {
            call = global.call;
            tmp2 = list[num][1];
            first = list[num][0];
            tmp4 = num;
            if (tmp == call) {
              tmp11 = global(tmp2, first, self3);
            } else {
              tmp5 = global;
              tmp6 = require;
              tmp7 = tmp2;
              tmp8 = first;
              tmp9 = self3;
              callResult = call(require, tmp2, first, self3);
            }
            num = num + 1;
          } while (num < list.length);
        }
        return;
      }
    }
    entries() {
      tmp2 = closure_1_74;
      tmp3 = this[closure_1_74];
      tmp = closure_1_75;
      if (typeof closure_1_75 !== "function") {
        str = "Trying to call a non-function";
        merged = Object.assign();
      }
      fn = function() { /* body not rendered: F8041 */ };
      tmp4 = new closure_1_78("Trying to call a non-function", tmp, tmp3, fn, tmp2);
      tmp4[tmp2] = { ptr: tmp3, map: fn, index: 0 };
      return tmp4;
    }
    keys() {
      tmp2 = closure_1_74;
      tmp3 = this[closure_1_74];
      tmp = closure_1_75;
      if (typeof closure_1_75 !== "function") {
        str = "Trying to call a non-function";
        merged = Object.assign();
      }
      fn = () => { /* body not rendered: F8042 */ };
      tmp4 = new closure_1_78("Trying to call a non-function", tmp, tmp3, fn, tmp2);
      tmp4[tmp2] = { ptr: tmp3, map: fn, index: 0 };
      return tmp4;
    }
    values() {
      tmp2 = closure_1_74;
      tmp3 = this[closure_1_74];
      tmp = closure_1_75;
      if (typeof closure_1_75 !== "function") {
        str = "Trying to call a non-function";
        merged = Object.assign();
      }
      fn = () => { /* body not rendered: F8043 */ };
      tmp4 = new closure_1_78("Trying to call a non-function", tmp, tmp3, fn, tmp2);
      tmp4[tmp2] = { ptr: tmp3, map: fn, index: 0 };
      return tmp4;
    }
    toString() {
      list = this[closure_1_74].list;
      num = 0;
      str = "";
      str2 = "";
      if (0 < list.length) {
        do {
          tmp = closure_1_13;
          tmp2 = closure_1_12;
          tmp3 = closure_1_13(list[num][0], closure_1_12, true);
          tmp4 = closure_1_13(list[num][1], closure_1_12, true);
          tmp5 = num;
          tmp6 = str;
          if (0 < num) {
            _HermesInternal2 = HermesInternal;
            combined = "&" + tmp3 + "=" + tmp4;
          } else {
            _HermesInternal = HermesInternal;
            combined = "" + tmp3 + "=" + tmp4;
          }
          str = str + combined;
          num = num + 1;
          str2 = str;
        } while (num < list.length);
      }
      return str2;
    }
  }
  const prototype3 = URLSearchParams.prototype;
  Object.defineProperty(prototype3, "size", { get: function size() {

  return this[closure_74].list.length;

}, set: undefined });
  const iterator2 = Symbol.iterator;
  const fn3 = () => { /* body not rendered: F3208 */ };
  HermesBuiltin.spawnAsync(iterator2, 0);
  prototype3[iterator2] = fn3;
  closure_76 = URLSearchParams;
  Object.defineProperty(URLSearchParams.prototype, Symbol.toStringTag, { value: "URLSearchParams", configurable: true });
}
