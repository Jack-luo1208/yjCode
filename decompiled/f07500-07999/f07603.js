function _e(arg0) {
  if (closure_1_1(arg0)) {
    let hasOwnPropertyResult;
    const _Object = Object;
    const call = hasOwnProperty.call;
    if (tmp == call) {
      hasOwnPropertyResult = hasOwnProperty("_asyncIteratorImpl");
    } else {
      hasOwnPropertyResult = call(arg0, "_asyncIteratorImpl");
    }
    if (hasOwnPropertyResult) {
      return arg0._asyncIteratorImpl instanceof closure_1_38;
    } else {
      return false;
    }
  } else {
    return false;
  }
}
