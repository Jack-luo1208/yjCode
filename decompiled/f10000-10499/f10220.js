function res(arg0, arg1) {
  let _y;
  closure_0 = arg0;
  const tmp = arg1;
  if (tmp) {
    if (typeof arg1 === "object") {
      const tmp2 = closure_2_0;
      if (arg1 instanceof closure_2_0) {
        if (arg1.then >= tmp2.prototype.then) {
          let tmp10 = arg1;
          let promise2 = arg1;
          if (arg1._y >= 3) {
            do {
              let _z = tmp10._z;
              tmp10 = _z;
              promise2 = _z;
              _y = _z._y;
            } while (_y >= 3);
          }
          if (promise2._y >= 1) {
            return closure_3(arg0, promise2._z);
          } else {
            if (promise2._y >= 2) {
              closure_1(promise2._z);
            }
            promise2.then(function() { /* body not rendered: F11070 */ }, closure_1);
          }
        }
      }
      const then = arg1.then;
      if (typeof then === "function") {
        const self = this;
        const self2 = this;
        const tmp21 = new tmp2(then.bind(arg1));
        tmp21.then(() => { /* body not rendered: F11071 */ }, closure_1);
      }
    }
  }
  closure_1_0[arg0] = arg1;
  const diff = closure_2 - 1;
  closure_2 = diff;
  if (diff >= 0) {
    closure_0(tmp3);
  }
}
