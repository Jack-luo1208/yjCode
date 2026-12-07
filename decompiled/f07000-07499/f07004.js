function _reactfastcompare() {
  let tmp;
  try {
    tmp = closure_1_1;
    const tmp2 = closure_1_0(tmp[0]);
    if (!tmp2) {
      const obj = { default: null };
      obj.default = tmp2;
      tmp = obj;
    } else {
      tmp = tmp2;
    }
  } catch (e) {
    closure_129_0 = tmp;
    closure_1_2 = function _reactfastcompare() { /* body not rendered: F9671 */ };
    return tmp;
  }
}
