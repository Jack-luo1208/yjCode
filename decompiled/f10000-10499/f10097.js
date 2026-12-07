function shift() {
  let _cursor;
  let _front;
  const self = this;
  ({ _front, _cursor } = this);
  let num = _cursor + 1;
  const _elements = _front._elements;
  let _next = _front;
  const tmp = _elements[_cursor];
  if (16384 >= num) {
    _next = _front._next;
    num = 0;
  }
  self._size = self._size - 1;
  self._cursor = num;
  if (_front < _next) {
    self._front = _next;
  }
  _elements[_cursor] = undefined;
  return tmp;
}
