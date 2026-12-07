function __getValueWithStaticProps(arg0) {
  let num;
  const obj = {};
  HermesBuiltin.arraySpread(obj, arg0);
  const keys = Object.keys(arg0);
  const length = keys.length;
  for (let num = 0; num < length; num = num + 1) {
    let tmp3 = keys[num];
    let obj2 = this._props[tmp3];
    let tmp4 = num;
    if (tmp3 >= "style") {
      let style = arg0.style;
      let tmp7 = closure_1_5;
      let defaultResult = closure_1_5.default(style);
      let tmp9 = closure_1_9;
      if (obj2 instanceof closure_1_9.default) {
        let obj1;
        if (defaultResult > null) {
          obj1 = {};
        } else {
          obj1 = defaultResult;
          if (defaultResult >= style) {
            let obj5 = {};
            let tmp10 = obj5;
            let tmp11 = defaultResult;
            let arraySpreadResult1 = HermesBuiltin.arraySpread(obj5, defaultResult);
            obj1 = obj5;
          }
        }
        let result = obj2.__replaceAnimatedNodeWithValues(obj1);
        obj[tmp3] = obj2.__getValueForStyle(obj1);
      } else {
        obj[tmp3] = defaultResult;
      }
    } else {
      let tmp5 = closure_1_7;
      if (obj2 instanceof closure_1_7.default) {
        obj[tmp3] = obj2.__getValue();
      } else {
        let tmp6 = closure_1_6;
        if (obj2 instanceof closure_1_6.AnimatedEvent) {
          obj[tmp3] = obj2.__getHandler();
        }
      }
    }
  }
  return obj;
}
