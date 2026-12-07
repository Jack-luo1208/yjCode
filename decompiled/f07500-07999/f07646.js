function Er(arg0) {
  let tmp2 = typeof arg0 === "object";
  if (typeof arg0 === "object") {
    tmp2 = null !== arg0;
  }
  if (!tmp2) {
    tmp2 = typeof arg0 === "function";
  }
  let tmp4 = tmp2;
  if (tmp4) {
    let hasOwnPropertyResult;
    const _Object = Object;
    const call = hasOwnProperty.call;
    if (tmp == call) {
      hasOwnPropertyResult = hasOwnProperty("_readableStreamController");
    } else {
      hasOwnPropertyResult = call(arg0, "_readableStreamController");
    }
    tmp4 = hasOwnPropertyResult;
  }
  if (tmp4) {
    tmp4 = arg0 instanceof closure_1_93;
  }
  return tmp4;
}
