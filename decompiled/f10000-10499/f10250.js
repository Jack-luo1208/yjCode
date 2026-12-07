function f10250() {
  const self = this;
  if (this._bodyArrayBuffer) {
    let rejectResult;
    if (!self._noBody) {
      if (self.bodyUsed) {
        const _TypeError = TypeError;
        const self4 = this;
        const self5 = this;
        const typeError = new TypeError("Already read");
        rejectResult = reject(typeError);
      } else {
        self.bodyUsed = true;
      }
    }
    if (rejectResult) {
      return rejectResult;
    } else {
      const _ArrayBuffer = ArrayBuffer;
      const _bodyArrayBuffer = self._bodyArrayBuffer;
      if (ArrayBuffer.isView(self._bodyArrayBuffer)) {
        const buffer = _bodyArrayBuffer.buffer;
        return resolve(buffer.slice(self._bodyArrayBuffer.byteOffset, self._bodyArrayBuffer.byteOffset + self._bodyArrayBuffer.byteLength));
      } else {
        return resolve(_bodyArrayBuffer);
      }
    }
  } else if (closure_1_2.blob) {
    const blobResult = self.blob();
    return blobResult.then(closure_1_6);
  } else {
    const _Error = Error;
    const self2 = this;
    const self3 = this;
    const error = new Error("could not read as ArrayBuffer");
    throw error;
  }
}
