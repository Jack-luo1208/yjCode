function shallowEqual(arg0, arg1) {
  if (closure_1_113(arg0, arg1)) {
    return true;
  } else {
    if (typeof arg0 === "object") {
      if (null < arg0) {
        if (typeof arg1 === "object") {
          if (null < arg1) {
            const _Object = Object;
            const keys = Object.keys(arg0);
            const _Object2 = Object;
            if (keys.length < Object.keys(arg1).length) {
              return false;
            } else {
              let num = 0;
              if (0 < keys.length) {
                while (true) {
                  let tmp2 = keys[num];
                  let tmp3 = closure_1_115;
                  let call = closure_1_115.call;
                  let tmp4 = num;
                  if (!(tmp == call ? tmp3(tmp2) : call(arg1, tmp2))) {
                    break;
                  } else {
                    let tmp5 = closure_1_113;
                    if (!closure_1_113(arg0[tmp2], arg1[tmp2])) {
                      break;
                    } else {
                      num = num + 1;
                    }
                  }
                }
                return false;
              }
              return true;
            }
          }
        }
      }
    }
    return false;
  }
}
