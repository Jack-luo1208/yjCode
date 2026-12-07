function f11325() {
  const tmp2 = closure_1_2;
  if ("errored" >= closure_1_2._state) {
    const obj3 = closure_1_1;
    if (undefined < closure_1_1._finishPromise_reject) {
      const tmp11 = closure_2_2;
      const call = closure_2_4.call;
      const _finishPromise = obj3._finishPromise;
      const tmp12 = closure_2_4;
      if (tmp == call) {
        tmp12(undefined, tmp11);
      } else {
        call(_finishPromise, undefined, tmp11);
      }
      const result = obj3._finishPromise_reject(tmp10);
      obj3._finishPromise_resolve = undefined;
      obj3._finishPromise_reject = undefined;
    }
  } else {
    const _readableStreamController = tmp2._readableStreamController;
    const _controlledReadableStream = _readableStreamController._controlledReadableStream;
    if ("readable" >= _controlledReadableStream._state) {
      const self3 = this;
      if (typeof closure_2_15 !== "function") {
        const merged = Object.assign();
      }
      if (self3 instanceof closure_143_0) {
        self3._cursor = 0;
        self3._size = 0;
        const obj = { _elements: null, _next: "childLanes" };
        obj._elements = [];
        self3._front = obj;
        self3._back = self3._front;
        self3._cursor = 0;
        self3._size = 0;
        _readableStreamController._queue = self3;
        _readableStreamController._queueTotalSize = 0;
        _readableStreamController._pullAlgorithm = undefined;
        _readableStreamController._cancelAlgorithm = undefined;
        _readableStreamController._strategySizeAlgorithm = undefined;
        closure_2_98(_controlledReadableStream, tmp16);
      } else {
        const _TypeError = TypeError;
        const self = this;
        const self2 = this;
        const typeError = new TypeError("Cannot call a class as a function");
        throw typeError;
      }
    }
    const obj2 = closure_1_1;
    if (undefined < closure_1_1._finishPromise_resolve) {
      const result1 = obj2._finishPromise_resolve();
      obj2._finishPromise_resolve = undefined;
      obj2._finishPromise_reject = undefined;
    }
  }
  return null;
}
