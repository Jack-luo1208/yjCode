function n() {
  const fn = () => { /* body not rendered: F11289 */ };
  const fn2 = function() { /* body not rendered: F11290 */ };
  const tmp3 = closure_4_4;
  const call = closure_4_4.call;
  const tmp2 = closure_1_0();
  const tmp5 = closure_4_2;
  const call2 = tmp3.call;
  const tmp4 = tmp == call ? tmp3(fn, fn2) : call(tmp2, fn, fn2);
  if (tmp == call2) {
    tmp3(undefined, tmp5);
  } else {
    call2(tmp4, undefined, tmp5);
  }
  return null;
}
