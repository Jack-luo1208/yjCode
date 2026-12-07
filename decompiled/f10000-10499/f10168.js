function tee() {
  const self = this;
  let tmp2 = typeof this === "object";
  if (typeof this === "object") {
    tmp2 = null !== self;
  }
  if (!tmp2) {
    tmp2 = typeof self === "function";
  }
  let tmp3 = tmp2;
  if (tmp3) {
    let hasOwnPropertyResult;
    const _Object = Object;
    const call = hasOwnProperty.call;
    if (tmp == call) {
      hasOwnPropertyResult = hasOwnProperty("_readableStreamController");
    } else {
      hasOwnPropertyResult = call(self, "_readableStreamController");
    }
    tmp3 = hasOwnPropertyResult;
  }
  if (tmp3) {
    tmp3 = self instanceof closure_93;
  }
  if (tmp3) {
    let items1;
    const _readableStreamController = self._readableStreamController;
    let tmp10 = typeof _readableStreamController === "object";
    if (typeof _readableStreamController === "object") {
      tmp10 = null !== _readableStreamController;
    }
    if (!tmp10) {
      tmp10 = typeof _readableStreamController === "function";
    }
    let tmp11 = tmp10;
    if (tmp11) {
      let hasOwnProperty2Result;
      const _Object2 = Object;
      const hasOwnProperty2 = Object.prototype.hasOwnProperty;
      const call2 = hasOwnProperty2.call;
      if (tmp == call2) {
        hasOwnProperty2Result = hasOwnProperty2("_controlledReadableByteStream");
      } else {
        hasOwnProperty2Result = call2(_readableStreamController, "_controlledReadableByteStream");
      }
      tmp11 = hasOwnProperty2Result;
    }
    if (tmp11) {
      tmp11 = _readableStreamController instanceof closure_45;
    }
    if (tmp11) {
      closure_129_0 = self;
      closure_129_13 = function p() { /* body not rendered: F11293 */ };
      closure_129_14 = function S() { /* body not rendered: F11294 */ };
      const fn4 = function g() { /* body not rendered: F11295 */ };
      closure_129_15 = fn4;
      const fn5 = function v() { /* body not rendered: F11296 */ };
      closure_129_16 = fn5;
      class T {
        constructor() {
          return;
        }
      }
      const self7 = this;
      closure_29(self);
      closure_129_6 = this;
      closure_129_7 = false;
      closure_129_8 = false;
      closure_129_9 = false;
      closure_129_10 = false;
      closure_129_11 = false;
      const self8 = this;
      const self9 = this;
      const tmp42 = new closure_3(() => { /* body not rendered: F11298 */ });
      closure_129_12 = tmp42;
      const _Object7 = Object;
      const obj = Object.create(closure_93.prototype);
      obj._state = "readable";
      obj._reader = undefined;
      obj._storedError = undefined;
      obj._disturbed = false;
      const _Object8 = Object;
      closure_58(obj, Object.create(closure_45.prototype), T, fn4, function w() { /* body not rendered: F11299 */ }, 0, undefined);
      closure_129_3 = obj;
      const _Object9 = Object;
      const obj1 = Object.create(closure_93.prototype);
      obj1._state = "readable";
      obj1._reader = undefined;
      obj1._storedError = undefined;
      obj1._disturbed = false;
      const _Object10 = Object;
      closure_58(obj1, Object.create(closure_45.prototype), T, fn5, function R() { /* body not rendered: F11300 */ }, 0, undefined);
      closure_129_4 = obj1;
      closure_130_0 = closure_129_6;
      const fn6 = () => { /* body not rendered: F11310 */ };
      const tmp59 = closure_4;
      const call5 = closure_4.call;
      const _closedPromise2 = closure_129_6._closedPromise;
      const tmp61 = closure_2;
      const call6 = tmp59.call;
      const tmp60 = tmp == call5 ? tmp59(undefined, fn6) : call5(_closedPromise2, undefined, fn6);
      if (tmp == call6) {
        tmp59(undefined, tmp61);
      } else {
        call6(tmp60, undefined, tmp61);
      }
      const items = [, ];
      items[0] = obj;
      items[1] = obj1;
      items1 = items;
    } else {
      closure_0 = self;
      const fn = function _() { /* body not rendered: F11301 */ };
      closure_12 = fn;
      const fn2 = function g() { /* body not rendered: F11302 */ };
      const self4 = this;
      closure_29(self);
      class T {
        constructor() {
          return;
        }
      }
      closure_7 = false;
      closure_8 = false;
      closure_9 = false;
      closure_10 = false;
      const self5 = this;
      const self6 = this;
      const tmp18 = new closure_3(function() { /* body not rendered: F11303 */ });
      closure_11 = tmp18;
      const _Object3 = Object;
      const obj2 = Object.create(closure_93.prototype);
      obj2._state = "readable";
      obj2._reader = undefined;
      obj2._storedError = undefined;
      obj2._disturbed = false;
      const _Object4 = Object;
      closure_91(obj2, Object.create(closure_85.prototype), fn2, fn, function p() { /* body not rendered: F11304 */ }, 1, function re() { /* body not rendered: F10083 */ });
      closure_4 = obj2;
      const _Object5 = Object;
      const obj3 = Object.create(closure_93.prototype);
      obj3._state = "readable";
      obj3._reader = undefined;
      obj3._storedError = undefined;
      obj3._disturbed = false;
      const _Object6 = Object;
      closure_91(obj3, Object.create(closure_85.prototype), fn2, fn, function S() { /* body not rendered: F11305 */ }, 1, function re() { /* body not rendered: F10083 */ });
      closure_5 = obj3;
      const fn3 = function() { /* body not rendered: F11306 */ };
      const tmp34 = closure_4;
      const call3 = closure_4.call;
      const _closedPromise = this._closedPromise;
      const tmp36 = closure_2;
      const call4 = tmp34.call;
      const tmp35 = tmp == call3 ? tmp34(undefined, fn3) : call3(_closedPromise, undefined, fn3);
      if (tmp == call4) {
        tmp34(undefined, tmp36);
      } else {
        call4(tmp35, undefined, tmp36);
      }
      items1 = [, ];
      items1[0] = obj2;
      items1[1] = obj3;
    }
  } else {
    const _TypeError = TypeError;
    const _HermesInternal = HermesInternal;
    const self2 = this;
    const self3 = this;
    class T {
      constructor() {
        return;
      }
    }
    throw tmp8;
  }
}
