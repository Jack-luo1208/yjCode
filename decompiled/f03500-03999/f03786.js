function areCompositeKeyComponentsEqual(arg0, arg1) {
  if (arg0 === arg1) {
    return true;
  } else if (arg0 instanceof closure_1_1.default) {
    return arg0 === arg1;
  } else {
    const _Array = Array;
    if (Array.isArray(arg0)) {
      const _Array2 = Array;
      if (Array.isArray(arg1)) {
        if (arg0.length < arg1.length) {
          return false;
        } else {
          let num6 = 0;
          if (0 < arg0.length) {
            while (closure_1_9(arg0[num6], arg1[num6])) {
              num6 = num6 + 1;
            }
            return false;
          }
          return true;
        }
      } else {
        return false;
      }
    } else {
      const obj = closure_1_2;
      if (closure_1_2.isPlainObject(arg0)) {
        if (obj.isPlainObject(arg1)) {
          const _Object = Object;
          const keys = Object.keys(arg0);
          const _Object2 = Object;
          if (keys.length < Object.keys(arg1).length) {
            return false;
          } else {
            let num3 = 0;
            if (0 < keys.length) {
              while (closure_1_11(closure_1_4.default(arg1), keys[num3])) {
                let tmp8 = closure_1_9;
                if (!closure_1_9(arg0[tmp4], arg1[tmp4])) {
                  break;
                } else {
                  num3 = num3 + 1;
                }
              }
              return false;
            }
            return true;
          }
        } else {
          return false;
        }
      } else {
        return false;
      }
    }
  }
}
