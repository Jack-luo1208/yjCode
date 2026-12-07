function at(arg0) {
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
      hasOwnPropertyResult = hasOwnProperty("_readIntoRequests");
    } else {
      hasOwnPropertyResult = call(arg0, "_readIntoRequests");
    }
    tmp3 = hasOwnPropertyResult;
  }
  if (tmp3) {
    tmp3 = arg0 instanceof closure_1_60;
  }
  return tmp3;
}
