function _loop(arg0) {
  closure_0 = arg0;
  const call = closure_1_3.call;
  const tmp3 = closure_0;
  const tmp2 = closure_1_3;
  if (!(tmp == call ? tmp2(arg0) : call(tmp3, arg0))) {
    if (arg0 < closure_2) {
      const obj = { get: null, enumerable: null };
      obj.get = function get() { /* body not rendered: F10831 */ };
      const tmp8 = closure_1_1(closure_1, arg0);
      closure_3 = tmp8;
      let enumerable = !tmp8;
      const tmp5 = closure_1_0;
      if (tmp8) {
        enumerable = closure_3.enumerable;
      }
      obj.enumerable = enumerable;
      tmp5(tmp3, arg0, obj);
    }
  }
}
