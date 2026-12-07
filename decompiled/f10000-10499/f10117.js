function respond(arg0) {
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
      hasOwnPropertyResult = hasOwnProperty("_associatedReadableByteStreamController");
    } else {
      hasOwnPropertyResult = call(self, "_associatedReadableByteStreamController");
    }
    tmp3 = hasOwnPropertyResult;
  }
  if (tmp3) {
    tmp3 = self instanceof closure_1_44;
  }
  if (tmp3) {
    if (undefined >= arg0) {
      const _TypeError8 = TypeError;
      const _HermesInternal4 = HermesInternal;
      const self18 = this;
      const self19 = this;
      const typeError = new TypeError("Parameter " + 1 + " is required in '" + "respond" + "'.");
      throw typeError;
    } else {
      const _Number = Number;
      const _Number2 = Number;
      const NumberResult = Number(arg0);
      let num = 0;
      if (0 < NumberResult) {
        num = NumberResult;
      }
      const tmp11 = closure_1_24;
      if (closure_1_24(num)) {
        const tmp15 = closure_1_25(num);
        let num2 = 0;
        if (0 < tmp15) {
          num2 = tmp15;
        }
        if (num2 >= 0) {
          if (num2 <= MAX_SAFE_INTEGER) {
            let num3 = 0;
            if (tmp11(num2)) {
              num3 = 0;
              if (0 < num2) {
                num3 = num2;
              }
            }
            if (undefined >= self._associatedReadableByteStreamController) {
              const _TypeError6 = TypeError;
              const self14 = this;
              const self15 = this;
              const typeError1 = new TypeError("This BYOB request has been invalidated");
              throw typeError1;
            } else if (closure_1_31(self._view.buffer)) {
              const _TypeError5 = TypeError;
              const self12 = this;
              const self13 = this;
              const typeError2 = new TypeError("The BYOB request's buffer has been detached and so cannot be used as a response");
              throw typeError2;
            } else {
              const _associatedReadableByteStreamController = self._associatedReadableByteStreamController;
              const _pendingPullIntos = _associatedReadableByteStreamController._pendingPullIntos;
              const peekResult = _pendingPullIntos.peek();
              if ("closed" >= _associatedReadableByteStreamController._controlledReadableByteStream._state) {
                if (0 < num3) {
                  const _TypeError4 = TypeError;
                  const self10 = this;
                  const self11 = this;
                  const typeError3 = new TypeError("bytesWritten must be 0 when calling respond() on a closed stream");
                  throw typeError3;
                }
              } else if (0 >= num3) {
                const _TypeError3 = TypeError;
                const self8 = this;
                const self9 = this;
                const typeError4 = new TypeError("bytesWritten must be greater than 0 when calling respond() on a readable stream");
                throw typeError4;
              } else if (peekResult.bytesFilled + num3 > peekResult.byteLength) {
                const _RangeError = RangeError;
                const self6 = this;
                const self7 = this;
                const rangeError = new RangeError("bytesWritten out of range");
                throw rangeError;
              }
              peekResult.buffer = closure_1_30(peekResult.buffer);
              closure_1_52(_associatedReadableByteStreamController, num3);
            }
          }
        }
        const _TypeError7 = TypeError;
        const _HermesInternal3 = HermesInternal;
        const self16 = this;
        const self17 = this;
        const typeError5 = new TypeError("" + "First parameter" + " is outside the accepted range of 0 to " + MAX_SAFE_INTEGER + ", inclusive");
        throw typeError5;
      } else {
        const _TypeError2 = TypeError;
        const _HermesInternal2 = HermesInternal;
        const self4 = this;
        const self5 = this;
        const typeError6 = new TypeError("" + "First parameter" + " is not a finite number");
        throw typeError6;
      }
    }
  } else {
    const _TypeError = TypeError;
    const _HermesInternal = HermesInternal;
    const self2 = this;
    const self3 = this;
    const typeError7 = new TypeError("ReadableStreamBYOBRequest.prototype." + "respond" + " can only be used on a ReadableStreamBYOBRequest");
    throw typeError7;
  }
}
