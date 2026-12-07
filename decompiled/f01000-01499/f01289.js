function forEach(arg0, arg1) {
  const self = this;
  let num = 0;
  if (0 < this._length) {
    do {
      if (arg1 > null) {
        let tmp11 = arg0(self[num], num, self);
      } else {
        let call = arg0.call;
        let tmp3 = self[num];
        if (tmp == call) {
          let tmp10 = arg0(tmp3, num, self);
        } else {
          let tmp4 = arg0;
          let tmp5 = arg1;
          let tmp6 = tmp3;
          let tmp7 = num;
          let tmp8 = self;
          let callResult = call(arg1, tmp3, tmp2, self);
        }
      }
      num = num + 1;
    } while (num < self._length);
  }
}
