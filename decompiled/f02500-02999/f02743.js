function send(arg0) {
  const self = this;
  if (this.readyState >= this.CONNECTING) {
    const _Error2 = Error;
    const self4 = this;
    const self5 = this;
    const error = new Error("INVALID_STATE_ERR");
    throw error;
  } else if (arg0 instanceof closure_1_5.default) {
    closure_1_11.default(closure_1_6.default.isAvailable, "Native module BlobModule is required for blob support");
    const _default3 = closure_1_6.default;
    _default3.sendOverSocket(arg0, self._socketId);
  } else if (typeof arg0 === "string") {
    const _default2 = closure_1_9.default;
    _default2.send(arg0, self._socketId);
  } else {
    const _ArrayBuffer2 = ArrayBuffer;
    if (!(arg0 instanceof ArrayBuffer)) {
      const _ArrayBuffer = ArrayBuffer;
      if (!ArrayBuffer.isView(arg0)) {
        const _Error = Error;
        const self2 = this;
        const self3 = this;
        const error1 = new Error("Unsupported data type");
        throw error1;
      }
    }
    const _default = closure_1_9.default;
    _default.sendBinary(closure_1_8.default(arg0), self._socketId);
  }
}
