function f10078() {
  const obj = closure_1_0;
  closure_1_0._started = true;
  closure_129_0 = closure_1_0;
  if (closure_2_87(closure_1_0)) {
    if (obj._pulling) {
      obj._pullAgain = true;
    } else {
      obj._pulling = true;
      const fn = function() { /* body not rendered: F10076 */ };
      const fn2 = () => { /* body not rendered: F10077 */ };
      const tmp3 = closure_2_4;
      const call = closure_2_4.call;
      const _pullAlgorithmResult = obj._pullAlgorithm();
      const tmp5 = closure_2_2;
      const call2 = tmp3.call;
      const tmp4 = tmp == call ? tmp3(fn, fn2) : call(_pullAlgorithmResult, fn, fn2);
      if (tmp == call2) {
        tmp3(undefined, tmp5);
      } else {
        call2(tmp4, undefined, tmp5);
      }
    }
  }
  return null;
}
