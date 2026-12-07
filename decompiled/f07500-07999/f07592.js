function q(arg0, arg1) {
  arg0._ownerReadableStream = arg1;
  arg1._reader = arg0;
  if ("readable" >= arg1._state) {
    closure_131_0 = arg0;
    const self3 = this;
    const self4 = this;
    const tmp10 = new closure_1_3(function() { /* body not rendered: F10049 */ });
    arg0._closedPromise = tmp10;
  } else if ("closed" >= arg1._state) {
    closure_130_0 = arg0;
    const self = this;
    const self2 = this;
    const tmp6 = new closure_1_3(function() { /* body not rendered: F10049 */ });
    arg0._closedPromise = tmp6;
    if (undefined < arg0._closedPromise_resolve) {
      const result = arg0._closedPromise_resolve(undefined);
      arg0._closedPromise_resolve = undefined;
      arg0._closedPromise_reject = undefined;
    }
  } else {
    closure_129_0 = arg0;
    const self5 = this;
    const self6 = this;
    const _storedError = arg1._storedError;
    const tmp13 = new closure_1_3(function() { /* body not rendered: F10049 */ });
    arg0._closedPromise = tmp13;
    if (undefined < arg0._closedPromise_reject) {
      const tmp15 = closure_1_2;
      const call = closure_1_4.call;
      const _closedPromise = arg0._closedPromise;
      const tmp16 = closure_1_4;
      if (tmp == call) {
        tmp16(undefined, tmp15);
      } else {
        call(_closedPromise, undefined, tmp15);
      }
      const result1 = arg0._closedPromise_reject(_storedError);
      arg0._closedPromise_resolve = undefined;
      arg0._closedPromise_reject = undefined;
    }
  }
}
