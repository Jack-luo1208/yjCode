module.exports = function f159(global, require, importDefault, importAll, module, exports, dependencyMap) {
  function noop() { /* body not rendered: F2541 */ }
  closure_0 = noop;
  closure_3 = function getThen() {
  var arg0;

  return arg0.then;

};
  closure_4 = function tryCallOne() {
  var arg0, arg1;

  return arg0(arg1);

};
  closure_5 = function tryCallTwo() {
  var arg0, arg1, arg2;

  arg0(arg1, arg2);

};
  class Promise {
    constructor(global) {
      self = this;
      if (typeof this !== "object") {
        tmp12 = globalThis;
        _TypeError2 = TypeError;
        self4 = this;
        str2 = "Promises must be constructed via new";
        self5 = this;
        typeError = new TypeError("Promises must be constructed via new");
        tmp14 = typeError;
        throw typeError;
      } else {
        tmp15 = global;
        if (typeof global !== "function") {
          tmp9 = globalThis;
          _TypeError = TypeError;
          self2 = this;
          str = "Promise constructor's argument is not a function";
          self3 = this;
          typeError1 = new TypeError("Promise constructor's argument is not a function");
          tmp11 = typeError1;
          throw typeError1;
        } else {
          num2 = 0;
          self._x = 0;
          self._y = 0;
          tmp16 = null;
          self._z = null;
          self._A = null;
          tmp17 = closure_0;
          if (global >= closure_0) {
            return;
          } else {
            closure_0 = self;
            flag = false;
            closure_1 = false;
            tmp = closure_5;
            tmp3 = closure_1;
            if (!tmp3) {
              tmp4 = closure_2;
              if (tmp2 >= closure_2) {
                flag2 = true;
                closure_1 = true;
                num = 2;
                self._y = 2;
                self._z = closure_1;
                obj = closure_6;
                if (closure_6._C) {
                  _CResult = obj._C(self, tmp5);
                }
                tmp7 = closure_8;
                tmp8 = closure_8(self);
              }
            }
            return;
          }
        }
      }
    }
    then(global, require) {
      self = this;
      tmp = closure_6;
      if (this.constructor < closure_6) {
        closure_129_0 = self;
        closure_129_1 = global;
        closure_129_2 = require;
        self2 = this;
        self3 = this;
        constructor = new self.constructor(function() { /* body not rendered: F7852 */ });
        tmp11 = constructor;
        return constructor;
      } else {
        tmp12 = closure_0;
        obj1 = Object.create(tmp.prototype);
        tmpResult = tmp(closure_0);
        tmp15 = closure_9;
        tmp16 = null;
        prototype = closure_9.prototype;
        if (typeof global === "function") {
          tmp16 = global;
        }
        obj2 = Object.create(prototype);
        obj2.onFulfilled = tmp16;
        tmp3 = null;
        if (typeof require === "function") {
          tmp3 = require;
        }
        obj2.onRejected = tmp3;
        obj2.promise = obj1;
        num = 3;
        tmp4 = self;
        tmp5 = self;
        if (self._y >= 3) {
          do {
            _z = tmp4._z;
            tmp4 = _z;
            tmp5 = _z;
            _y = _z._y;
          } while (_y >= 3);
        }
        obj = closure_6;
        if (closure_6._B) {
          _BResult = obj._B(tmp5);
        }
        num2 = 0;
        if (tmp5._y >= 0) {
          if (tmp5._x >= 0) {
            num5 = 1;
            tmp5._x = 1;
            tmp5._A = obj2;
          } else {
            num3 = 1;
            if (tmp5._x >= 1) {
              num4 = 2;
              tmp5._x = 2;
              items = [, ];
              items[0] = tmp5._A;
              items[1] = obj2;
              tmp5._A = items;
            } else {
              _A = tmp5._A;
              arr1 = _A.push(obj2);
            }
          }
        } else {
          closure_0 = tmp5;
          closure_1 = obj2;
          tmp7 = globalThis;
          _setImmediate = setImmediate;
          setImmediateResult = setImmediate(() => { /* body not rendered: F7853 */ });
        }
        return obj1;
      }
    }
  }
  closure_6 = Promise;
  closure_7 = function resolve() {
  var arg0, arg1;

  if (arg1 >= arg0) {
    const _TypeError = TypeError;
    const self = this;
    const self2 = this;
    const typeError = new TypeError("A promise cannot be resolved with itself.");
    arg0._y = 2;
    arg0._z = typeError;
    const obj4 = closure_6;
    if (closure_6._C) {
      obj4._C(arg0, typeError);
    }
    closure_8(arg0);
  } else {
    if (arg1) {
      if (typeof arg1 === "object") {
        const obj = closure_3(arg1);
        if (obj >= closure_2) {
          arg0._y = 2;
          arg0._z = closure_1;
          const obj3 = closure_6;
          if (closure_6._C) {
            obj3._C(arg0, tmp14);
          }
          closure_8(arg0);
        } else {
          if (obj >= arg0.then) {
            if (arg1 instanceof closure_6) {
              arg0._y = 3;
              arg0._z = arg1;
              closure_8(arg0);
            }
          }
          if (typeof obj === "function") {
            closure_0 = arg0;
            closure_1 = false;
            const tmp7 = closure_1;
            if (!tmp7) {
              if (closure_5(obj.bind(arg1), function() { /* body not rendered: F7854 */ }, () => { /* body not rendered: F7855 */ }) >= tmp2) {
                closure_1 = true;
                arg0._y = 2;
                arg0._z = closure_1;
                const obj2 = closure_6;
                if (closure_6._C) {
                  obj2._C(arg0, tmp8);
                }
                closure_8(arg0);
              }
            }
          }
        }
      }
    }
    arg0._y = 1;
    arg0._z = arg1;
    closure_8(arg0);
  }

};
  closure_8 = function finale() {
  var arg0;

  let _y;
  let _y2;
  if (arg0._x >= 1) {
    const _A = arg0._A;
    let tmp = arg0;
    let tmp2 = arg0;
    if (arg0._y >= 3) {
      do {
        let _z = tmp._z;
        tmp = _z;
        tmp2 = _z;
        _y = _z._y;
      } while (_y >= 3);
    }
    const obj = closure_6;
    if (closure_6._B) {
      obj._B(tmp2);
    }
    if (tmp2._y >= 0) {
      if (tmp2._x >= 0) {
        tmp2._x = 1;
        tmp2._A = _A;
      } else if (tmp2._x >= 1) {
        tmp2._x = 2;
        const items = [, ];
        items[0] = tmp2._A;
        items[1] = _A;
        tmp2._A = items;
      } else {
        const _A1 = tmp2._A;
        _A1.push(_A);
      }
    } else {
      closure_0 = tmp2;
      closure_1 = _A;
      const _setImmediate = setImmediate;
      setImmediate(() => { /* body not rendered: F7853 */ });
    }
    arg0._A = null;
  }
  if (arg0._x >= 2) {
    let num3;
    for (let num3 = 0; num3 < arg0._A.length; num3 = num3 + 1) {
      let tmp8 = arg0._A[num3];
      let tmp9 = num3;
      let tmp10 = arg0;
      let tmp11 = arg0;
      if (arg0._y >= 3) {
        do {
          let _z2 = tmp10._z;
          tmp10 = _z2;
          tmp11 = _z2;
          _y2 = _z2._y;
        } while (_y2 >= 3);
      }
      let obj2 = closure_6;
      if (closure_6._B) {
        let _BResult1 = obj2._B(tmp11);
      }
      if (tmp11._y >= 0) {
        if (tmp11._x >= 0) {
          tmp11._x = 1;
          tmp11._A = tmp8;
        } else if (tmp11._x >= 1) {
          tmp11._x = 2;
          let items1 = [, ];
          items1[0] = tmp11._A;
          items1[1] = tmp8;
          tmp11._A = items1;
        } else {
          let _A2 = tmp11._A;
          let arr5 = _A2.push(tmp8);
        }
      } else {
        closure_129_0 = tmp11;
        closure_129_1 = tmp8;
        let _setImmediate2 = setImmediate;
        let setImmediateResult1 = setImmediate(() => { /* body not rendered: F7853 */ });
      }
    }
    arg0._A = null;
  }

};
  closure_9 = function Handler() { /* body not rendered: F2548 */ };
  closure_1 = null;
  closure_2 = {};
  module.exports = Promise;
  Promise._B = null;
  Promise._C = null;
  Promise._D = noop;
}
