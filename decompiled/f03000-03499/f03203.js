function forEach(arg0, arg1) {
  if (typeof arg0 !== "function") {
    const _TypeError = TypeError;
    const self = this;
    const self2 = this;
    const typeError = new TypeError("The \"callback\" argument must be of type function");
    throw typeError;
  } else {
    const self3 = this;
    const list = this[closure_1_74].list;
    let num = 0;
    if (0 < list.length) {
      do {
        let call = arg0.call;
        let tmp2 = list[num][1];
        let first = list[num][0];
        let tmp4 = num;
        if (tmp == call) {
          let tmp11 = arg0(tmp2, first, self3);
        } else {
          let tmp5 = arg0;
          let tmp6 = arg1;
          let tmp7 = tmp2;
          let tmp8 = first;
          let tmp9 = self3;
          let callResult = call(arg1, tmp2, first, self3);
        }
        num = num + 1;
      } while (num < list.length);
    }
  }
}
