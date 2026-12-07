function Or(arg0) {
  arg0._state = "closed";
  const _reader = arg0._reader;
  if (undefined < _reader) {
    if (undefined < _reader._closedPromise_resolve) {
      const result = _reader._closedPromise_resolve(undefined);
      _reader._closedPromise_resolve = undefined;
      _reader._closedPromise_reject = undefined;
    }
    let tmp3 = typeof _reader === "object";
    if (typeof _reader === "object") {
      tmp3 = null !== _reader;
    }
    if (!tmp3) {
      tmp3 = typeof _reader === "function";
    }
    let tmp4 = tmp3;
    if (tmp4) {
      let hasOwnPropertyResult;
      const _Object = Object;
      const call = hasOwnProperty.call;
      if (tmp == call) {
        hasOwnPropertyResult = hasOwnProperty("_readRequests");
      } else {
        hasOwnPropertyResult = call(_reader, "_readRequests");
      }
      tmp4 = hasOwnPropertyResult;
    }
    if (tmp4) {
      tmp4 = _reader instanceof closure_1_29;
    }
    if (tmp4) {
      const _readRequests = _reader._readRequests;
      const self = this;
      if (typeof closure_1_15 !== "function") {
        const merged = Object.assign();
      }
      if (self instanceof closure_143_0) {
        self._cursor = 0;
        self._size = 0;
        const obj = { _elements: null, _next: "childLanes" };
        obj._elements = [];
        self._front = obj;
        self._back = self._front;
        self._cursor = 0;
        self._size = 0;
        _reader._readRequests = self;
        const item = _readRequests.forEach(function() { /* body not rendered: F10085 */ });
      } else {
        const _TypeError = TypeError;
        const self2 = this;
        const self3 = this;
        const typeError = new TypeError("Cannot call a class as a function");
        throw typeError;
      }
    }
  }
}
