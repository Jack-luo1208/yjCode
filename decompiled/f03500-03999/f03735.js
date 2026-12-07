function __getNativeConfig() {
  let num;
  const self = this;
  const items = [];
  const _transforms = this._transforms;
  const length = _transforms.length;
  for (let num = 0; num < length; num = num + 1) {
    let tmp = _transforms[num];
    let tmp2 = tmp;
    let tmp3 = num;
    for (const key10011 in tmp) {
      let tmp7 = key10011;
      let obj4 = tmp[key10011];
      let tmp8 = closure_1_1;
      let push = items.push;
      if (obj4 instanceof closure_1_1.default) {
        let obj1 = { type: "animated", property: null, nodeTag: null };
        obj1.property = key10011;
        obj1.nodeTag = obj4.__getNativeTag();
        let arr1 = push(obj1);
        continue;
      } else {
        let obj = { type: "static", property: null, value: null };
        obj.property = key10011;
        let tmp4 = closure_1_0;
        let _default = closure_1_0.default;
        obj.value = _default.transformDataType(obj4);
        let arr3 = push(obj);
        continue;
      }
      continue;
    }
  }
  const obj5 = { type: "transform", transforms: items, debugID: self.__getDebugID() };
  return obj5;
}
