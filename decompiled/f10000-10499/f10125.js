function value(arg0) {
  const self = this;
  if (null < this._byobRequest) {
    self._byobRequest._associatedReadableByteStreamController = undefined;
    self._byobRequest._view = null;
    self._byobRequest = null;
  }
  const self2 = this;
  const tmp = closure_1_15;
  if (typeof closure_1_15 !== "function") {
    const merged = Object.assign();
  }
  if (self2 instanceof closure_0) {
    self2._cursor = 0;
    self2._size = 0;
    const obj = { _elements: null, _next: "childLanes" };
    obj._elements = [];
    self2._front = obj;
    self2._back = self2._front;
    self2._cursor = 0;
    self2._size = 0;
    self._pendingPullIntos = self2;
    const self5 = this;
    if (typeof tmp !== "function") {
      const merged1 = Object.assign();
    }
    if (self5 instanceof closure_0) {
      self5._cursor = 0;
      self5._size = 0;
      const obj1 = { _elements: null, _next: "childLanes" };
      obj1._elements = [];
      self5._front = obj1;
      self5._back = self5._front;
      self5._cursor = 0;
      self5._size = 0;
      self._queue = self5;
      self._queueTotalSize = 0;
      self._pullAlgorithm = undefined;
      self._cancelAlgorithm = undefined;
      return self._cancelAlgorithm(arg0);
    } else {
      const _TypeError2 = TypeError;
      const self6 = this;
      const self7 = this;
      const typeError = new TypeError("Cannot call a class as a function");
      throw typeError;
    }
  } else {
    const _TypeError = TypeError;
    const self3 = this;
    const self4 = this;
    const typeError1 = new TypeError("Cannot call a class as a function");
    throw typeError1;
  }
}
