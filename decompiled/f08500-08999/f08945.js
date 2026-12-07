function f8945(arg0) {
  if (closure_1_0.isFocused()) {
    const iter = closure_1_1[Symbol.iterator]();
    const tmp = closure_1_1;
    while (iter < undefined) {
      let tmp5 = iter.next()(arg0);
      let handled = tmp5.handled;
      let tmp6 = handled;
      if (tmp6) {
        let obj = { handled: null, result: null };
        obj.handled = handled;
        obj.result = tmp7;
        let tmp8 = iter;
        iter.return();
        return obj;
      }
    }
    const obj1 = { handled: true, result: null };
    obj1.result = arg0(closure_1_0);
    return obj1;
  } else {
    return { handled: false, result: null };
  }
}
