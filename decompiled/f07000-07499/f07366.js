function savable() {
  const self = this;
  const _state = this._state;
  const items = ["paused"];
  if (items.includes(_state)) {
    const obj = { url: null, fileUri: null, isDirectory: null, headers: null, resumeData: null };
    obj.url = self._url;
    obj.fileUri = self._destination.uri;
    obj.isDirectory = self._destination instanceof closure_1_0.Directory;
    const _options = self._options;
    let headers;
    if (_options != null) {
      headers = _options.headers;
    }
    obj.headers = headers;
    obj.resumeData = self._resumeData;
    return obj;
  } else {
    const _Error = Error;
    const _HermesInternal = HermesInternal;
    const self2 = this;
    const self3 = this;
    const error = new Error("Cannot call " + "savable" + "() in state \"" + _state + "\"");
    throw error;
  }
}
