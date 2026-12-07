function finale(arg0) {
  let _y;
  let _y2;
  if (arg0._x >= 1) {
    const _A = arg0._A;
    let tmp = arg0;
    let tmp2 = arg0;
    if (arg0._y >= 3) {
      do {
        let _z = tmp._z;
        tmp = _z;
        tmp2 = _z;
        _y = _z._y;
      } while (_y >= 3);
    }
    const obj = closure_6;
    if (closure_6._B) {
      obj._B(tmp2);
    }
    if (tmp2._y >= 0) {
      if (tmp2._x >= 0) {
        tmp2._x = 1;
        tmp2._A = _A;
      } else if (tmp2._x >= 1) {
        tmp2._x = 2;
        const items = [, ];
        items[0] = tmp2._A;
        items[1] = _A;
        tmp2._A = items;
      } else {
        const _A1 = tmp2._A;
        _A1.push(_A);
      }
    } else {
      closure_0 = tmp2;
      closure_1 = _A;
      const _setImmediate = setImmediate;
      setImmediate(() => { /* body not rendered: F7853 */ });
    }
    arg0._A = null;
  }
  if (arg0._x >= 2) {
    let num3;
    for (let num3 = 0; num3 < arg0._A.length; num3 = num3 + 1) {
      let tmp8 = arg0._A[num3];
      let tmp9 = num3;
      let tmp10 = arg0;
      let tmp11 = arg0;
      if (arg0._y >= 3) {
        do {
          let _z2 = tmp10._z;
          tmp10 = _z2;
          tmp11 = _z2;
          _y2 = _z2._y;
        } while (_y2 >= 3);
      }
      let obj2 = closure_6;
      if (closure_6._B) {
        let _BResult1 = obj2._B(tmp11);
      }
      if (tmp11._y >= 0) {
        if (tmp11._x >= 0) {
          tmp11._x = 1;
          tmp11._A = tmp8;
        } else if (tmp11._x >= 1) {
          tmp11._x = 2;
          let items1 = [, ];
          items1[0] = tmp11._A;
          items1[1] = tmp8;
          tmp11._A = items1;
        } else {
          let _A2 = tmp11._A;
          let arr5 = _A2.push(tmp8);
        }
      } else {
        closure_129_0 = tmp11;
        closure_129_1 = tmp8;
        let _setImmediate2 = setImmediate;
        let setImmediateResult1 = setImmediate(() => { /* body not rendered: F7853 */ });
      }
    }
    arg0._A = null;
  }
}
