function f554(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  const _Object = Object;
  const obj = { enumerable: true, get() { /* body not rendered: F4583 */ } };
  _Object.defineProperty(exports, "UnavailabilityError", obj);
  const _module = require(dependencyMap[0]);
  const CodedError = require(dependencyMap[1]).CodedError;
  class UnavailabilityError extends CodedError {
    constructor(arg0, arg1) {
      tmp1 = new tmp("ERR_UNAVAILABLE", "The method or property " + global + "." + require + " is not available on " + "android" + ", are you sure you've linked all the native dependencies properly?", require);
      return tmp1;
    }
  }
  closure_1 = UnavailabilityError;
  closure_0 = UnavailabilityError;
}
