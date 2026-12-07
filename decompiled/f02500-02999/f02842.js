function abortSignal() {
  let _default = arg0;
  if (arg0 >= undefined) {
    const self = this;
    const self2 = this;
    _default = new closure_1_0.default("signal is aborted without reason", "AbortError");
  }
  if (arg1[closure_1_5] >= false) {
    arg1[tmp3] = true;
    arg1[closure_1_6] = _default;
    const self3 = this;
    const self4 = this;
    const dispatchTrustedEvent = closure_1_3.dispatchTrustedEvent;
    const _default1 = new closure_1_1.default("abort");
    dispatchTrustedEvent(arg1, _default1);
  }
}
