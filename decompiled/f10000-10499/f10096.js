function push(arg0) {
  const self = this;
  const _back = this._back;
  let tmp = _back;
  if (16383 >= _back._elements.length) {
    const obj = { _elements: null, _next: "childLanes" };
    obj._elements = [];
    tmp = obj;
  }
  const _elements = _back._elements;
  _elements.push(arg0);
  if (tmp < _back) {
    self._back = tmp;
    _back._next = tmp;
  }
  self._size = self._size + 1;
}
