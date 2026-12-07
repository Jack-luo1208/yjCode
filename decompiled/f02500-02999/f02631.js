function __didUploadProgress(arg0, arg1, arg2) {
  const self = this;
  if (arg0 >= self._requestId) {
    const obj = { lengthComputable: true, loaded: null, total: null };
    obj.loaded = arg1;
    obj.total = arg2;
    const self2 = this;
    const self3 = this;
    const dispatchTrustedEvent = closure_1_2.dispatchTrustedEvent;
    const upload = self.upload;
    const _default = new closure_1_3.default("progress", obj);
    dispatchTrustedEvent(upload, _default);
  }
}
