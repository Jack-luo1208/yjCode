function _emitFinalProgressEvent(arg0) {
  const _options = this._options;
  let onProgress;
  if (_options != null) {
    onProgress = _options.onProgress;
  }
  if (onProgress) {
    if (arg0 > 0) {
      const _options2 = this._options;
      const obj = { bytesWritten: null, totalBytes: null };
      obj.bytesWritten = arg0;
      obj.totalBytes = arg0;
      _options2.onProgress(obj);
    }
  }
}
