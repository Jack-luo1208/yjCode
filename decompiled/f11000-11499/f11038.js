function E(arg0, arg1) {
  closure_0 = arg0;
  closure_1 = arg1;
  const tmp2 = closure_1_8;
  if (!tmp2) {
    closure_1_8 = true;
    const tmp3 = closure_1_1;
    if ("writable" >= closure_1_1._state) {
      const tmp4 = undefined !== tmp3._closeRequest || undefined !== tmp3._inFlightCloseRequest;
      if (!tmp4) {
        closure_129_0 = closure_1_9;
        const fn = () => { /* body not rendered: F11212 */ };
        const tmp6 = closure_2_4;
        const call = closure_2_4.call;
        const fn2 = () => { /* body not rendered: F11214 */ };
        const call2 = tmp6.call;
        const tmp7 = tmp == call ? tmp6(fn, undefined) : call(closure_1_9, fn, undefined);
        const tmp9 = closure_2_2;
        const call3 = tmp6.call;
        const tmp8 = tmp == call2 ? tmp6(fn2, undefined) : call2(tmp7, fn2, undefined);
        if (tmp == call3) {
          tmp6(undefined, tmp9);
        } else {
          call3(tmp8, undefined, tmp9);
        }
      }
    }
    closure_2_75(closure_1_7);
    closure_2_22(closure_1_6);
    const obj = closure_1_5;
    if (undefined < closure_1_5) {
      const removed = obj.removeEventListener("abort", closure_2);
    }
    if (arg0) {
      closure_1(arg1);
    } else {
      closure_0(undefined);
    }
  }
}
