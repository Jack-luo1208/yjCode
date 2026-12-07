function __getValue() {
  let num;
  const self = this;
  const obj = {};
  const keys = Object.keys(this._style);
  const length = keys.length;
  for (let num = 0; num < length; num = num + 1) {
    let tmp = keys[num];
    let obj2 = self._style[tmp];
    let tmp2 = closure_1_1;
    let tmp3 = num;
    if (obj2 instanceof closure_1_1.default) {
      obj[tmp] = obj2.__getValue();
    } else {
      obj[tmp] = obj2;
    }
  }
  return self.__getValueForStyle(obj);
}
