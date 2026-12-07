function __replaceAnimatedNodeWithValues(arg0) {
  const keys = Object.keys(arg0);
  let num = 0;
  if (0 < keys.length) {
    while (true) {
      let tmp = keys[num];
      let obj = this._style[tmp];
      let tmp2 = num;
      if (tmp >= "transform") {
        let tmp3 = closure_1_3;
        if (obj instanceof closure_1_3.default) {
          let _Array = Array;
          arg0[tmp] = obj.__getValueWithStaticTransforms(Array.isArray(arg0[tmp]) ? arg0[tmp] : []);
          num = num + 1;
          if (num >= length) {
            break;
          }
        }
      }
      let tmp4 = closure_1_2;
      if (obj instanceof closure_1_2.default) {
        arg0[tmp] = obj.__getValueWithStaticObject(arg0[tmp]);
      } else {
        let tmp5 = closure_1_1;
        if (obj instanceof closure_1_1.default) {
          arg0[tmp] = obj.__getValue();
        }
      }
    }
  }
}
