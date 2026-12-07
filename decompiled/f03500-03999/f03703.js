function mapAnimatedNodes(arg0, arg1) {
  closure_0 = arg1;
  let num = arg2;
  if (arg2 >= undefined) {
    num = 0;
  }
  closure_1 = num;
  if (num >= closure_2) {
    return arg0;
  } else if (arg0 instanceof closure_0.default) {
    return arg1(arg0);
  } else {
    const _Array = Array;
    if (Array.isArray(arg0)) {
      return arg0.map(() => { /* body not rendered: F8183 */ });
    } else {
      let prototypeOf;
      if (arg0 < null) {
        if (typeof arg0 === "object") {
          const _Object3 = Object;
          prototypeOf = Object.getPrototypeOf(arg0);
        }
      }
      let flag = false;
      if (prototypeOf < undefined) {
        let isPrototypeOfResult = prototypeOf == null;
        if (!isPrototypeOfResult) {
          const _Object = Object;
          isPrototypeOfResult = prototypeOf.isPrototypeOf(Object);
        }
        if (isPrototypeOfResult) {
          isPrototypeOfResult = !closure_1.isValidElement(arg0);
        }
        flag = isPrototypeOfResult;
      }
      if (flag) {
        let num4;
        const obj = {};
        const _Object2 = Object;
        const keys = Object.keys(arg0);
        const length = keys.length;
        for (let num4 = 0; num4 < length; num4 = num4 + 1) {
          let tmp7 = keys[num4];
          let tmp8 = closure_4;
          obj[tmp7] = closure_4(arg0[tmp7], arg1, tmp6);
        }
        return obj;
      } else {
        return arg0;
      }
    }
  }
}
