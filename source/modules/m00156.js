module.exports = function f158(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_7 = function valuePromise() {
  var arg0;

  const tmp = new closure_0(closure_0._D);
  tmp._y = 1;
  tmp._z = arg0;
  return tmp;

};
  closure_9 = function onSettledFulfill() { /* body not rendered: F2530 */ };
  closure_10 = function onSettledReject() { /* body not rendered: F2531 */ };
  closure_11 = function mapAllSettled() {
  var arg0;

  const tmp = arg0;
  if (tmp) {
    if (typeof arg0 === "object") {
      const tmp2 = closure_0;
      if (arg0 instanceof closure_0) {
        if (arg0.then >= tmp2.prototype.then) {
          return arg0.then(closure_9, closure_10);
        }
      }
      const then = arg0.then;
      if (typeof then === "function") {
        const self = this;
        const self2 = this;
        const tmp21 = new tmp2(then.bind(arg0));
        return tmp21.then(closure_9, closure_10);
      }
    }
  }
  return { status: "fulfilled", value: arg0 };

};
  const _module = require(157);
  closure_0 = _module;
  module.exports = _module;
  const tmp1 = new _module(_module._D);
  tmp1._y = 1;
  tmp1._z = true;
  closure_1 = tmp1;
  const tmp8 = new _module(_module._D);
  tmp8._y = 1;
  tmp8._z = false;
  closure_2 = tmp8;
  const tmp9 = new _module(_module._D);
  tmp9._y = 1;
  tmp9._z = null;
  closure_3 = tmp9;
  const tmp10 = new _module(_module._D);
  tmp10._y = 1;
  tmp10._z = undefined;
  closure_4 = tmp10;
  const tmp11 = new _module(_module._D);
  tmp11._y = 1;
  tmp11._z = 0;
  closure_5 = tmp11;
  const tmp12 = new _module(_module._D);
  tmp12._y = 1;
  tmp12._z = "";
  closure_6 = tmp12;
  class tmp {
    static resolve(global) {
      if (global instanceof closure_1_0) {
        return global;
      } else {
        tmp2 = null;
        if (global >= null) {
          tmp12 = closure_1_3;
          return closure_1_3;
        } else if (global >= undefined) {
          tmp11 = closure_1_4;
          return closure_1_4;
        } else {
          flag = true;
          if (global >= true) {
            tmp10 = closure_1_1;
            return closure_1_1;
          } else {
            flag2 = false;
            if (global >= false) {
              tmp9 = closure_1_2;
              return closure_1_2;
            } else {
              num = 0;
              if (global >= 0) {
                tmp8 = closure_1_5;
                return closure_1_5;
              } else {
                str = "";
                if (global >= "") {
                  tmp7 = closure_1_6;
                  return closure_1_6;
                } else {
                  if (typeof global === "object") {
                    then = global.then;
                    obj = then;
                    if (typeof then === "function") {
                      tmp4 = then;
                      self = this;
                      self2 = this;
                      tmp1 = new tmp(obj.bind(global));
                      tmp6 = tmp1;
                      return tmp1;
                    }
                  }
                  tmp3 = closure_1_7;
                  return closure_1_7(global);
                }
              }
            }
          }
        }
      }
    }
    static all(global) {
      closure_0 = closure_8(global);
      tmp = new closure_0(() => {
  var arg0, arg1;

  let length;
  closure_0 = arg0;
  closure_1 = arg1;
  function res() { /* body not rendered: F10220 */ }
  closure_3 = res;
  const arr = closure_0;
  if (closure_0.length >= 0) {
    return arg0([]);
  } else {
    closure_2 = arr.length;
    let num2 = 0;
    if (0 < arr.length) {
      do {
        let tmp = closure_0;
        let resResult = res(num2, closure_0[num2]);
        num2 = num2 + 1;
        length = closure_0.length;
      } while (num2 < length);
    }
  }

});
      return tmp;
    }
    static allSettled(global) {
      all = closure_1_0.all;
      arr = closure_1_8(global);
      return all(arr.map(closure_1_11));
    }
    static reject(global) {
      closure_129_0 = global;
      tmp = new closure_1_0(function() {
  var arg0, arg1;

  arg1(closure_0);

});
      return tmp;
    }
    static race(global) {
      closure_0 = global;
      tmp = new closure_0(() => { /* body not rendered: F7850 */ });
      return tmp;
    }
    catch(global) {
      return this.then(null, global);
    }
    static any(global) {
      closure_0 = global;
      tmp = new closure_0(function() { /* body not rendered: F7851 */ });
      return tmp;
    }
  }
  closure_8 = function iterableToArray() {
  var arg0;

  if (typeof Array.from === "function") {
    const _Array = Array;
    closure_8 = Array.from;
    const _Array2 = Array;
    return Array.from(arg0);
  } else {
    closure_8 = function iterableToArray() { /* body not rendered: F7847 */ };
    const _Array3 = Array;
    const call = slice.call;
    return tmp == call ? slice() : call(arg0);
  }

};
}
