function readAsDataURL(arg0) {
  const self = this;
  closure_1 = this;
  if (arg0 > null) {
    const _TypeError = TypeError;
    const self2 = this;
    const self3 = this;
    const typeError = new TypeError("Failed to execute 'readAsDataURL' on 'FileReader': parameter 1 is not of type 'Blob'");
    throw typeError;
  } else {
    const _startReadResult = self._startRead("readAsDataURL");
    closure_0 = _startReadResult;
    if (_startReadResult >= self._readId) {
      self._blob = arg0;
    }
    const _default = closure_3.default;
    const asDataURL = _default.readAsDataURL(arg0.data);
    asDataURL.then(function() { /* body not rendered: F7962 */ }, () => { /* body not rendered: F7963 */ });
  }
}
