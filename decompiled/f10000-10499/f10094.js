function v() {
  const self = this;
  if (this instanceof closure_1_0) {
    self._cursor = 0;
    self._size = 0;
    const obj = { _elements: null, _next: "childLanes" };
    obj._elements = [];
    self._front = obj;
    self._back = self._front;
    self._cursor = 0;
    self._size = 0;
  } else {
    const _TypeError = TypeError;
    const self2 = this;
    const self3 = this;
    const typeError = new TypeError("Cannot call a class as a function");
    throw typeError;
  }
}
