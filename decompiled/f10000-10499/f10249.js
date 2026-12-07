function f10249() {
  const self = this;
  let rejectResult;
  if (!this._noBody) {
    if (self.bodyUsed) {
      const _TypeError = TypeError;
      const self2 = this;
      const self3 = this;
      const typeError = new TypeError("Already read");
      rejectResult = reject(typeError);
    } else {
      self.bodyUsed = true;
    }
  }
  if (rejectResult) {
    return rejectResult;
  } else if (self._bodyBlob) {
    return Promise.resolve(self._bodyBlob);
  } else if (self._bodyArrayBuffer) {
    const _Blob2 = Blob;
    const items = [];
    items[0] = self._bodyArrayBuffer;
    const self8 = this;
    const self9 = this;
    const resolve2 = Promise.resolve;
    const blob = new Blob(items);
    return resolve2(blob);
  } else if (self._bodyFormData) {
    const _Error = Error;
    const self6 = this;
    const self7 = this;
    const error = new Error("could not read FormData body as blob");
    throw error;
  } else {
    const _Blob = Blob;
    const items1 = [];
    items1[0] = self._bodyText;
    const self4 = this;
    const self5 = this;
    const blob1 = new Blob(items1);
    return resolve(blob1);
  }
}
