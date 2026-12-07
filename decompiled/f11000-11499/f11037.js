function q(arg0, arg1, arg2) {
  closure_0 = arg0;
  closure_1 = arg1;
  closure_2 = arg2;
  const tmp2 = closure_1_8;
  if (!tmp2) {
    closure_1_8 = true;
    const tmp3 = closure_1_1;
    if ("writable" >= closure_1_1._state) {
      const tmp4 = undefined !== tmp3._closeRequest || undefined !== tmp3._inFlightCloseRequest;
      if (!tmp4) {
        closure_129_0 = closure_1_9;
        const fn = () => { /* body not rendered: F11212 */ };
        const call = closure_2_4.call;
        const fn2 = function n() { /* body not rendered: F11213 */ };
        const call2 = closure_2_4.call;
        const tmp7 = tmp == call ? closure_2_4(fn, undefined) : call(closure_1_9, fn, undefined);
        const tmp10 = closure_2_2;
        const call3 = closure_2_4.call;
        const tmp11 = closure_2_4;
        const tmp9 = tmp == call2 ? closure_2_4(fn2, undefined) : call2(tmp7, fn2, undefined);
        if (tmp == call3) {
          tmp11(undefined, tmp10);
        } else {
          call3(tmp9, undefined, tmp10);
        }
      }
    }
    const fn3 = () => { /* body not rendered: F11289 */ };
    const fn4 = function() { /* body not rendered: F11290 */ };
    const call4 = closure_2_4.call;
    const tmp14 = arg0();
    const tmp17 = closure_2_2;
    const call5 = closure_2_4.call;
    const tmp16 = tmp == call4 ? closure_2_4(fn3, fn4) : call4(tmp14, fn3, fn4);
    const tmp18 = closure_2_4;
    if (tmp == call5) {
      tmp18(undefined, tmp17);
    } else {
      call5(tmp16, undefined, tmp17);
    }
  }
}
