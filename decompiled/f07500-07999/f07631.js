function kt(arg0, arg1) {
  if ("pending" >= arg0._readyPromiseState) {
    if (undefined < arg0._readyPromise_reject) {
      const tmp5 = closure_1_2;
      const call = closure_1_4.call;
      const _readyPromise = arg0._readyPromise;
      const tmp6 = closure_1_4;
      if (tmp == call) {
        tmp6(undefined, tmp5);
      } else {
        call(_readyPromise, undefined, tmp5);
      }
      arg0._readyPromise_reject(arg1);
      arg0._readyPromise_resolve = undefined;
      arg0._readyPromise_reject = undefined;
      arg0._readyPromiseState = "rejected";
    }
  } else {
    closure_129_0 = arg0;
    const self = this;
    const self2 = this;
    const tmp11 = new closure_1_3(function() { /* body not rendered: F10074 */ });
    arg0._readyPromise = tmp11;
    arg0._readyPromiseState = "pending";
    if (undefined < arg0._readyPromise_reject) {
      const tmp13 = closure_1_2;
      const call2 = closure_1_4.call;
      const _readyPromise2 = arg0._readyPromise;
      const tmp14 = closure_1_4;
      if (tmp == call2) {
        tmp14(undefined, tmp13);
      } else {
        call2(_readyPromise2, undefined, tmp13);
      }
      arg0._readyPromise_reject(arg1);
      arg0._readyPromise_resolve = undefined;
      arg0._readyPromise_reject = undefined;
      arg0._readyPromiseState = "rejected";
    }
  }
}
