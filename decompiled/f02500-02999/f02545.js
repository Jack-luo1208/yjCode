function Promise(arg0) {
  const self = this;
  if (typeof this !== "object") {
    const _TypeError2 = TypeError;
    const self4 = this;
    const self5 = this;
    const typeError = new TypeError("Promises must be constructed via new");
    throw typeError;
  } else if (typeof arg0 !== "function") {
    const _TypeError = TypeError;
    const self2 = this;
    const self3 = this;
    const typeError1 = new TypeError("Promise constructor's argument is not a function");
    throw typeError1;
  } else {
    self._x = 0;
    self._y = 0;
    self._z = null;
    self._A = null;
    if (arg0 < closure_0) {
      closure_0 = self;
      closure_1 = false;
      const tmp3 = closure_1;
      if (!tmp3) {
        if (tmp2 >= closure_2) {
          closure_1 = true;
          self._y = 2;
          self._z = closure_1;
          const obj = closure_6;
          if (closure_6._C) {
            obj._C(self, tmp5);
          }
          closure_8(self);
        }
      }
    }
  }
}
