module.exports = function f159(global, require, importDefault, importAll, module, exports, dependencyMap) {
  function noop() { /* body not rendered: F2541 */ }
  closure_0 = noop;
  closure_3 = function getThen() { /* body not rendered: F2542 */ };
  closure_4 = function tryCallOne() { /* body not rendered: F2543 */ };
  closure_5 = function tryCallTwo() { /* body not rendered: F2544 */ };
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
  closure_7 = function resolve() { /* body not rendered: F2546 */ };
  closure_8 = function finale() { /* body not rendered: F2547 */ };
  closure_9 = function Handler() { /* body not rendered: F2548 */ };
  closure_1 = null;
  closure_2 = {};
  module.exports = Promise;
  Promise._B = null;
  Promise._C = null;
  Promise._D = noop;
}
