module.exports = function f474(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp7;
  const obj = { enumerable: true, get() { /* body not rendered: F4341 */ } };
  Object.defineProperty(exports, "DEFAULT_INITIAL_NUM_TO_RENDER", obj);
  const obj1 = { enumerable: true, get() { /* body not rendered: F4342 */ } };
  Object.defineProperty(exports, "INITIAL_NUM_TO_RENDER", obj1);
  const obj6 = { enumerable: true, get() { /* body not rendered: F4343 */ } };
  Object.defineProperty(exports, "FALLBACK_ESTIMATED_HEIGHT", obj6);
  const obj7 = { enumerable: true, get() { /* body not rendered: F4344 */ } };
  Object.defineProperty(exports, "FALLBACK_ESTIMATED_WIDTH", obj7);
  const _module = require(85);
  if (!_module) {
    const obj8 = { default: null };
    obj8.default = _module;
    tmp7 = obj8;
  } else {
    tmp7 = _module;
  }
  closure_0 = 7;
  closure_1 = 7;
  const _default = tmp7.default;
  closure_2 = _default.get("window").height / 7;
  const _default2 = tmp7.default;
  closure_3 = _default2.get("window").width / 7;
}
