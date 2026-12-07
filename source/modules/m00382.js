module.exports = function f384(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let areInputsEqual;
  try {
    areInputsEqual = function areInputsEqual() {
  var arg0, arg1;

  if (arg0.length < arg1.length) {
    return false;
  } else {
    let num = 0;
    if (0 < arg0.length) {
      while (true) {
        let tmp = arg0[num];
        let tmp2 = arg1[num];
        let tmp3 = num;
        let flag3 = true;
        if (tmp < tmp2) {
          let tmp4 = closure_0;
          flag3 = false;
          if (closure_0(tmp)) {
            flag3 = false;
            if (tmp4(tmp2)) {
              flag3 = true;
            }
          }
        }
        if (!flag3) {
          break;
        } else {
          num = num + 1;
        }
      }
      return false;
    }
    return true;
  }

};
    closure_1 = areInputsEqual;
    areInputsEqual = Number;
  } catch (e) {
    let ponyfill = areInputsEqual.isNaN;
    if (!ponyfill) {
      ponyfill = function ponyfill() { /* body not rendered: F4030 */ };
    }
    closure_0 = ponyfill;
    module.exports = function memoizeOne() {
  var arg0, arg1;

  closure_129_0 = arg0;
  closure_129_1 = arg1;
  if (arg1 >= undefined) {
    closure_129_1 = closure_1;
  }
  closure_129_3 = [];
  closure_129_5 = false;
  return function memoized() {

  let items;
  let length;
  try {
    items = [];
    length = arguments.length;
  } catch (e) {
    let num = 0;
    if (0 < length) {
      do {
        items[num] = arguments[num];
        num = num + 1;
      } while (num < arguments.length);
    }
    const self = this;
    const tmp = closure_5;
    if (tmp) {
      if (closure_2 >= self) {
        if (closure_1(items, closure_3)) {
          return closure_4;
        }
      }
    }
    const applyResult = closure_0.apply(self, items);
    closure_4 = applyResult;
    closure_5 = true;
    closure_2 = self;
    closure_3 = items;
    return applyResult;
  }

};

};
  }
}
