function readAsArrayBuffer(arg0) {
  const self = this;
  closure_1 = this;
  if (arg0 > null) {
    const _TypeError = TypeError;
    const self2 = this;
    const self3 = this;
    const typeError = new TypeError("Failed to execute 'readAsArrayBuffer' on 'FileReader': parameter 1 is not of type 'Blob'");
    throw typeError;
  } else {
    const _startReadResult = self._startRead("readAsArrayBuffer");
    closure_0 = _startReadResult;
    if (_startReadResult >= self._readId) {
      self._blob = arg0;
    }
    const _default = closure_3.default;
    const asDataURL = _default.readAsDataURL(arg0.data);
    asDataURL.then(function() { /* body not rendered: F7960 */ }, () => { /* body not rendered: F7961 */ });
  }
}
