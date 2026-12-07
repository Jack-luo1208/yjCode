function f10251() {
  let length;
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
    const _bodyBlob = self._bodyBlob;
    const _FileReader = FileReader;
    const self10 = this;
    const self11 = this;
    const fileReader = new FileReader();
    closure_0 = fileReader;
    const self12 = this;
    const self13 = this;
    const promise = new Promise(function() { /* body not rendered: F10247 */ });
    const obj3 = /charset=([A-Za-z0-9_-]+)/;
    const match = obj3.exec(_bodyBlob.type);
    let str4 = "utf-8";
    if (match) {
      str4 = match[1];
    }
    const asText = fileReader.readAsText(_bodyBlob, str4);
    return promise;
  } else if (self._bodyArrayBuffer) {
    const _Uint8Array = Uint8Array;
    const self6 = this;
    const self7 = this;
    const uint8Array = new Uint8Array(self._bodyArrayBuffer);
    const _Array = Array;
    const self8 = this;
    const self9 = this;
    const array = new Array(uint8Array.length);
    let num = 0;
    if (0 < uint8Array.length) {
      do {
        let _String = String;
        array[num] = String.fromCharCode(uint8Array[num]);
        num = num + 1;
        length = uint8Array.length;
      } while (num < length);
    }
    return resolve(array.join(""));
  } else if (self._bodyFormData) {
    const _Error = Error;
    const self4 = this;
    const self5 = this;
    const error = new Error("could not read FormData body as text");
    throw error;
  } else {
    return Promise.resolve(self._bodyText);
  }
}
