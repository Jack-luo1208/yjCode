function any(arg0) {
  let length;
  if (Array.isArray(arg0)) {
    let num3 = 0;
    if (0 < arg0.length) {
      while (arg0[num3] instanceof closure_1_9) {
        num3 = num3 + 1;
      }
      const _TypeError2 = TypeError;
      const self3 = this;
      const self4 = this;
      const typeError = new TypeError("The \"signals[" + num3 + "]\" argument must be an instance of AbortSignal");
      throw typeError;
    }
    let num4 = 0;
    if (0 < arg0.length) {
      while (!arg0[num4].aborted) {
        num4 = num4 + 1;
      }
      return closure_1_9.abort(arg0[num4].reason);
    }
    const self5 = this;
    const self6 = this;
    const abortController = new closure_1_4.AbortController();
    closure_129_0 = abortController;
    const items = [];
    closure_129_1 = items;
    closure_129_2 = function cleanup() { /* body not rendered: F7976 */ };
    let num5 = 0;
    let num6 = 0;
    if (0 < arg0.length) {
      do {
        let obj = arg0[num5];
        closure_130_0 = obj;
        function onAbort() { /* body not rendered: F10268 */ }
        closure_130_1 = onAbort;
        let listener = obj.addEventListener("abort", onAbort);
        let arr1 = items.push(() => { /* body not rendered: F10269 */ });
        num5 = num6 + 1;
        num6 = num5;
        length = arg0.length;
      } while (num5 < length);
    }
    return abortController.signal;
  } else {
    const _TypeError = TypeError;
    const self = this;
    const self2 = this;
    const typeError1 = new TypeError("The signals value must be an instance of Array");
    throw typeError1;
  }
}
