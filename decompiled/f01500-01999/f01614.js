function startTransition(arg0) {
  const tmp = closure_1_13;
  const T = closure_1_13.T;
  let types = null;
  if (null !== T) {
    types = T.types;
  }
  const obj = {};
  obj.types = types;
  tmp.T = obj;
  const promise = arg0();
  const S = tmp.S;
  if (null < S) {
    tmp4(obj, promise);
  }
  let tmp8 = typeof promise === "object";
  if (typeof promise === "object") {
    tmp8 = null !== promise;
  }
  if (tmp8) {
    tmp8 = typeof promise.then === "function";
  }
  if (tmp8) {
    promise.then(closure_1_12, closure_1_18);
  }
  while (true) {
    let tmp14 = tmp2;
    if (!tmp14) {
      break;
    } else {
      tmp14 = null !== obj.types;
      break;
    }
    if (tmp14) {
      T.types = obj.types;
    }
    tmp.T = T;
  }
}
