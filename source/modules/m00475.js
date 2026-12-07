module.exports = function f477(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  let tmp6;
  closure_2 = function getScrollParent() {
  var arg0;

  try {
  } catch (e) {
    let tmp = arg0;
    if (arg0 <= null) {
      while (!closure_1.default(tmp)) {
        let parentElement = tmp.parentElement;
        let tmp6 = closure_0;
        if (!(parentElement instanceof closure_0.default)) {
          if (parentElement <= null) {
            let _console = console;
            let errorResult = console.error("Expected `element.parentElement` to be `?ReactNativeElement`, got: %s", parentElement);
          }
        }
        let tmp8 = null;
        if (parentElement instanceof tmp6.default) {
          tmp8 = parentElement;
        }
        tmp = tmp8;
      }
      return tmp;
    }
    return null;
  }

};
  const obj = { enumerable: true, get() {

  return closure_2;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(123);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_0 = tmp4;
  const _module1 = require(476);
  if (!_module1) {
    const obj4 = { default: null };
    obj4.default = _module1;
    tmp6 = obj4;
  } else {
    tmp6 = _module1;
  }
  closure_1 = tmp6;
}
