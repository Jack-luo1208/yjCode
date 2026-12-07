function sr(arg0) {
  closure_0 = arg0;
  if (closure_87(arg0)) {
    if (arg0._pulling) {
      arg0._pullAgain = true;
    } else {
      arg0._pulling = true;
      const fn = function() { /* body not rendered: F10076 */ };
      const fn2 = () => { /* body not rendered: F10077 */ };
      const tmp3 = closure_4;
      const call = closure_4.call;
      const _pullAlgorithmResult = arg0._pullAlgorithm();
      const tmp5 = closure_2;
      const call2 = tmp3.call;
      const tmp4 = tmp == call ? tmp3(fn, fn2) : call(_pullAlgorithmResult, fn, fn2);
      if (tmp == call2) {
        tmp3(undefined, tmp5);
      } else {
        call2(tmp4, undefined, tmp5);
      }
    }
  }
}
