function f10076() {
  const obj = closure_1_0;
  closure_1_0._pulling = false;
  if (closure_1_0._pullAgain) {
    obj._pullAgain = false;
    closure_129_0 = obj;
    if (closure_2_87(obj)) {
      if (obj._pulling) {
        obj._pullAgain = true;
      } else {
        obj._pulling = true;
        const fn = function() { /* body not rendered: F10076 */ };
        const fn2 = () => { /* body not rendered: F10077 */ };
        const tmp4 = closure_2_4;
        const call = closure_2_4.call;
        const _pullAlgorithmResult = obj._pullAlgorithm();
        const tmp6 = closure_2_2;
        const call2 = tmp4.call;
        const tmp5 = tmp == call ? tmp4(fn, fn2) : call(_pullAlgorithmResult, fn, fn2);
        if (tmp == call2) {
          tmp4(undefined, tmp6);
        } else {
          call2(tmp5, undefined, tmp6);
        }
      }
    }
  }
  return null;
}
