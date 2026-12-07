module.exports = function f554(global, require, importDefault, importAll, module, exports, dependencyMap) {
  const _Object = Object;
  const obj = { enumerable: true, get() { /* body not rendered: F4583 */ } };
  _Object.defineProperty(exports, "UnavailabilityError", obj);
  const _module = require(538);
  const CodedError = require(298).CodedError;
  class UnavailabilityError extends CodedError {
    constructor(global, require) {
      tmp1 = new tmp("ERR_UNAVAILABLE", "The method or property " + global + "." + require + " is not available on " + "android" + ", are you sure you've linked all the native dependencies properly?", require);
      return tmp1;
    }
  }
  closure_1 = UnavailabilityError;
  closure_0 = UnavailabilityError;
}
