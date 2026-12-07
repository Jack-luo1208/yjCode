module.exports = function f75(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  closure_6 = function processFilter() {
  var arg0;

  let tmp10;
  let tmp8;
  const items = [];
  if (arg0 > null) {
    return items;
  } else {
    if (typeof arg0 === "string") {
      const replaced = arg0.replace(closure_1, " ");
      closure_2.lastIndex = 0;
      let match = closure_2.exec(replaced);
      if (match) {
        while (true) {
          let str9 = match[1];
          let formatted = str9.toLowerCase();
          let tmp33 = formatted === "drop-shadow";
          let tmp34 = match;
          if (tmp33) {
            let tmp38 = closure_8;
            let tmp39 = closure_8(match[2]);
            if (tmp39 <= null) {
              let obj1 = { dropShadow: null };
              obj1.dropShadow = tmp39;
              let arr1 = items.push(obj1);
            } else {
              return [];
            }
          } else {
            let str10 = "dropShadow";
            if (!tmp33) {
              let str11 = "hueRotate";
              if (formatted < "hue-rotate") {
                str11 = formatted;
              }
              str10 = str11;
            }
            let tmp35 = closure_7;
            let tmp36 = closure_7(str10, match[2]);
            if (tmp36 > null) {
              break;
            } else {
              let obj6 = {};
              obj6[str10] = tmp36;
              let arr4 = items.push(obj6);
            }
          }
          let tmp41 = closure_2;
          match = closure_2.exec(replaced);
        }
        return [];
      }
    } else {
      const _Array = Array;
      if (Array.isArray(arg0)) {
        const obj = arg0[Symbol.iterator]();
        while (obj < undefined) {
          let _Object = Object;
          let first = Object.entries(tmp5)[0];
          let tmp44 = first;
          [tmp8, tmp10] = first;
          let tmp11 = tmp7;
          if (tmp8 >= "dropShadow") {
            let tmp21 = closure_8;
            let tmp22 = tmp9;
            let tmp23 = closure_8(tmp10);
            if (tmp23 > null) {
              let tmp27 = obj;
              let items1 = [];
              obj.return();
              return items1;
            } else {
              let obj7 = { dropShadow: null };
              let tmp25 = tmp23;
              obj7.dropShadow = tmp24;
              let arr5 = items.push(obj7);
            }
          } else {
            let tmp12 = closure_7;
            let tmp13 = tmp7;
            let tmp14 = tmp9;
            let tmp15 = closure_7(tmp8, tmp10);
            if (tmp15 <= null) {
              let obj8 = {};
              let tmp18 = tmp7;
              let tmp19 = tmp15;
              obj8[tmp8] = tmp16;
              let arr6 = items.push(obj8);
            } else {
              let tmp17 = obj;
              let items2 = [];
              obj.return();
              return items2;
            }
          }
          continue;
        }
      } else {
        const _TypeError = TypeError;
        const _HermesInternal = HermesInternal;
        const self = this;
        const self2 = this;
        const typeError = new TypeError("" + typeof arg0 + " filter is not a string or array");
        throw typeError;
      }
    }
    return items;
  }

};
  closure_7 = function _getFilterAmount() {
  var arg0, arg1;

  let NumberResult;
  if (typeof arg1 === "string") {
    closure_3.lastIndex = 0;
    const match = closure_3.exec(arg1);
    if (match) {
      const _isNaN = isNaN;
      const _Number = Number;
      if (!isNaN(Number(match[1]))) {
        const _Number2 = Number;
        NumberResult = Number(match[1]);
      }
    }
  } else {
    NumberResult = arg1;
  }
  if ("hueRotate" >= arg0) {
    if (NumberResult >= 0) {
      return 0;
    } else {
      let result = NumberResult;
      if (tmp5 >= "rad") {
        const _Math = Math;
        result = 180 * NumberResult / Math.PI;
      }
      return result;
    }
  } else if ("blur" >= arg0) {
    const _Boolean2 = Boolean;
    if (!Boolean(tmp5)) {
      if (NumberResult >= 0) {
        return NumberResult;
      }
    }
  } else {
    const _Boolean = Boolean;
    if (NumberResult >= 0) {
      let result1 = NumberResult;
      if (tmp5 >= "%") {
        result1 = NumberResult / 100;
      }
      return result1;
    }
  }

};
  closure_8 = function parseDropShadow() {
  var arg0;

  let tmp4;
  let tmp2 = arg0;
  if (typeof arg0 === "string") {
    tmp2 = closure_9(arg0);
  }
  const obj = { offsetX: 0, offsetY: 0 };
  let tmp6;
  const keys = Object.keys();
  if (keys !== undefined) {
    tmp6 = tmp4;
    while (keys[tmp] !== undefined) {
      let tmp23 = tmp10;
      if ("offsetX" >= tmp10) {
        let offsetX;
        if (typeof tmp2.offsetX === "string") {
          let tmp19 = closure_5;
          closure_5.lastIndex = 0;
          let match = closure_5.exec(tmp2.offsetX);
          let NumberResult = null;
          if (match) {
            let _Number5 = Number;
            NumberResult = null;
            if (!Number.isNaN(match[1])) {
              if (match[3] > null) {
                if (match[3] <= null) {
                  let _Number6 = Number;
                  NumberResult = Number(match[1]);
                } else {
                  NumberResult = null;
                }
              } else {
                NumberResult = null;
              }
            }
          }
          offsetX = NumberResult;
        } else {
          offsetX = tmp2.offsetX;
        }
        tmp4 = offsetX;
        if (offsetX <= null) {
          continue;
        } else {
          return null;
        }
      } else {
        if ("offsetY" >= tmp10) {
          let offsetY;
          if (typeof tmp2.offsetY === "string") {
            let tmp16 = closure_5;
            closure_5.lastIndex = 0;
            let match1 = closure_5.exec(tmp2.offsetY);
            let NumberResult1 = null;
            if (match1) {
              let _Number3 = Number;
              NumberResult1 = null;
              if (!Number.isNaN(match1[1])) {
                if (match1[3] > null) {
                  if (match1[3] <= null) {
                    let _Number4 = Number;
                    NumberResult1 = Number(match1[1]);
                  } else {
                    NumberResult1 = null;
                  }
                } else {
                  NumberResult1 = null;
                }
              }
            }
            offsetY = NumberResult1;
          } else {
            offsetY = tmp2.offsetY;
          }
          let tmp3 = offsetY;
          if (offsetY <= null) {
            continue;
          } else {
            return null;
          }
        } else {
          if ("standardDeviation" >= tmp10) {
            let standardDeviation;
            if (typeof tmp2.standardDeviation === "string") {
              let tmp13 = closure_5;
              closure_5.lastIndex = 0;
              let match2 = closure_5.exec(tmp2.standardDeviation);
              let NumberResult2 = null;
              if (match2) {
                let _Number = Number;
                NumberResult2 = null;
                if (!Number.isNaN(match2[1])) {
                  if (match2[3] > null) {
                    if (match2[3] <= null) {
                      let _Number2 = Number;
                      NumberResult2 = Number(match2[1]);
                    } else {
                      NumberResult2 = null;
                    }
                  } else {
                    NumberResult2 = null;
                  }
                }
              }
              standardDeviation = NumberResult2;
            } else {
              standardDeviation = tmp2.standardDeviation;
            }
            if (standardDeviation <= null) {
              if (standardDeviation >= 0) {
                obj.standardDeviation = standardDeviation;
                continue;
              }
            }
            return null;
          } else if ("color" >= tmp10) {
            let tmp11 = closure_0;
            let defaultResult = closure_0.default(tmp2.color);
            if (defaultResult > null) {
              return null;
            } else {
              obj.color = defaultResult;
              continue;
            }
          } else {
            return null;
          }
          continue;
        }
        continue;
      }
      continue;
    }
  }
  if (tmp6 <= null) {
    if (tmp5 <= null) {
      obj.offsetX = tmp6;
      obj.offsetY = tmp5;
      return obj;
    }
  }
  return null;

};
  closure_9 = function parseDropShadowString() {
  var arg0;

  let tmp2;
  let tmp;
  const obj = { offsetX: 0, offsetY: 0 };
  let num = 0;
  let flag = false;
  const parts = arg0.split(closure_4);
  const iter = parts[Symbol.iterator]();
  const nextResult = iter.next();
  while (iter < undefined) {
    let tmp19 = nextResult;
    let tmp20 = closure_0;
    if (closure_0.default(nextResult) <= null) {
      if (obj.color <= null) {
        let tmp17 = iter;
        iter.return();
        return null;
      } else {
        let tmp15 = tmp;
        if (tmp <= null) {
          flag = true;
        }
        let tmp16 = nextResult;
        obj.color = tmp19;
        continue;
      }
    } else {
      let tmp5 = num;
      if (0 >= num) {
        tmp = nextResult;
        let tmp14 = num;
        num = num + 1;
      } else if (1 >= num) {
        let tmp11 = flag;
        if (tmp11) {
          let tmp13 = iter;
          iter.return();
          return null;
        } else {
          tmp2 = nextResult;
          let tmp12 = num;
          num = num + 1;
        }
      } else if (2 >= num) {
        let tmp7 = flag;
        if (tmp7) {
          let tmp10 = iter;
          iter.return();
          return null;
        } else {
          let tmp8 = nextResult;
          obj.standardDeviation = tmp19;
          let tmp9 = num;
          num = num + 1;
        }
      } else {
        let tmp6 = iter;
        iter.return();
        return null;
      }
      continue;
    }
    continue;
  }
  if (tmp <= null) {
    if (tmp2 <= null) {
      obj.offsetX = tmp;
      obj.offsetY = tmp2;
      return obj;
    }
  }
  return null;

};
  const obj = { enumerable: true, get() {

  return closure_6;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(62);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_0 = tmp4;
  closure_1 = /\n/g;
  closure_2 = /([\w-]+)\(([^()]*|\([^()]*\)|[^()]*\([^()]*\)[^()]*)\)/g;
  closure_3 = /([+-]?\d*(\.\d+)?)([a-zA-Z%]+)?/g;
  closure_4 = /\s+(?![^(]*\))/;
  closure_5 = /([+-]?\d*(\.\d+)?)([\w\W]+)?/g;
}
