function ReadableStreamBYOBReader(arg0) {
  const self = this;
  if (this instanceof closure_1_0) {
    if (undefined >= arg0) {
      const _TypeError6 = TypeError;
      const _HermesInternal2 = HermesInternal;
      const self13 = this;
      const self14 = this;
      const typeError = new TypeError("Parameter " + 1 + " is required in '" + "ReadableStreamBYOBReader" + "'.");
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
          hasOwnPropertyResult = hasOwnProperty("_readableStreamController");
        } else {
          hasOwnPropertyResult = call(arg0, "_readableStreamController");
        }
        tmp7 = hasOwnPropertyResult;
      }
      if (tmp7) {
        tmp7 = arg0 instanceof closure_2_93;
      }
      if (tmp7) {
        if (undefined < arg0._reader) {
          const _TypeError5 = TypeError;
          const self11 = this;
          const self12 = this;
          const typeError1 = new TypeError("This stream has already been locked for exclusive reading by another reader");
          throw typeError1;
        } else {
          const _readableStreamController = arg0._readableStreamController;
          let tmp14 = typeof _readableStreamController === "object";
          if (typeof _readableStreamController === "object") {
            tmp14 = null !== _readableStreamController;
          }
          if (!tmp14) {
            tmp14 = typeof _readableStreamController === "function";
          }
          let tmp15 = tmp14;
          if (tmp15) {
            let hasOwnProperty2Result;
            const _Object2 = Object;
            const hasOwnProperty2 = Object.prototype.hasOwnProperty;
            const call2 = hasOwnProperty2.call;
            if (tmp == call2) {
              hasOwnProperty2Result = hasOwnProperty2("_controlledReadableByteStream");
            } else {
              hasOwnProperty2Result = call2(_readableStreamController, "_controlledReadableByteStream");
            }
            tmp15 = hasOwnProperty2Result;
          }
          if (tmp15) {
            tmp15 = _readableStreamController instanceof closure_2_45;
          }
          if (tmp15) {
            closure_2_21(self, arg0);
            const self8 = this;
            if (typeof closure_2_15 !== "function") {
              const merged = Object.assign();
            }
            if (self8 instanceof closure_143_0) {
              self8._cursor = 0;
              self8._size = 0;
              const obj = { _elements: null, _next: "childLanes" };
              obj._elements = [];
              self8._front = obj;
              self8._back = self8._front;
              self8._cursor = 0;
              self8._size = 0;
              self._readIntoRequests = self8;
            } else {
              const _TypeError4 = TypeError;
              const self9 = this;
              const self10 = this;
              const typeError2 = new TypeError("Cannot call a class as a function");
              throw typeError2;
            }
          } else {
            const _TypeError3 = TypeError;
            const self6 = this;
            const self7 = this;
            const typeError3 = new TypeError("Cannot construct a ReadableStreamBYOBReader for a stream not constructed with a byte source");
            throw typeError3;
          }
        }
      } else {
        const _TypeError2 = TypeError;
        const _HermesInternal = HermesInternal;
        const self4 = this;
        const self5 = this;
        const typeError4 = new TypeError("" + "First parameter" + " is not a ReadableStream.");
        throw typeError4;
      }
    }
  } else {
    const _TypeError = TypeError;
    const self2 = this;
    const self3 = this;
    const typeError5 = new TypeError("Cannot call a class as a function");
    throw typeError5;
  }
}
