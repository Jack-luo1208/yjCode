function gt(arg0) {
  let tmp2 = typeof arg0 === "object";
  if (typeof arg0 === "object") {
    tmp2 = null !== arg0;
  }
  if (!tmp2) {
    tmp2 = typeof arg0 === "function";
  }
  let tmp3 = tmp2;
  if (tmp3) {
    let hasOwnPropertyResult;
    const _Object = Object;
    const call = hasOwnProperty.call;
    if (tmp == call) {
      hasOwnPropertyResult = hasOwnProperty("_writableStreamController");
    } else {
      hasOwnPropertyResult = call(arg0, "_writableStreamController");
    }
    tmp3 = hasOwnPropertyResult;
  }
  if (tmp3) {
    tmp3 = arg0 instanceof closure_1_65;
  }
  return tmp3;
}
