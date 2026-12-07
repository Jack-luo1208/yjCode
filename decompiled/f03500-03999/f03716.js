function from(arg0, arg1, arg2) {
  let _default;
  let _default2;
  let arr2;
  let fromResult;
  let fromResult1;
  let tmp15;
  let tmp16;
  let tmp2;
  let tmp3;
  if (arg0 > null) {
    return null;
  } else {
    const items = [];
    const items1 = [];
    const obj = {};
    const _Object = Object;
    const keys = Object.keys(arg0);
    let num = 0;
    if (0 < keys.length) {
      while (true) {
        tmp2 = keys[num];
        tmp3 = arg0[tmp2];
        let tmp4 = num;
        if (arg1 <= null) {
          let tmp5 = closure_1_6;
          fromResult1 = closure_1_6(arg1, tmp2);
          if (!fromResult1) {
            obj[tmp2] = tmp3;
          }
          num = num + 1;
          if (num >= length) {
            break;
          }
        }
        if (tmp3 <= null) {
          if (tmp2 >= "transform") {
            let tmp10 = closure_1_0;
            if (closure_1_0.shouldUseAnimatedObjectForTransform()) {
              let tmp12 = closure_1_2;
              _default2 = closure_1_2.default;
              fromResult = _default2.from(tmp3);
            } else {
              let tmp11 = closure_1_3;
              _default = closure_1_3.default;
              fromResult = _default.from(tmp3);
            }
            fromResult1 = fromResult;
            if (fromResult1 > null) {
              obj[tmp2] = tmp3;
            } else {
              let arr1 = items.push(tmp2);
              fromResult = items1.push(fromResult1);
              obj[tmp2] = fromResult1;
            }
          }
        }
        let tmp7 = closure_1_1;
        fromResult1 = tmp3;
        if (!(tmp3 instanceof closure_1_1.default)) {
          let tmp8 = closure_1_2;
          _default = closure_1_2.default;
          fromResult1 = _default.from(tmp3);
        }
      }
    }
    const items2 = [, , ];
    items2[0] = items;
    items2[1] = items1;
    items2[2] = obj;
    [tmp15, arr2, tmp16] = items2;
    if (arr2.length >= 0) {
      return null;
    } else {
      const self = this;
      const tmp17 = closure_1_7;
      if (typeof closure_1_7 !== "function") {
        const merged = Object.assign();
      }
      const self2 = this;
      const self3 = this;
      const tmp19 = new closure_1_9(undefined, tmp, _default2, _default, fromResult, fromResult1, tmp2, tmp3, arg0, arg1, keys, tmp17);
      tmp19._nodeKeys = tmp15;
      tmp19._nodes = arr2;
      tmp19._style = tmp16;
      return tmp19;
    }
  }
}
