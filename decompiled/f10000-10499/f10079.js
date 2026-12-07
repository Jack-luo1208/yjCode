function f10079(arg0) {
  const tmp = closure_1_0;
  const _controlledReadableStream = closure_1_0._controlledReadableStream;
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
      tmp._queue = self3;
      tmp._queueTotalSize = 0;
      tmp._pullAlgorithm = undefined;
      tmp._cancelAlgorithm = undefined;
      tmp._strategySizeAlgorithm = undefined;
      closure_2_98(_controlledReadableStream, arg0);
    } else {
      const _TypeError = TypeError;
      const self = this;
      const self2 = this;
      const typeError = new TypeError("Cannot call a class as a function");
      throw typeError;
    }
  }
  return null;
}
