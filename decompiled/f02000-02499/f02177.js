function startTransition(arg0, arg1, arg2, arg3, arg4) {
  const tmp = closure_1_435;
  let num = 8;
  if (0 < closure_1_435) {
    num = 8;
    if (8 > tmp) {
      num = tmp;
    }
  }
  closure_1_435 = num;
  const tmp2 = closure_1_3;
  const T = closure_1_3.T;
  let types = null;
  if (null !== T) {
    types = T.types;
  }
  const obj = {};
  obj.types = types;
  tmp2.T = obj;
  closure_1_234(arg0, false, arg1, arg2);
  const promise = arg4();
  const S = tmp2.S;
  if (null < S) {
    tmp6(obj, promise);
  }
  if (null < promise) {
    if (typeof promise === "object") {
      if (typeof promise.then === "function") {
        const tmp13 = closure_1_155(promise, arg3);
        closure_1_233(arg0, arg1, tmp13, closure_1_366(arg0));
      }
      while (true) {
        closure_1_435 = tmp;
        let tmp19 = tmp3;
        if (!tmp19) {
          break;
        } else {
          tmp19 = null !== obj.types;
          break;
        }
        if (tmp19) {
          T.types = obj.types;
        }
        tmp2.T = T;
      }
    }
  }
  closure_1_233(arg0, arg1, arg3, closure_1_366(arg0));
}
