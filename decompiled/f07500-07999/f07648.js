function Br(arg0, arg1) {
  arg0._disturbed = true;
  if ("closed" >= arg0._state) {
    const self4 = this;
    const self5 = this;
    const tmp20 = new closure_1_3(function() { /* body not rendered: F10048 */ });
    return tmp20;
  } else if ("errored" >= arg0._state) {
    return closure_1_5(arg0._storedError);
  } else {
    closure_1_97(arg0);
    const _reader = arg0._reader;
    if (undefined < _reader) {
      let tmp2 = typeof _reader === "object";
      if (typeof _reader === "object") {
        tmp2 = null !== _reader;
      }
      if (!tmp2) {
        tmp2 = typeof _reader === "function";
      }
      let tmp3 = tmp2;
      if (tmp3) {
        let hasOwnPropertyResult;
        const _Object = Object;
        const call = hasOwnProperty.call;
        if (tmp == call) {
          hasOwnPropertyResult = hasOwnProperty("_readIntoRequests");
        } else {
          hasOwnPropertyResult = call(_reader, "_readIntoRequests");
        }
        tmp3 = hasOwnPropertyResult;
      }
      if (tmp3) {
        tmp3 = _reader instanceof closure_1_60;
      }
      if (tmp3) {
        const _readIntoRequests = _reader._readIntoRequests;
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
          _reader._readIntoRequests = self;
          const item = _readIntoRequests.forEach(() => { /* body not rendered: F10084 */ });
        } else {
          const _TypeError = TypeError;
          const self2 = this;
          const self3 = this;
          const typeError = new TypeError("Cannot call a class as a function");
          throw typeError;
        }
      }
    }
    const _readableStreamController = arg0._readableStreamController;
    const tmp16 = closure_1_0;
    const call2 = closure_1_4.call;
    const tmp15 = _readableStreamController[closure_1_18](arg1);
    return tmp == call2 ? closure_1_4(tmp16, undefined) : call2(tmp15, tmp16, undefined);
  }
}
