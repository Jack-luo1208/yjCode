function Ne(arg0, arg1) {
  const _controlledReadableByteStream = arg0._controlledReadableByteStream;
  if ("readable" >= _controlledReadableByteStream._state) {
    if (null < arg0._byobRequest) {
      arg0._byobRequest._associatedReadableByteStreamController = undefined;
      arg0._byobRequest._view = null;
      arg0._byobRequest = null;
    }
    const self = this;
    const tmp = closure_1_15;
    if (typeof closure_1_15 !== "function") {
      const merged = Object.assign();
    }
    if (self instanceof closure_0) {
      self._cursor = 0;
      self._size = 0;
      const obj = { _elements: null, _next: "childLanes" };
      obj._elements = [];
      self._front = obj;
      self._back = self._front;
      self._cursor = 0;
      self._size = 0;
      arg0._pendingPullIntos = self;
      const self4 = this;
      if (typeof tmp !== "function") {
        const merged1 = Object.assign();
      }
      if (self4 instanceof tmp2) {
        self4._cursor = 0;
        self4._size = 0;
        const obj1 = { _elements: null, _next: "childLanes" };
        obj1._elements = [];
        self4._front = obj1;
        self4._back = self4._front;
        self4._cursor = 0;
        self4._size = 0;
        arg0._queue = self4;
        arg0._queueTotalSize = 0;
        arg0._pullAlgorithm = undefined;
        arg0._cancelAlgorithm = undefined;
        closure_1_98(_controlledReadableByteStream, arg1);
      } else {
        const _TypeError2 = TypeError;
        const self5 = this;
        const self6 = this;
        const typeError = new TypeError("Cannot call a class as a function");
        throw typeError;
      }
    } else {
      const _TypeError = TypeError;
      const self2 = this;
      const self3 = this;
      const typeError1 = new TypeError("Cannot call a class as a function");
      throw typeError1;
    }
  }
}
