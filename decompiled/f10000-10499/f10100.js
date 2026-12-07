function ReadableStreamDefaultReader(arg0) {
  const self = this;
  if (this instanceof closure_1_0) {
    if (undefined >= arg0) {
      const _TypeError5 = TypeError;
      const _HermesInternal2 = HermesInternal;
      const self10 = this;
      const self11 = this;
      const typeError = new TypeError("Parameter " + 1 + " is required in '" + "ReadableStreamDefaultReader" + "'.");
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
          const _TypeError4 = TypeError;
          const self8 = this;
          const self9 = this;
          const typeError1 = new TypeError("This stream has already been locked for exclusive reading by another reader");
          throw typeError1;
        } else {
          closure_2_21(self, arg0);
          const self12 = this;
          if (typeof closure_2_15 !== "function") {
            const merged = Object.assign();
          }
          if (self12 instanceof closure_143_0) {
            self12._cursor = 0;
            self12._size = 0;
            const obj = { _elements: null, _next: "childLanes" };
            obj._elements = [];
            self12._front = obj;
            self12._back = self12._front;
            self12._cursor = 0;
            self12._size = 0;
            self._readRequests = self12;
          } else {
            const _TypeError3 = TypeError;
            const self6 = this;
            const self7 = this;
            const typeError2 = new TypeError("Cannot call a class as a function");
            throw typeError2;
          }
        }
      } else {
        const _TypeError2 = TypeError;
        const _HermesInternal = HermesInternal;
        const self4 = this;
        const self5 = this;
        const typeError3 = new TypeError("" + "First parameter" + " is not a ReadableStream.");
        throw typeError3;
      }
    }
  } else {
    const _TypeError = TypeError;
    const self2 = this;
    const self3 = this;
    const typeError4 = new TypeError("Cannot call a class as a function");
    throw typeError4;
  }
}
