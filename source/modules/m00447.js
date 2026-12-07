module.exports = function f449(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let useAndroidRippleForView;
  try {
    useAndroidRippleForView = function useAndroidRippleForView() {
  var arg0, arg1;

  let obj = arg0;
  closure_0 = arg1;
  if (arg0 > null) {
    obj = {};
  }
  const color = obj.color;
  closure_1 = color;
  const borderless = obj.borderless;
  closure_2 = borderless;
  const radius = obj.radius;
  closure_3 = radius;
  const foreground = obj.foreground;
  closure_4 = foreground;
  const alpha = obj.alpha;
  closure_5 = alpha;
  const items = [, , , , , ];
  items[0] = alpha;
  items[1] = borderless;
  items[2] = color;
  items[3] = foreground;
  items[4] = radius;
  items[5] = arg1;
  return closure_2.useMemo(() => { /* body not rendered: F8424 */ }, items);

};
    closure_3 = useAndroidRippleForView;
    useAndroidRippleForView = globalThis;
  } catch (e) {
    let tmp7;
    const _Object = useAndroidRippleForView.Object;
    const _Object2 = useAndroidRippleForView.Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() {

  return closure_3;

};
    _Object2.defineProperty(exports, "default", obj);
    const _module = require(62);
    if (!_module) {
      const obj1 = { default: null };
      obj1.default = _module;
      tmp7 = obj1;
    } else {
      tmp7 = _module;
    }
    closure_0 = tmp7;
    const _module1 = require(47);
    const _module2 = require(225);
    closure_1 = require(124);
    closure_2 = require(50);
  }
}
