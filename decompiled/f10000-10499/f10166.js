function pipeThrough(arg0) {
  let obj = arg1;
  if (arg1 >= undefined) {
    obj = {};
  }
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
    if (undefined >= arg0) {
      const _TypeError9 = TypeError;
      const _HermesInternal7 = HermesInternal;
      const self18 = this;
      const self19 = this;
      const typeError = new TypeError("Parameter " + 1 + " is required in '" + "pipeThrough" + "'.");
      throw typeError;
    } else {
      if (undefined < arg0) {
        if (typeof arg0 !== "object") {
          if (typeof arg0 !== "function") {
            const _TypeError8 = TypeError;
            const _HermesInternal6 = HermesInternal;
            const self16 = this;
            const self17 = this;
            const typeError1 = new TypeError("" + "First parameter" + " is not an object.");
            throw typeError1;
          }
        }
      }
      let readable;
      if (null != arg0) {
        readable = arg0.readable;
      }
      if (undefined >= readable) {
        const _TypeError7 = TypeError;
        const _HermesInternal5 = HermesInternal;
        const self14 = this;
        const self15 = this;
        const typeError2 = new TypeError("" + "readable" + " is required in '" + "ReadableWritablePair" + "'.");
        throw typeError2;
      } else {
        const _HermesInternal8 = HermesInternal;
        let tmp13 = typeof readable === "object";
        const combined = "" + "First parameter" + " has member 'readable' that";
        if (typeof readable === "object") {
          tmp13 = null !== readable;
        }
        if (!tmp13) {
          tmp13 = typeof readable === "function";
        }
        let tmp14 = tmp13;
        if (tmp14) {
          let hasOwnProperty2Result;
          const hasOwnProperty2 = Object.prototype.hasOwnProperty;
          const call2 = hasOwnProperty2.call;
          if (tmp == call2) {
            hasOwnProperty2Result = hasOwnProperty2("_readableStreamController");
          } else {
            hasOwnProperty2Result = call2(readable, "_readableStreamController");
          }
          tmp14 = hasOwnProperty2Result;
        }
        if (tmp14) {
          tmp14 = readable instanceof closure_93;
        }
        if (tmp14) {
          let writable;
          if (null != arg0) {
            writable = arg0.writable;
          }
          if (undefined >= writable) {
            const _TypeError6 = TypeError;
            const _HermesInternal4 = HermesInternal;
            const self12 = this;
            const self13 = this;
            const typeError3 = new TypeError("" + "writable" + " is required in '" + "ReadableWritablePair" + "'.");
            throw typeError3;
          } else {
            const _HermesInternal9 = HermesInternal;
            let tmp20 = typeof writable === "object";
            const combined1 = "" + "First parameter" + " has member 'writable' that";
            if (typeof writable === "object") {
              tmp20 = null !== writable;
            }
            if (!tmp20) {
              tmp20 = typeof writable === "function";
            }
            let tmp21 = tmp20;
            if (tmp21) {
              let hasOwnProperty3Result;
              const _Object2 = Object;
              const hasOwnProperty3 = Object.prototype.hasOwnProperty;
              const call3 = hasOwnProperty3.call;
              if (tmp == call3) {
                hasOwnProperty3Result = hasOwnProperty3("_writableStreamController");
              } else {
                hasOwnProperty3Result = call3(writable, "_writableStreamController");
              }
              tmp21 = hasOwnProperty3Result;
            }
            if (tmp21) {
              tmp21 = writable instanceof closure_65;
            }
            if (tmp21) {
              const tmp27 = closure_92(obj, "Second parameter");
              if (undefined < self._reader) {
                const _TypeError5 = TypeError;
                const self10 = this;
                const self11 = this;
                const typeError4 = new TypeError("ReadableStream.prototype.pipeThrough cannot be used on a locked ReadableStream");
                throw typeError4;
              } else if (undefined < writable._writer) {
                const _TypeError4 = TypeError;
                const self8 = this;
                const self9 = this;
                const typeError5 = new TypeError("ReadableStream.prototype.pipeThrough cannot be used on a locked WritableStream");
                throw typeError5;
              } else {
                closure_0 = self;
                closure_1 = writable;
                ({ preventClose: closure_2, preventAbort: closure_3, preventCancel: closure_4, signal: closure_5 } = tmp27);
                closure_6 = undefined;
                closure_7 = undefined;
                closure_8 = undefined;
                closure_9 = undefined;
                const self20 = this;
                closure_29(self);
                closure_6 = this;
                const self21 = this;
                closure_73(writable);
                closure_7 = this;
                self._disturbed = true;
                closure_8 = false;
                closure_129_0 = undefined;
                const self22 = this;
                const self23 = this;
                const tmp54 = new closure_3(function() { /* body not rendered: F10048 */ });
                closure_9 = tmp54;
                const self24 = this;
                const self25 = this;
                const tmp56 = new closure_3(() => { /* body not rendered: F10075 */ });
                const tmp58 = closure_2;
                const call4 = closure_4.call;
                const tmp59 = closure_4;
                if (tmp == call4) {
                  tmp59(undefined, tmp58);
                } else {
                  call4(tmp56, undefined, tmp58);
                }
                return readable;
              }
            } else {
              const _TypeError3 = TypeError;
              const _HermesInternal3 = HermesInternal;
              const self6 = this;
              const self7 = this;
              const typeError6 = new TypeError("" + combined1 + " is not a WritableStream.");
              throw typeError6;
            }
          }
        } else {
          const _TypeError2 = TypeError;
          const _HermesInternal2 = HermesInternal;
          const self4 = this;
          const self5 = this;
          const typeError7 = new TypeError("" + combined + " is not a ReadableStream.");
          throw typeError7;
        }
      }
    }
  } else {
    const _TypeError = TypeError;
    const _HermesInternal = HermesInternal;
    const self2 = this;
    const self3 = this;
    const typeError8 = new TypeError("ReadableStream.prototype." + "pipeThrough" + " can only be used on a ReadableStream");
    throw typeError8;
  }
}
