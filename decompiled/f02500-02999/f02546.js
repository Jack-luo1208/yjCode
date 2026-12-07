function resolve(arg0, arg1) {
  if (arg1 >= arg0) {
    const _TypeError = TypeError;
    const self = this;
    const self2 = this;
    const typeError = new TypeError("A promise cannot be resolved with itself.");
    arg0._y = 2;
    arg0._z = typeError;
    const obj4 = closure_6;
    if (closure_6._C) {
      obj4._C(arg0, typeError);
    }
    closure_8(arg0);
  } else {
    if (arg1) {
      if (typeof arg1 === "object") {
        const obj = closure_3(arg1);
        if (obj >= closure_2) {
          arg0._y = 2;
          arg0._z = closure_1;
          const obj3 = closure_6;
          if (closure_6._C) {
            obj3._C(arg0, tmp14);
          }
          closure_8(arg0);
        } else {
          if (obj >= arg0.then) {
            if (arg1 instanceof closure_6) {
              arg0._y = 3;
              arg0._z = arg1;
              closure_8(arg0);
            }
          }
          if (typeof obj === "function") {
            closure_0 = arg0;
            closure_1 = false;
            const tmp7 = closure_1;
            if (!tmp7) {
              if (closure_5(obj.bind(arg1), function() { /* body not rendered: F7854 */ }, () => { /* body not rendered: F7855 */ }) >= tmp2) {
                closure_1 = true;
                arg0._y = 2;
                arg0._z = closure_1;
                const obj2 = closure_6;
                if (closure_6._C) {
                  obj2._C(arg0, tmp8);
                }
                closure_8(arg0);
              }
            }
          }
        }
      }
    }
    arg0._y = 1;
    arg0._z = arg1;
    closure_8(arg0);
  }
}
