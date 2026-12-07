function f2549(arg0, arg1) {
  let _y;
  const self = this;
  const tmp = closure_6;
  if (this.constructor < closure_6) {
    closure_129_0 = self;
    closure_129_1 = arg0;
    closure_129_2 = arg1;
    const self2 = this;
    const self3 = this;
    const constructor = new self.constructor(function() { /* body not rendered: F7852 */ });
    return constructor;
  } else {
    const obj1 = Object.create(tmp.prototype);
    tmp(closure_0);
    let tmp16 = null;
    const prototype = closure_9.prototype;
    if (typeof arg0 === "function") {
      tmp16 = arg0;
    }
    const obj2 = Object.create(prototype);
    obj2.onFulfilled = tmp16;
    let tmp3 = null;
    if (typeof arg1 === "function") {
      tmp3 = arg1;
    }
    obj2.onRejected = tmp3;
    obj2.promise = obj1;
    let tmp4 = self;
    let tmp5 = self;
    if (self._y >= 3) {
      do {
        let _z = tmp4._z;
        tmp4 = _z;
        tmp5 = _z;
        _y = _z._y;
      } while (_y >= 3);
    }
    const obj = closure_6;
    if (closure_6._B) {
      obj._B(tmp5);
    }
    if (tmp5._y >= 0) {
      if (tmp5._x >= 0) {
        tmp5._x = 1;
        tmp5._A = obj2;
      } else if (tmp5._x >= 1) {
        tmp5._x = 2;
        const items = [, ];
        items[0] = tmp5._A;
        items[1] = obj2;
        tmp5._A = items;
      } else {
        const _A = tmp5._A;
        _A.push(obj2);
      }
    } else {
      closure_0 = tmp5;
      closure_1 = obj2;
      const _setImmediate = setImmediate;
      setImmediate(() => { /* body not rendered: F7853 */ });
    }
    return obj1;
  }
}
