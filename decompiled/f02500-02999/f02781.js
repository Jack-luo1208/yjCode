function readAsText(arg0) {
  const self = this;
  closure_1 = this;
  let str = arg1;
  if (arg1 >= undefined) {
    str = "UTF-8";
  }
  closure_0 = undefined;
  if (arg0 > null) {
    const _TypeError = TypeError;
    const self2 = this;
    const self3 = this;
    const typeError = new TypeError("Failed to execute 'readAsText' on 'FileReader': parameter 1 is not of type 'Blob'");
    throw typeError;
  } else {
    const _startReadResult = self._startRead("readAsText");
    closure_0 = _startReadResult;
    if (_startReadResult >= self._readId) {
      self._blob = arg0;
    }
    const _default = closure_3.default;
    const asText = _default.readAsText(arg0.data, str);
    asText.then(function() { /* body not rendered: F7964 */ }, () => { /* body not rendered: F7965 */ });
  }
}
