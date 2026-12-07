function f10248(arg0) {
  let tmp2;
  const self = this;
  this.bodyUsed = this.bodyUsed;
  this._bodyInit = arg0;
  if (arg0) {
    if (typeof arg0 === "string") {
      self._bodyText = arg0;
      tmp2 = arg0;
    } else {
      const tmp34 = closure_1_2;
      if (closure_1_2.blob) {
        const _Blob = Blob;
        if (prototype.isPrototypeOf(arg0)) {
          self._bodyBlob = arg0;
          tmp2 = arg0;
        }
      }
      if (tmp34.formData) {
        const _FormData = FormData;
        const prototype2 = FormData.prototype;
        if (prototype2.isPrototypeOf(arg0)) {
          self._bodyFormData = arg0;
          tmp2 = arg0;
        }
      }
      if (tmp34.searchParams) {
        const _URLSearchParams = URLSearchParams;
        const prototype3 = URLSearchParams.prototype;
        if (prototype3.isPrototypeOf(arg0)) {
          self._bodyText = arg0.toString();
          tmp2 = arg0;
        }
      }
      if (tmp34.arrayBuffer) {
        if (tmp34.blob) {
          let isPrototypeOfResult = arg0;
          if (isPrototypeOfResult) {
            const _DataView = DataView;
            const prototype4 = DataView.prototype;
            isPrototypeOfResult = prototype4.isPrototypeOf(arg0);
          }
          if (isPrototypeOfResult) {
            let buffer2;
            const buffer1 = arg0.buffer;
            if (buffer1.slice) {
              buffer2 = buffer1.slice(0);
            } else {
              const _Uint8Array3 = Uint8Array;
              const self6 = this;
              const self7 = this;
              const uint8Array = new Uint8Array(buffer1.byteLength);
              const _Uint8Array4 = Uint8Array;
              const self8 = this;
              const self9 = this;
              const set2 = uint8Array.set;
              const uint8Array1 = new Uint8Array(buffer1);
              set2(uint8Array1);
              buffer2 = uint8Array.buffer;
            }
            self._bodyArrayBuffer = buffer2;
            const _Blob2 = Blob;
            const items = [];
            items[0] = self._bodyArrayBuffer;
            const self10 = this;
            const self11 = this;
            const blob = new Blob(items);
            self._bodyInit = blob;
            tmp2 = arg0;
          }
        }
      }
      if (tmp34.arrayBuffer) {
        let buffer;
        const _ArrayBuffer = ArrayBuffer;
        const prototype5 = ArrayBuffer.prototype;
        if (arg0.slice) {
          buffer = arg0.slice(0);
        } else {
          const _Uint8Array = Uint8Array;
          const self2 = this;
          const self3 = this;
          const uint8Array2 = new Uint8Array(arg0.byteLength);
          const _Uint8Array2 = Uint8Array;
          const self4 = this;
          const self5 = this;
          const set = uint8Array2.set;
          const uint8Array3 = new Uint8Array(arg0);
          const result = set(uint8Array3);
          buffer = uint8Array2.buffer;
        }
        self._bodyArrayBuffer = buffer;
        tmp2 = arg0;
      }
      const _Object = Object;
      const call = toString.call;
      const tmp11 = tmp == call ? toString() : call(arg0);
      self._bodyText = tmp11;
      tmp2 = tmp11;
    }
  } else {
    self._noBody = true;
    self._bodyText = "";
    tmp2 = arg0;
  }
  const headers = self.headers;
  if (!headers.get("content-type")) {
    if (typeof tmp2 === "string") {
      const headers4 = self.headers;
      const result1 = headers4.set("content-type", "text/plain;charset=UTF-8");
    } else {
      if (self._bodyBlob) {
        if (self._bodyBlob.type) {
          const headers3 = self.headers;
          const result2 = headers3.set("content-type", self._bodyBlob.type);
        }
      }
      if (closure_1_2.searchParams) {
        const _URLSearchParams2 = URLSearchParams;
        const prototype6 = URLSearchParams.prototype;
        if (prototype6.isPrototypeOf(tmp2)) {
          const headers2 = self.headers;
          const result3 = headers2.set("content-type", "application/x-www-form-urlencoded;charset=UTF-8");
        }
      }
    }
  }
}
