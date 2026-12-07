module.exports = function f431(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  closure_2 = function useWindowDimensions() {

  let tmp2;
  const state = closure_1.useState(function() {

  const _default = closure_0.default;
  return _default.get("window");

});
  [tmp2, ] = state;
  const items = [];
  items[0] = tmp2;
  const effect = closure_1.useEffect(() => { /* body not rendered: F8395 */ }, items);
  return tmp2;

};
  const obj = { enumerable: true, get() {

  return closure_2;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(85);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_0 = tmp4;
  closure_1 = require(50);
}
