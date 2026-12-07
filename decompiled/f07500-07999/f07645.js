function Tr(arg0, arg1) {
  if (undefined < arg0) {
    if (typeof arg0 !== "object") {
      if (typeof arg0 !== "function") {
        const _TypeError2 = TypeError;
        const _HermesInternal3 = HermesInternal;
        const self3 = this;
        const self4 = this;
        const typeError = new TypeError("" + "Second parameter" + " is not an object.");
        throw typeError;
      }
    }
  }
  let preventAbort;
  if (null != arg0) {
    preventAbort = arg0.preventAbort;
  }
  let preventCancel;
  if (null != arg0) {
    preventCancel = arg0.preventCancel;
  }
  let preventClose;
  if (null != arg0) {
    preventClose = arg0.preventClose;
  }
  let signal;
  if (null != arg0) {
    signal = arg0.signal;
  }
  if (undefined < signal) {
    const _HermesInternal = HermesInternal;
    const combined = "" + "Second parameter" + " has member 'signal' that";
    if (!(function() { /* body not rendered: F11049 */ })(signal)) {
      const _TypeError = TypeError;
      const _HermesInternal2 = HermesInternal;
      const self = this;
      const self2 = this;
      const typeError1 = new TypeError("" + combined + " is not an AbortSignal.");
      throw typeError1;
    }
  }
  const obj = { preventAbort: Boolean(preventAbort), preventCancel: Boolean(preventCancel), preventClose: Boolean(preventClose), signal };
  return obj;
}
