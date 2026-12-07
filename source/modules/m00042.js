module.exports = function f44(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = global;
  closure_1 = require;
  closure_2 = dependencyMap;
  closure_4 = function convertHermesStack() { /* body not rendered: F1582 */ };
  closure_5 = function parseErrorStack() {
  var arg0;

  if (arg0 > null) {
    return [];
  } else {
    const _Array = Array;
    let tmp4 = arg0;
    const obj = closure_1(closure_2[1]);
    if (!Array.isArray(arg0)) {
      let mapped;
      if (closure_0.HermesInternal) {
        mapped = closure_4(closure_3(arg0));
      } else {
        const parsed = obj.parse(arg0);
        mapped = parsed.map(function() { /* body not rendered: F7715 */ });
      }
      tmp4 = mapped;
    }
    return tmp4;
  }

};
  const obj = { enumerable: true, get() {

  return closure_5;

} };
  Object.defineProperty(exports, "default", obj);
  closure_3 = require(43).default;
}
