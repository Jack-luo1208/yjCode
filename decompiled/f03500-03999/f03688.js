function __getValue() {
  let num;
  const obj = {};
  const keys = Object.keys(this._props);
  const length = keys.length;
  for (let num = 0; num < length; num = num + 1) {
    let tmp = keys[num];
    let obj2 = this._props[tmp];
    let tmp2 = closure_1_7;
    let tmp3 = num;
    if (obj2 instanceof closure_1_7.default) {
      obj[tmp] = obj2.__getValue();
    } else {
      let tmp4 = closure_1_6;
      if (obj2 instanceof closure_1_6.AnimatedEvent) {
        obj[tmp] = obj2.__getHandler();
      } else {
        obj[tmp] = obj2;
      }
    }
  }
  return obj;
}
