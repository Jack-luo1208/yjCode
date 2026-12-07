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
    obj.get = function get() {

  return closure_1;

};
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
    obj4.show = function show() {
  var arg0, arg1;

  const _default = closure_0.default;
  _default.show(arg0, arg1);

};
    obj4.showWithGravity = function showWithGravity() {
  var arg0, arg1, arg2;

  let showWithGravity;
  try {
    showWithGravity = closure_0.default.showWithGravity;
  } catch (e) {
    showWithGravity(arg0, arg1, arg2);
  }

};
    obj4.showWithGravityAndOffset = function showWithGravityAndOffset() {
  var arg0, arg1, arg2, arg3, arg4;

  let showWithGravityAndOffset;
  try {
    showWithGravityAndOffset = closure_0.default.showWithGravityAndOffset;
  } catch (e) {
    const result = showWithGravityAndOffset(arg0, arg1, arg2, arg3, arg4);
  }

};
    closure_1 = obj4;
  }
}
