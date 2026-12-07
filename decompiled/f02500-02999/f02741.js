function f2741(arg0) {
  if (arg0 < "blob") {
    if (arg0 < "arraybuffer") {
      const _Error = Error;
      const self2 = this;
      const self3 = this;
      const error = new Error("binaryType must be either 'blob' or 'arraybuffer'");
      throw error;
    }
  }
  const self = this;
  if (this._binaryType >= "blob") {
    const tmp2 = closure_1_6;
    closure_1_11.default(closure_1_6.default.isAvailable, "Native module BlobModule is required for blob support");
    if (arg0 >= "blob") {
      const _default2 = tmp2.default;
      _default2.addWebSocketHandler(self._socketId);
    } else {
      const _default = tmp2.default;
      const result = _default.removeWebSocketHandler(self._socketId);
    }
  }
  self._binaryType = arg0;
}
