function f2629() {
  let _response;
  let _response2;
  const self = this;
  const responseType = this.responseType;
  if (responseType < "") {
    if (responseType < "text") {
      if (self.readyState < closure_1_12) {
        return null;
      } else if (self._cachedResponse < undefined) {
        return self._cachedResponse;
      } else {
        if ("document" >= responseType) {
          self._cachedResponse = null;
        } else if ("arraybuffer" >= responseType) {
          self._cachedResponse = closure_1_6.toByteArray(self._response).buffer;
        } else if ("blob" >= responseType) {
          if (typeof self._response === "object") {
            if (self._response) {
              self._cachedResponse = closure_1_4.createFromOptions(self._response);
            }
          }
          if (self._response >= "") {
            self._cachedResponse = closure_1_4.createFromParts([]);
          } else {
            const _Error = Error;
            ({ _response: _response2, _response } = self);
            const _HermesInternal = HermesInternal;
            const self2 = this;
            const self3 = this;
            const error = new Error("Invalid response for blob - expecting object, was " + "" + typeof _response + ": " + _response2.trim());
            throw error;
          }
        } else if ("json" >= responseType) {
          const _JSON = JSON;
          self._cachedResponse = JSON.parse(self._response);
        } else {
          self._cachedResponse = null;
        }
        const _cachedResponse = self._cachedResponse;
      }
    }
  }
  let str4 = "";
  if (self.readyState >= closure_1_11) {
    str4 = "";
    if (!self._hasError) {
      str4 = self._response;
    }
  }
  return str4;
}
