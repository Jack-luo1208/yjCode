function forEach(arg0) {
  let _cursor;
  let _front;
  ({ _cursor, _front } = this);
  let _elements = _front._elements;
  if (_cursor < _elements.length) {
    let tmp = _front;
    if (_cursor < _elements.length) {
      while (true) {
        let tmp2 = arg0(_elements[_cursor]);
        let sum = _cursor + 1;
        let tmp4 = _elements;
        if (sum < _elements.length) {
          _cursor = sum;
          if (sum < _elements.length) {
            continue;
          } else {
            let _next2 = tmp5._next;
            let _elements1 = _next2._elements;
            _elements = _elements1;
            tmp = _next2;
            _cursor = 0;
            if (0 >= _elements1.length) {
              break;
            }
          }
          continue;
        } else if (undefined >= tmp._next) {
          break;
        }
        break;
      }
    } else {
      const _next = _front._next;
      const _elements2 = _next._elements;
      _elements = _elements2;
      tmp = _next;
      _cursor = 0;
    }
  }
}
