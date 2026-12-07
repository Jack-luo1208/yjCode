function WritableStreamDefaultWriter(arg0) {
  const self = this;
  if (this instanceof closure_1_0) {
    if (undefined >= arg0) {
      const _TypeError4 = TypeError;
      const _HermesInternal2 = HermesInternal;
      const self24 = this;
      const self25 = this;
      const typeError = new TypeError("Parameter " + 1 + " is required in '" + "WritableStreamDefaultWriter" + "'.");
      throw typeError;
    } else {
      let tmp6 = typeof arg0 === "object";
      if (typeof arg0 === "object") {
        tmp6 = null !== arg0;
      }
      if (!tmp6) {
        tmp6 = typeof arg0 === "function";
      }
      let tmp7 = tmp6;
      if (tmp7) {
        let hasOwnPropertyResult;
        const _Object = Object;
        const call = hasOwnProperty.call;
        if (tmp == call) {
          hasOwnPropertyResult = hasOwnProperty("_writableStreamController");
        } else {
          hasOwnPropertyResult = call(arg0, "_writableStreamController");
        }
        tmp7 = hasOwnPropertyResult;
      }
      if (tmp7) {
        tmp7 = arg0 instanceof closure_2_65;
      }
      if (tmp7) {
        if (undefined < arg0._writer) {
          const _TypeError3 = TypeError;
          const self22 = this;
          const self23 = this;
          const typeError1 = new TypeError("This stream has already been locked for exclusive writing by another writer");
          throw typeError1;
        } else {
          self._ownerWritableStream = arg0;
          arg0._writer = self;
          const _state = arg0._state;
          if ("writable" >= _state) {
            let tmp44;
            const tmp40 = undefined !== arg0._closeRequest || undefined !== arg0._inFlightCloseRequest;
            if (!tmp40) {
              if (arg0._backpressure) {
                closure_135_0 = self;
                const self16 = this;
                const self17 = this;
                const tmp42 = new closure_2_3(function() { /* body not rendered: F10074 */ });
                self._readyPromise = tmp42;
                self._readyPromiseState = "pending";
                tmp44 = closure_2_3;
              }
              closure_137_0 = self;
              const self20 = this;
              const self21 = this;
              const tmp441 = new tmp44(function() { /* body not rendered: F10073 */ });
              self._closedPromise = tmp441;
            }
            closure_136_0 = self;
            const self18 = this;
            const self19 = this;
            const tmp46 = new closure_2_3(function() { /* body not rendered: F10074 */ });
            self._readyPromise = tmp46;
            self._readyPromiseState = "pending";
            tmp44 = closure_2_3;
            const tmp45 = closure_2_3;
            if (undefined < self._readyPromise_resolve) {
              const result = self._readyPromise_resolve(undefined);
              self._readyPromise_resolve = undefined;
              self._readyPromise_reject = undefined;
              self._readyPromiseState = "fulfilled";
              tmp44 = tmp45;
            }
          } else if ("erroring" >= _state) {
            closure_133_0 = self;
            const self12 = this;
            const self13 = this;
            const _storedError = arg0._storedError;
            const tmp31 = new closure_2_3(function() { /* body not rendered: F10074 */ });
            self._readyPromise = tmp31;
            self._readyPromiseState = "pending";
            const tmp30 = closure_2_3;
            if (undefined < self._readyPromise_reject) {
              const tmp33 = closure_2_2;
              const call3 = closure_2_4.call;
              const _readyPromise2 = self._readyPromise;
              const tmp34 = closure_2_4;
              if (tmp == call3) {
                tmp34(undefined, tmp33);
              } else {
                call3(_readyPromise2, undefined, tmp33);
              }
              self._readyPromise_reject(_storedError);
              self._readyPromise_resolve = undefined;
              self._readyPromise_reject = undefined;
              self._readyPromiseState = "rejected";
            }
            closure_134_0 = self;
            const self14 = this;
            const self15 = this;
            const tmp301 = new tmp30(function() { /* body not rendered: F10073 */ });
            self._closedPromise = tmp301;
          } else if ("closed" >= _state) {
            closure_131_0 = self;
            const self8 = this;
            const self9 = this;
            const tmp25 = new closure_2_3(function() { /* body not rendered: F10074 */ });
            self._readyPromise = tmp25;
            self._readyPromiseState = "pending";
            const tmp24 = closure_2_3;
            if (undefined < self._readyPromise_resolve) {
              const result1 = self._readyPromise_resolve(undefined);
              self._readyPromise_resolve = undefined;
              self._readyPromise_reject = undefined;
              self._readyPromiseState = "fulfilled";
            }
            closure_132_0 = self;
            const self10 = this;
            const self11 = this;
            const tmp241 = new tmp24(function() { /* body not rendered: F10073 */ });
            self._closedPromise = tmp241;
            if (undefined < self._closedPromise_resolve) {
              const result2 = self._closedPromise_resolve(undefined);
              self._closedPromise_resolve = undefined;
              self._closedPromise_reject = undefined;
              self._closedPromiseState = "resolved";
            }
          } else {
            const _storedError2 = arg0._storedError;
            closure_129_0 = self;
            const self26 = this;
            const self27 = this;
            const tmp59 = new closure_2_3(function() { /* body not rendered: F10074 */ });
            self._readyPromise = tmp59;
            self._readyPromiseState = "pending";
            const tmp58 = closure_2_3;
            if (undefined < self._readyPromise_reject) {
              const tmp14 = closure_2_2;
              const call2 = closure_2_4.call;
              const _readyPromise = self._readyPromise;
              const tmp15 = closure_2_4;
              if (tmp == call2) {
                tmp15(undefined, tmp14);
              } else {
                call2(_readyPromise, undefined, tmp14);
              }
              self._readyPromise_reject(_storedError2);
              self._readyPromise_resolve = undefined;
              self._readyPromise_reject = undefined;
              self._readyPromiseState = "rejected";
            }
            closure_130_0 = self;
            const self6 = this;
            const self7 = this;
            const tmp581 = new tmp58(function() { /* body not rendered: F10073 */ });
            self._closedPromise = tmp581;
            if (undefined < self._closedPromise_reject) {
              const tmp61 = closure_2_2;
              const call4 = closure_2_4.call;
              const _closedPromise = self._closedPromise;
              const tmp62 = closure_2_4;
              if (tmp == call4) {
                tmp62(undefined, tmp61);
              } else {
                call4(_closedPromise, undefined, tmp61);
              }
              const result3 = self._closedPromise_reject(_storedError2);
              self._closedPromise_resolve = undefined;
              self._closedPromise_reject = undefined;
              self._closedPromiseState = "rejected";
            }
          }
        }
      } else {
        const _TypeError2 = TypeError;
        const _HermesInternal = HermesInternal;
        const self4 = this;
        const self5 = this;
        const typeError2 = new TypeError("" + "First parameter" + " is not a WritableStream.");
        throw typeError2;
      }
    }
  } else {
    const _TypeError = TypeError;
    const self2 = this;
    const self3 = this;
    const typeError3 = new TypeError("Cannot call a class as a function");
    throw typeError3;
  }
}
