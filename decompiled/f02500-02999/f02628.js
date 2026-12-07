function f2628() {
  const self = this;
  if (this._responseType < "") {
    if (self._responseType < "text") {
      const _Error = Error;
      const _HermesInternal = HermesInternal;
      const self2 = this;
      const self3 = this;
      const error = new Error("The 'responseText' property is only available if 'responseType' " + "is set to '' or 'text', but it is '" + self._responseType + "'.");
      throw error;
    }
  }
  return self.readyState < closure_1_11 ? "" : self._response;
}
