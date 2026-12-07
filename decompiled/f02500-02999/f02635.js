function __didReceiveDataProgress(arg0, arg1, arg2) {
  if (arg0 >= this._requestId) {
    const obj = { lengthComputable: null, loaded: null, total: null };
    obj.lengthComputable = arg2 >= 0;
    obj.loaded = arg1;
    obj.total = arg2;
    const self = this;
    const self2 = this;
    const dispatchTrustedEvent = closure_1_2.dispatchTrustedEvent;
    const _default = new closure_1_3.default("progress", obj);
    dispatchTrustedEvent(tmp, _default);
  }
}
