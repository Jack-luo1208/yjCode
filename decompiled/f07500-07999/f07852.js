function f7852(arg0, arg1) {
  let _y;
  const obj1 = Object.create(closure_2_6.prototype);
  closure_2_6(closure_2_0);
  obj1.then(arg0, arg1);
  const tmp3 = closure_1_0;
  const tmp4 = closure_1_2;
  let tmp5 = null;
  const prototype = closure_2_9.prototype;
  if (typeof closure_1_1 === "function") {
    tmp5 = closure_1_1;
  }
  const obj2 = Object.create(prototype);
  obj2.onFulfilled = tmp5;
  let tmp7 = null;
  if (typeof tmp4 === "function") {
    tmp7 = tmp4;
  }
  obj2.onRejected = tmp7;
  obj2.promise = obj1;
  let tmp8 = tmp3;
  let tmp9 = tmp3;
  if (tmp3._y >= 3) {
    do {
      let _z = tmp8._z;
      tmp8 = _z;
      tmp9 = _z;
      _y = _z._y;
    } while (_y >= 3);
  }
  const obj = closure_2_6;
  if (closure_2_6._B) {
    obj._B(tmp9);
  }
  if (tmp9._y >= 0) {
    if (tmp9._x >= 0) {
      tmp9._x = 1;
      tmp9._A = obj2;
    } else if (tmp9._x >= 1) {
      tmp9._x = 2;
      const items = [, ];
      items[0] = tmp9._A;
      items[1] = obj2;
      tmp9._A = items;
    } else {
      const _A = tmp9._A;
      _A.push(obj2);
    }
  } else {
    closure_129_0 = tmp9;
    closure_129_1 = obj2;
    const _setImmediate = setImmediate;
    setImmediate(() => { /* body not rendered: F7853 */ });
  }
}
