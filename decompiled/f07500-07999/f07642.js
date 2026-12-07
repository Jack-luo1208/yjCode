function br(arg0, arg1) {
  const _controlledReadableStream = arg0._controlledReadableStream;
  if ("readable" >= _controlledReadableStream._state) {
    const self3 = this;
    if (typeof closure_1_15 !== "function") {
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
      arg0._queue = self3;
      arg0._queueTotalSize = 0;
      arg0._pullAlgorithm = undefined;
      arg0._cancelAlgorithm = undefined;
      arg0._strategySizeAlgorithm = undefined;
      closure_1_98(_controlledReadableStream, arg1);
    } else {
      const _TypeError = TypeError;
      const self = this;
      const self2 = this;
      const typeError = new TypeError("Cannot call a class as a function");
      throw typeError;
    }
  }
}
