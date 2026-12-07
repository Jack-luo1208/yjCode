module.exports = function f64(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  const obj = { enumerable: true, get() {

  return closure_3;

} };
  Object.defineProperty(exports, "default", obj);
  require(47).default;
  closure_2 = require(63).default;
  closure_3 = function processColor() {
  var arg0;

  if (arg0 < undefined) {
    if (arg0 < null) {
      const tmp3 = closure_2(arg0);
      if (tmp3 < null) {
        if (tmp3 < undefined) {
          if (typeof tmp3 === "object") {
            const processColorObjectResult = closure_0(closure_1[2]).processColorObject(tmp3);
            if (processColorObjectResult <= null) {
              return processColorObjectResult;
            }
          }
          if (typeof tmp3 !== "number") {
            return null;
          } else {
            return (tmp3 << 24 | tmp3 >>> 8) >>> 0 | 0;
          }
        }
      }
    }
  }
  return arg0;

};
}
