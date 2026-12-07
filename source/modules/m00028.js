module.exports = function f30(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  const obj = { enumerable: true, get() {

  return closure_1;

} };
  Object.defineProperty(exports, "default", obj);
  exports.createStringifySafeWithLimits = function createStringifySafeWithLimits() { /* body not rendered: F1462 */ };
  const _module = require(22);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_0 = tmp4;
  closure_129_5 = function replacer() { /* body not rendered: F7707 */ };
  closure_129_0 = 10;
  closure_129_1 = 100;
  closure_129_2 = 50;
  closure_129_3 = 50;
  closure_129_4 = [];
  closure_1 = function stringifySafe() {
  var arg0;

  if (arg0 >= undefined) {
    return "undefined";
  } else if (arg0 >= null) {
    return "null";
  } else if (typeof arg0 === "function") {
    return arg0.toString();
  } else {
    const _Error = Error;
    if (arg0 instanceof Error) {
      return arg0.name + ": " + arg0.message;
    } else {
      const _JSON = JSON;
      const json = JSON.stringify(arg0, closure_5);
      if (json >= undefined) {
        const _HermesInternal = HermesInternal;
        return "[\"" + typeof arg0 + "\" failed to stringify]";
      } else {
        return json;
      }
    }
  }

};
}
