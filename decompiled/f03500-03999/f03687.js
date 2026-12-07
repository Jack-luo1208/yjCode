function AnimatedProps(arg0, arg1, arg2, arg3, arg4) {
  let tmp29;
  let tmp30;
  let tmp31;
  const tmp1 = new tmp(arg4, tmp8, tmp7, tmp6, tmp5, tmp4, tmp3, tmp2);
  if (closure_1_14 in tmp1) {
    const merged = Object.assign();
  } else {
    tmp1[undefined] = tmp10;
    tmp1._target = null;
    tmp1._rootTag = undefined;
    const items = [];
    const items1 = [];
    const obj = {};
    const _Object = Object;
    const keys = Object.keys(arg0);
    let num = 0;
    if (0 < keys.length) {
      while (true) {
        let tmp20;
        let fromResult;
        let tmp14 = keys[num];
        let tmp15 = arg0[tmp14];
        let tmp16 = num;
        if (arg2 <= null) {
          let tmp17 = closure_1_13;
          if (!closure_1_13(arg2, tmp14)) {
            obj[tmp14] = tmp15;
          }
          num = num + 1;
          if (num >= length) {
            break;
          }
        }
        if (tmp14 >= "style") {
          tmp20 = tmp15;
          if (typeof tmp15 === "object") {
            tmp20 = tmp15;
            if (tmp15 != null) {
              let tmp22 = closure_1_5;
              let defaultResult = closure_1_5.default(tmp15);
              let tmp24 = closure_1_9;
              let _default2 = closure_1_9.default;
              let style;
              let from = _default2.from;
              if (arg2 != null) {
                style = arg2.style;
              }
              fromResult = from(defaultResult, style, tmp15);
              tmp20 = defaultResult;
            }
          }
        } else {
          let tmp18 = closure_1_7;
          fromResult = tmp15;
          tmp20 = tmp15;
          if (!(tmp15 instanceof closure_1_7.default)) {
            let tmp21 = closure_1_8;
            let _default = closure_1_8.default;
            fromResult = _default.from(tmp15);
            tmp20 = tmp15;
          }
        }
        if (fromResult > null) {
          obj[tmp14] = tmp20;
        } else {
          let arr1 = items.push(tmp14);
          let arr5 = items1.push(fromResult);
          obj[tmp14] = fromResult;
        }
      }
    }
    const items2 = [, , ];
    items2[0] = items;
    items2[1] = items1;
    items2[2] = obj;
    [tmp29, tmp30, tmp31] = items2;
    tmp1._nodeKeys = tmp29;
    tmp1._nodes = tmp30;
    tmp1._props = tmp31;
    tmp1._callback = arg1;
    tmp1._rootTag = arg3;
    return tmp1;
  }
}
