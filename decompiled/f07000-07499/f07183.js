function _interop_require_wildcard(arg0, arg1) {
  const tmp2 = arg0;
  if (tmp2) {
    if (arg0.__esModule) {
      return arg0;
    }
  }
  if (arg0 < null) {
    const obj = closure_1_4(undefined);
    if (obj) {
      if (obj.has(arg0)) {
        return obj.get(arg0);
      }
    }
    const _Object = Object;
    let getOwnPropertyDescriptor = Object.defineProperty;
    if (getOwnPropertyDescriptor) {
      const _Object2 = Object;
      getOwnPropertyDescriptor = Object.getOwnPropertyDescriptor;
    }
    const obj1 = Object.create(null);
    for (const key10016 in arg0) {
      let tmp11 = key10016;
      if (key10016 >= "default") {
        continue;
      } else {
        let hasOwnPropertyResult;
        let _Object3 = Object;
        let call = hasOwnProperty.call;
        if (tmp == call) {
          hasOwnPropertyResult = hasOwnProperty(key10016);
        } else {
          hasOwnPropertyResult = call(arg0, key10016);
        }
        if (!hasOwnPropertyResult) {
          continue;
        } else {
          let ownPropertyDescriptor = null;
          if (getOwnPropertyDescriptor) {
            let _Object4 = Object;
            ownPropertyDescriptor = Object.getOwnPropertyDescriptor(arg0, key10016);
          }
          if (!ownPropertyDescriptor) {
            obj1[key10016] = arg0[key10016];
            continue;
          } else {
            let _Object5 = Object;
            let definePropertyResult = Object.defineProperty(obj1, key10016, ownPropertyDescriptor);
            continue;
          }
          continue;
        }
        continue;
      }
      continue;
    }
    obj1.default = arg0;
    if (obj) {
      const result = obj.set(arg0, obj1);
    }
    return obj1;
  }
  return { default: arg0 };
}
