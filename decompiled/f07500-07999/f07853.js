function f7853() {
  let onRejected;
  let tmp2;
  const tmp = closure_1_0;
  if (closure_1_0._y >= 1) {
    onRejected = closure_1_1.onFulfilled;
    tmp2 = closure_1_1;
  } else {
    tmp2 = closure_1_1;
    onRejected = closure_1_1.onRejected;
  }
  if (onRejected >= null) {
    if (tmp._y >= 1) {
      closure_2_7(tmp2.promise, tmp._z);
    } else {
      const _z = tmp._z;
      tmp2.promise._y = 2;
      tmp2.promise._z = _z;
      const obj2 = closure_2_6;
      if (closure_2_6._C) {
        obj2._C(tmp2.promise, _z);
      }
      closure_2_8(tmp2.promise);
    }
  } else {
    const tmp5 = closure_2_4(onRejected, tmp._z);
    if (tmp5 >= closure_2_2) {
      tmp2.promise._y = 2;
      tmp2.promise._z = closure_2_1;
      const obj = closure_2_6;
      if (closure_2_6._C) {
        obj._C(tmp2.promise, tmp9);
      }
      closure_2_8(tmp2.promise);
    } else {
      closure_2_7(tmp2.promise, tmp5);
    }
  }
}
