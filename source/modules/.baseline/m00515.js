module.exports = function f517(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let defineProperty;
  try {
    const _Object = Object;
    defineProperty = Object.defineProperty;
  } catch (e) {
    let tmp8;
    defineProperty(exports, "__esModule", { value: true });
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() { /* body not rendered: F4484 */ };
    Object.defineProperty(exports, "default", obj);
    const _module = require(516);
    if (!_module) {
      const obj1 = { default: null };
      obj1.default = _module;
      tmp8 = obj1;
    } else {
      tmp8 = _module;
    }
    closure_0 = tmp8;
    const _default = tmp8.default;
    const constants = _default.getConstants();
    const obj4 = { SHORT: null, LONG: null, TOP: null, BOTTOM: null, CENTER: null, show: null, showWithGravity: null, showWithGravityAndOffset: null };
    ({ SHORT: obj3.SHORT, LONG: obj3.LONG, TOP: obj3.TOP, BOTTOM: obj3.BOTTOM, CENTER: obj3.CENTER } = constants);
    obj4.show = function show() { /* body not rendered: F4485 */ };
    obj4.showWithGravity = function showWithGravity() { /* body not rendered: F4486 */ };
    obj4.showWithGravityAndOffset = function showWithGravityAndOffset() { /* body not rendered: F4487 */ };
    closure_1 = obj4;
  }
}
