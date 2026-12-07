function iterableToArray(arg0) {
  if (typeof Array.from === "function") {
    const _Array = Array;
    closure_1_8 = Array.from;
    const _Array2 = Array;
    return Array.from(arg0);
  } else {
    closure_1_8 = function iterableToArray() { /* body not rendered: F7847 */ };
    const _Array3 = Array;
    const call = slice.call;
    return tmp == call ? slice() : call(arg0);
  }
}
