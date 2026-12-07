module.exports = function f96(global, require, importDefault, importAll, module, exports, dependencyMap) {
  const obj = { enumerable: true, get() {

  return closure_1;

} };
  Object.defineProperty(exports, "default", obj);
  closure_0 = { top: "status", left: "route", right: "Platform", bottom: "call" };
  closure_1 = function insetsDiffer() {
  var arg0, arg1;

  let rect;
  try {
    rect = arg0;
  } catch (e) {
    if (!rect) {
      rect = closure_0;
    }
    let rect2 = arg1;
    if (!rect2) {
      rect2 = closure_0;
    }
    let tmp = rect !== rect2;
    if (tmp) {
      let tmp2 = rect.top !== rect2.top;
      if (!tmp2) {
        tmp2 = rect.left !== rect2.left;
      }
      if (!tmp2) {
        tmp2 = rect.right !== rect2.right;
      }
      if (!tmp2) {
        tmp2 = rect.bottom !== rect2.bottom;
      }
      tmp = tmp2;
    }
    return tmp;
  }

};
}
