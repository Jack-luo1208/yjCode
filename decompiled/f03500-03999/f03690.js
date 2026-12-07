function __getNativeAnimatedEventTuples() {
  let num;
  const items = [];
  const keys = Object.keys(this._props);
  const length = keys.length;
  for (let num = 0; num < length; num = num + 1) {
    let tmp = keys[num];
    let tmp2 = this._props[tmp];
    let tmp3 = closure_1_6;
    let tmp4 = num;
    if (tmp2 instanceof closure_1_6.AnimatedEvent) {
      if (tmp2.__isNative) {
        let items1 = [, ];
        items1[0] = tmp;
        items1[1] = tmp2;
        let arr1 = items.push(items1);
      }
    }
  }
  return items;
}
