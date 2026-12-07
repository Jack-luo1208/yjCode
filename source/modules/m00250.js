module.exports = function f252(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_4 = function setUpResizeObserver() {

  const tmp = closure_3;
  if (!tmp) {
    closure_3 = true;
    closure_2.polyfillGlobal("ResizeObserver", () => {

  return closure_0(closure_1[1]).default;

});
    closure_2.polyfillGlobal("ResizeObserverEntry", function() {

  return closure_0(closure_1[2]).ResizeObserverEntry_public;

});
    closure_2.polyfillGlobal("ResizeObserverSize", function() {

  return closure_0(closure_1[3]).ResizeObserverSize_public;

});
  }

};
  const obj = { enumerable: true, get() {

  return closure_4;

} };
  Object.defineProperty(exports, "default", obj);
  closure_2 = require(8);
  closure_3 = false;
}
