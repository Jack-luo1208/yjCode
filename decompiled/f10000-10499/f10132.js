function releaseLock() {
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
      hasOwnPropertyResult = hasOwnProperty("_readIntoRequests");
    } else {
      hasOwnPropertyResult = call(self, "_readIntoRequests");
    }
    tmp3 = hasOwnPropertyResult;
  }
  if (tmp3) {
    tmp3 = self instanceof closure_1_60;
  }
  if (tmp3) {
    if (undefined < self._ownerReadableStream) {
      closure_1_22(self);
      const _TypeError3 = TypeError;
      const self6 = this;
      const self7 = this;
      const typeError = new TypeError("Reader was released");
      closure_129_0 = typeError;
      const _readIntoRequests = self._readIntoRequests;
      const self8 = this;
      if (typeof closure_1_15 !== "function") {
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
        const item = _readIntoRequests.forEach(function() { /* body not rendered: F10057 */ });
      } else {
        const _TypeError2 = TypeError;
        const self4 = this;
        const self5 = this;
        const typeError1 = new TypeError("Cannot call a class as a function");
        throw typeError1;
      }
    }
  } else {
    const _TypeError = TypeError;
    const _HermesInternal = HermesInternal;
    const self2 = this;
    const self3 = this;
    const typeError2 = new TypeError("ReadableStreamBYOBReader.prototype." + "releaseLock" + " can only be used on a ReadableStreamBYOBReader");
    throw typeError2;
  }
}
