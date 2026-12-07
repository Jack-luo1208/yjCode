function jr(arg0, arg1) {
  arg0._state = "errored";
  arg0._storedError = arg1;
  const _reader = arg0._reader;
  if (undefined < _reader) {
    if (undefined < _reader._closedPromise_reject) {
      const tmp2 = closure_1_2;
      const call = closure_1_4.call;
      const _closedPromise = _reader._closedPromise;
      const tmp3 = closure_1_4;
      if (tmp == call) {
        tmp3(undefined, tmp2);
      } else {
        call(_closedPromise, undefined, tmp2);
      }
      const result = _reader._closedPromise_reject(arg1);
      _reader._closedPromise_resolve = undefined;
      _reader._closedPromise_reject = undefined;
    }
    let tmp7 = typeof _reader === "object";
    if (typeof _reader === "object") {
      tmp7 = null !== _reader;
    }
    if (!tmp7) {
      tmp7 = typeof _reader === "function";
    }
    let tmp8 = tmp7;
    if (tmp8) {
      let hasOwnPropertyResult;
      const _Object = Object;
      const call2 = hasOwnProperty.call;
      if (tmp == call2) {
        hasOwnPropertyResult = hasOwnProperty("_readRequests");
      } else {
        hasOwnPropertyResult = call2(_reader, "_readRequests");
      }
      tmp8 = hasOwnPropertyResult;
    }
    if (tmp8) {
      tmp8 = _reader instanceof closure_1_29;
    }
    if (tmp8) {
      closure_130_0 = arg1;
      const _readRequests = _reader._readRequests;
      const self4 = this;
      if (typeof closure_1_15 !== "function") {
        const merged = Object.assign();
      }
      if (self4 instanceof closure_143_0) {
        self4._cursor = 0;
        self4._size = 0;
        const obj1 = { _elements: null, _next: "childLanes" };
        obj1._elements = [];
        self4._front = obj1;
        self4._back = self4._front;
        self4._cursor = 0;
        self4._size = 0;
        _reader._readRequests = self4;
        const item = _readRequests.forEach(() => { /* body not rendered: F10050 */ });
      } else {
        const _TypeError2 = TypeError;
        const self5 = this;
        const self6 = this;
        const typeError = new TypeError("Cannot call a class as a function");
        throw typeError;
      }
    } else {
      closure_129_0 = arg1;
      const _readIntoRequests = _reader._readIntoRequests;
      const self = this;
      if (typeof closure_1_15 !== "function") {
        const merged1 = Object.assign();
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
        _reader._readIntoRequests = self;
        const item1 = _readIntoRequests.forEach(function() { /* body not rendered: F10057 */ });
      } else {
        const _TypeError = TypeError;
        const self2 = this;
        const self3 = this;
        const typeError1 = new TypeError("Cannot call a class as a function");
        throw typeError1;
      }
    }
  }
}
