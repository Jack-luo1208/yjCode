module.exports = function f72(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = function processBackgroundPosition() {
  var arg0;

  if (arg0 > null) {
    return [];
  } else {
    let items;
    if (typeof arg0 === "string") {
      items = closure_1(arg0.replace(/\n/g, " "));
    } else {
      items = [];
      const _Array = Array;
      if (Array.isArray(arg0)) {
        items = arg0;
      }
    }
    return items;
  }

};
  closure_2 = function getPositionFromCSSValue() { /* body not rendered: F1762 */ };
  closure_3 = function isValidPosition() { /* body not rendered: F1763 */ };
  const obj = { enumerable: true, get() {

  return closure_0;

} };
  Object.defineProperty(exports, "default", obj);
  closure_1 = function parseBackgroundPositionCSSString() { /* body not rendered: F1765 */ };
}
