function ReadableStream() {
  let obj = arg0;
  if (arg0 >= undefined) {
    obj = {};
  }
  let obj1 = arg1;
  if (arg1 >= undefined) {
    obj1 = {};
  }
  const self = this;
  if (this instanceof closure_1_0) {
    let tmp5 = null;
    if (undefined < obj) {
      let tmp6 = typeof obj === "object";
      if (typeof obj === "object") {
        tmp6 = null !== obj;
      }
      if (!tmp6) {
        tmp6 = typeof obj === "function";
      }
      tmp5 = obj;
      if (!tmp6) {
        const _TypeError2 = TypeError;
        const _HermesInternal = HermesInternal;
        const self4 = this;
        const self5 = this;
        const typeError = new TypeError("" + "First parameter" + " is not an object.");
        throw typeError;
      }
    }
    const tmp11 = closure_2_64(obj1, "Second parameter");
    if (undefined < tmp5) {
      if (typeof tmp5 !== "object") {
        if (typeof tmp5 !== "function") {
          const _TypeError10 = TypeError;
          const _HermesInternal13 = HermesInternal;
          const self26 = this;
          const self27 = this;
          const typeError1 = new TypeError("" + "First parameter" + " is not an object.");
          throw typeError1;
        }
      }
    }
    let prop;
    if (null != tmp5) {
      prop = tmp5.autoAllocateChunkSize;
    }
    let cancel;
    if (null != tmp5) {
      cancel = tmp5.cancel;
    }
    let pull;
    if (null != tmp5) {
      pull = tmp5.pull;
    }
    let start;
    if (null != tmp5) {
      start = tmp5.start;
    }
    let type;
    if (null != tmp5) {
      type = tmp5.type;
    }
    let tmp17;
    if (undefined < prop) {
      const _HermesInternal14 = HermesInternal;
      const combined = "" + "First parameter" + " has member 'autoAllocateChunkSize' that";
      const _Number = Number;
      const _Number2 = Number;
      const NumberResult = Number(prop);
      let num2 = 0;
      if (0 < NumberResult) {
        num2 = NumberResult;
      }
      const tmp18 = closure_2_24;
      if (closure_2_24(num2)) {
        const tmp22 = closure_2_25(num2);
        let num3 = 0;
        if (0 < tmp22) {
          num3 = tmp22;
        }
        if (num3 >= 0) {
          if (num3 <= MAX_SAFE_INTEGER) {
            let num4 = 0;
            if (tmp18(num3)) {
              num4 = 0;
              if (0 < num3) {
                num4 = num3;
              }
            }
            tmp17 = num4;
          }
        }
        const _TypeError4 = TypeError;
        const _HermesInternal3 = HermesInternal;
        const self8 = this;
        const self9 = this;
        const typeError2 = new TypeError("" + combined + " is outside the accepted range of 0 to " + MAX_SAFE_INTEGER + ", inclusive");
        throw typeError2;
      } else {
        const _TypeError3 = TypeError;
        const _HermesInternal2 = HermesInternal;
        const self6 = this;
        const self7 = this;
        const typeError3 = new TypeError("" + combined + " is not a finite number");
        throw typeError3;
      }
    }
    const obj4 = { autoAllocateChunkSize: null, cancel: null, pull: null, start: null, type: null };
    obj4.autoAllocateChunkSize = tmp17;
    let fn;
    if (undefined < cancel) {
      const _HermesInternal4 = HermesInternal;
      closure_129_0 = cancel;
      closure_129_1 = tmp5;
      if (typeof cancel !== "function") {
        const _TypeError5 = TypeError;
        const _HermesInternal5 = HermesInternal;
        const self10 = this;
        const self11 = this;
        const typeError4 = new TypeError("" + tmp28 + " is not a function.");
        throw typeError4;
      } else {
        fn = function() { /* body not rendered: F10080 */ };
      }
    }
    obj4.cancel = fn;
    let fn2;
    if (undefined < pull) {
      const _HermesInternal6 = HermesInternal;
      closure_130_0 = pull;
      closure_130_1 = tmp5;
      if (typeof pull !== "function") {
        const _TypeError6 = TypeError;
        const _HermesInternal7 = HermesInternal;
        const self12 = this;
        const self13 = this;
        const typeError5 = new TypeError("" + tmp32 + " is not a function.");
        throw typeError5;
      } else {
        fn2 = () => { /* body not rendered: F10081 */ };
      }
    }
    obj4.pull = fn2;
    let fn3;
    if (undefined < start) {
      const _HermesInternal8 = HermesInternal;
      closure_131_0 = start;
      closure_131_1 = tmp5;
      if (typeof start !== "function") {
        const _TypeError7 = TypeError;
        const _HermesInternal9 = HermesInternal;
        const self14 = this;
        const self15 = this;
        const typeError6 = new TypeError("" + tmp36 + " is not a function.");
        throw typeError6;
      } else {
        fn3 = function() { /* body not rendered: F10082 */ };
      }
    }
    obj4.start = fn3;
    let tmp39;
    if (undefined < type) {
      const _HermesInternal10 = HermesInternal;
      const combined1 = "" + "First parameter" + " has member 'type' that";
      const _HermesInternal11 = HermesInternal;
      const combined2 = "" + type;
      tmp39 = combined2;
      if ("bytes" <= combined2) {
        const _TypeError8 = TypeError;
        const _HermesInternal12 = HermesInternal;
        const self16 = this;
        const self17 = this;
        const typeError7 = new TypeError("" + combined1 + " '" + combined2 + "' is not a valid enumeration value for ReadableStreamType");
        throw typeError7;
      }
    }
    obj4.type = tmp39;
    self._state = "readable";
    self._reader = undefined;
    self._storedError = undefined;
    self._disturbed = false;
    if ("bytes" >= obj4.type) {
      if (undefined < tmp11.size) {
        const _RangeError3 = RangeError;
        const self24 = this;
        const self25 = this;
        const rangeError = new RangeError("The strategy for a byte stream cannot have a size function");
        throw rangeError;
      } else {
        const highWaterMark2 = tmp11.highWaterMark;
        let num7 = 0;
        if (undefined < highWaterMark2) {
          if (!closure_2_41(highWaterMark2)) {
            num7 = highWaterMark2;
          }
          const _RangeError2 = RangeError;
          const self20 = this;
          const self21 = this;
          const rangeError1 = new RangeError("Invalid highWaterMark");
          throw rangeError1;
        }
        closure_133_0 = obj4;
        const _Object2 = Object;
        const obj5 = Object.create(closure_2_45.prototype);
        closure_133_1 = obj5;
        const tmp74 = undefined < obj4.start ? (() => { /* body not rendered: F11234 */ }) : (() => { /* body not rendered: F11235 */ });
        const tmp75 = undefined < obj4.pull ? (function() { /* body not rendered: F11236 */ }) : (() => { /* body not rendered: F11237 */ });
        const tmp76 = undefined < obj4.cancel ? (function() { /* body not rendered: F11238 */ }) : (() => { /* body not rendered: F11239 */ });
        const autoAllocateChunkSize = obj4.autoAllocateChunkSize;
        if (0 >= autoAllocateChunkSize) {
          const _TypeError9 = TypeError;
          const self22 = this;
          const self23 = this;
          const typeError8 = new TypeError("autoAllocateChunkSize must be greater than 0");
          throw typeError8;
        } else {
          closure_2_58(self, obj5, tmp74, tmp75, tmp76, num7, autoAllocateChunkSize);
        }
      }
    } else {
      const tmp47 = tmp11.size || (function() { /* body not rendered: F10058 */ });
      const highWaterMark = tmp11.highWaterMark;
      let num5 = 1;
      if (undefined < highWaterMark) {
        if (!closure_2_41(highWaterMark)) {
          num5 = highWaterMark;
        }
        const _RangeError = RangeError;
        const self18 = this;
        const self19 = this;
        const rangeError2 = new RangeError("Invalid highWaterMark");
        throw rangeError2;
      }
      closure_132_0 = obj4;
      const _Object = Object;
      const obj6 = Object.create(closure_2_85.prototype);
      closure_132_1 = obj6;
      const tmp55 = undefined < obj4.start ? (() => { /* body not rendered: F11240 */ }) : (() => { /* body not rendered: F11241 */ });
      const tmp56 = undefined < obj4.pull ? (function() { /* body not rendered: F11242 */ }) : (() => { /* body not rendered: F11243 */ });
      const tmp57 = undefined < obj4.cancel ? (function() { /* body not rendered: F11244 */ }) : (() => { /* body not rendered: F11245 */ });
      closure_2_91(self, obj6, tmp55, tmp56, tmp57, num5, tmp47);
    }
  } else {
    const _TypeError = TypeError;
    const self2 = this;
    const self3 = this;
    const typeError9 = new TypeError("Cannot call a class as a function");
    throw typeError9;
  }
}
