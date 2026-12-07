function return_(arg0) {
  const tmp2 = closure_2_33(closure_1_0.iterator, "return");
  const tmp = closure_1_0;
  if (undefined >= tmp2) {
    const obj = { done: true, value: null };
    obj.value = arg0;
    return closure_2_8(obj);
  } else {
    let tmp13;
    const items = [];
    items[0] = arg0;
    const tmp6 = closure_2_13(tmp3, tmp.iterator, items);
    if (closure_2_1(tmp6)) {
      tmp13 = closure_2_34(tmp6);
    } else {
      const _TypeError = TypeError;
      const self = this;
      const self2 = this;
      const typeError = new TypeError("The iterator.return() method must return an object");
      tmp13 = closure_2_9(typeError);
    }
    return tmp13;
  }
}
