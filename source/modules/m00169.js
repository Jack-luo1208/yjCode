module.exports = function f171(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = global;
  closure_1 = require;
  closure_2 = dependencyMap;
  const hasNativeConstructor = require(170).hasNativeConstructor;
  const polyfillGlobal = require(8).polyfillGlobal;
  while (true) {
    if (hasNativeConstructor(function() { /* body not rendered: F2588 */ }, "GeneratorFunction")) {
      break;
    } else {
      let str = "regeneratorRuntime";
      let polyfillGlobalResult = polyfillGlobal("regeneratorRuntime", function() {

  delete closure_0["regeneratorRuntime"];
  return closure_1(closure_2[2]);

});
      break;
    }
  }
}
