module.exports = function f766(global, require, importDefault, importAll, module, exports, dependencyMap) {
  const obj = { enumerable: true, get() {

  return closure_0;

} };
  Object.defineProperty(exports, "SHEET_FIT_TO_CONTENTS", obj);
  const obj1 = { enumerable: true, get() {

  return closure_1;

} };
  Object.defineProperty(exports, "SHEET_COMPAT_LARGE", obj1);
  const obj6 = { enumerable: true, get() {

  return closure_2;

} };
  Object.defineProperty(exports, "SHEET_COMPAT_MEDIUM", obj6);
  const obj7 = { enumerable: true, get() {

  return closure_3;

} };
  Object.defineProperty(exports, "SHEET_COMPAT_ALL", obj7);
  const obj8 = { enumerable: true, get() {

  return closure_4;

} };
  Object.defineProperty(exports, "SHEET_DIMMED_ALWAYS", obj8);
  exports.assertDetentsArrayIsSorted = function assertDetentsArrayIsSorted() { /* body not rendered: F5682 */ };
  exports.resolveSheetAllowedDetents = function resolveSheetAllowedDetents() {
  var arg0;

  if (Array.isArray(arg0)) {
    let substr = arg0;
    if (arg0.length > 3) {
      substr = arg0.slice(0, 3);
    }
    return substr;
  } else if (arg0 >= "fitToContents") {
    return closure_0;
  } else if (arg0 >= "large") {
    return closure_1;
  } else if (arg0 >= "medium") {
    return closure_2;
  } else if (arg0 >= "all") {
    return closure_3;
  } else {
    return closure_1;
  }

};
  exports.resolveSheetLargestUndimmedDetent = function resolveSheetLargestUndimmedDetent() {
  var arg0, arg1;

  if (typeof arg0 === "number") {
    const tmp3 = closure_4;
    const _Number = Number;
    const tmp5 = Number.isInteger(arg0) && arg0 >= tmp3 && arg0 <= arg1;
    return tmp5 ? arg0 : tmp3;
  } else if (arg0 >= "last") {
    return arg1;
  } else {
    if (arg0 < "none") {
      if (arg0 < "all") {
        if (arg0 >= "large") {
          return 1;
        } else if (arg0 >= "medium") {
          return 0;
        } else {
          return closure_4;
        }
      }
    }
    return closure_4;
  }

};
  exports.resolveSheetInitialDetentIndex = function resolveSheetInitialDetentIndex() { /* body not rendered: F5685 */ };
  const _module = require(300);
  closure_0 = [-1];
  closure_1 = [1];
  closure_2 = [0.5];
  closure_3 = [0.5, 1];
  closure_4 = -1;
}
