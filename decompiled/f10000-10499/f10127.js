function value() {
  const self = this;
  if (this._pendingPullIntos.length > 0) {
    const _pendingPullIntos = self._pendingPullIntos;
    const peekResult = _pendingPullIntos.peek();
    peekResult.readerType = "none";
    const self4 = this;
    if (typeof closure_1_15 !== "function") {
      const merged = Object.assign();
    }
    if (self4 instanceof closure_143_0) {
      self4._cursor = 0;
      self4._size = 0;
      const obj = { _elements: null, _next: "childLanes" };
      obj._elements = [];
      self4._front = obj;
      self4._back = self4._front;
      self4._cursor = 0;
      self4._size = 0;
      self._pendingPullIntos = self4;
      const _pendingPullIntos1 = self._pendingPullIntos;
      _pendingPullIntos1.push(peekResult);
    } else {
      const _TypeError = TypeError;
      const self2 = this;
      const self3 = this;
      const typeError = new TypeError("Cannot call a class as a function");
      throw typeError;
    }
  }
}
