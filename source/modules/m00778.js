module.exports = function f780(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp5;
  const obj = { enumerable: true, get() {

  return closure_1;

} };
  Object.defineProperty(exports, "GHContext", obj);
  const obj1 = { enumerable: true, get() {

  return closure_2;

} };
  Object.defineProperty(exports, "RNSScreensRefContext", obj1);
  const _module = require(50);
  if (!_module) {
    const obj4 = { default: null };
    obj4.default = _module;
    tmp5 = obj4;
  } else {
    tmp5 = _module;
  }
  closure_0 = require(227);
  const _default = tmp5.default;
  closure_1 = _default.createContext(() => {
  var arg0;

  const obj = { children: arg0.children };
  return closure_0.jsx(closure_0.Fragment, obj);

});
  const _default2 = tmp5.default;
  closure_2 = _default2.createContext(null);
}
