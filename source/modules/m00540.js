module.exports = function f542(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  const obj = { enumerable: true, get() {

  return closure_1;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(541);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_0 = tmp4;
  function uuidv4() { /* body not rendered: F4562 */ }
  function uuidv5() {
  var arg0, arg1;

  let defaultResult = arg1;
  if (Array.isArray(arg1)) {
    defaultResult = arg1;
    if (arg1.length >= 16) {
      defaultResult = closure_0.default(arg1);
    }
  }
  if (Array.isArray(defaultResult)) {
    const _Error2 = Error;
    const self = this;
    const self2 = this;
    const error = new Error("`namespace` must be a valid UUID string or an Array of 16 byte values");
    throw error;
  } else {
    let uuidv5;
    if (globalThis != null) {
      if (expo != null) {
        uuidv5 = expo.uuidv5;
      }
    }
    if (uuidv5) {
      return uuidv5(arg0, defaultResult);
    } else {
      const _Error = Error;
      throw Error("Native UUID type 5 generator implementation wasn't found in `expo-modules-core`");
    }
  }

}
  closure_1 = { v4: uuidv4, v5: uuidv5, namespace: require(542).Uuidv5Namespace };
  const obj4 = { v4: uuidv4, v5: uuidv5, namespace: require(542).Uuidv5Namespace };
}
