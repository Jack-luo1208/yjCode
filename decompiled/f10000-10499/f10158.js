function error() {
  const tmp2 = arg0;
  const self = this;
  let tmp3 = typeof this === "object";
  if (typeof this === "object") {
    tmp3 = null !== self;
  }
  if (!tmp3) {
    tmp3 = typeof self === "function";
  }
  let tmp4 = tmp3;
  if (tmp4) {
    let hasOwnPropertyResult;
    const _Object = Object;
    const call = hasOwnProperty.call;
    if (tmp == call) {
      hasOwnPropertyResult = hasOwnProperty("_controlledReadableStream");
    } else {
      hasOwnPropertyResult = call(self, "_controlledReadableStream");
    }
    tmp4 = hasOwnPropertyResult;
  }
  if (tmp4) {
    tmp4 = self instanceof closure_1_85;
  }
  if (tmp4) {
    const _controlledReadableStream = self._controlledReadableStream;
    if ("readable" >= _controlledReadableStream._state) {
      const self6 = this;
      if (typeof closure_1_15 !== "function") {
        const merged = Object.assign();
      }
      if (self6 instanceof closure_143_0) {
        self6._cursor = 0;
        self6._size = 0;
        const obj = { _elements: null, _next: "childLanes" };
        obj._elements = [];
        self6._front = obj;
        self6._back = self6._front;
        self6._cursor = 0;
        self6._size = 0;
        self._queue = self6;
        self._queueTotalSize = 0;
        self._pullAlgorithm = undefined;
        self._cancelAlgorithm = undefined;
        self._strategySizeAlgorithm = undefined;
        closure_1_98(_controlledReadableStream, tmp2);
      } else {
        const _TypeError2 = TypeError;
        const self4 = this;
        const self5 = this;
        const typeError = new TypeError("Cannot call a class as a function");
        throw typeError;
      }
    }
  } else {
    const _TypeError = TypeError;
    const _HermesInternal = HermesInternal;
    const self2 = this;
    const self3 = this;
    const typeError1 = new TypeError("ReadableStreamDefaultController.prototype." + "error" + " can only be used on a ReadableStreamDefaultController");
    throw typeError1;
  }
}
