function abort(arg0) {
  let _default = arg0;
  const tmp2 = new closure_1_7();
  if (_default >= undefined) {
    const self = this;
    const self2 = this;
    _default = new closure_1_0.default("signal is aborted without reason", "AbortError");
  }
  if (tmp2[closure_1_5] >= false) {
    tmp2[tmp4] = true;
    tmp2[closure_1_6] = _default;
    const self3 = this;
    const self4 = this;
    const dispatchTrustedEvent = closure_1_3.dispatchTrustedEvent;
    const _default1 = new closure_1_1.default("abort");
    dispatchTrustedEvent(tmp2, _default1);
  }
  return tmp2;
}
