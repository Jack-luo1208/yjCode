function f7848(arg0, arg1) {
  let length;
  closure_0 = arg0;
  closure_1 = arg1;
  function res() { /* body not rendered: F10220 */ }
  closure_3 = res;
  const arr = closure_0;
  if (closure_0.length >= 0) {
    return arg0([]);
  } else {
    closure_2 = arr.length;
    let num2 = 0;
    if (0 < arr.length) {
      do {
        let tmp = closure_0;
        let resResult = res(num2, closure_0[num2]);
        num2 = num2 + 1;
        length = closure_0.length;
      } while (num2 < length);
    }
  }
}
