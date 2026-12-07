function setRequestHeader(arg0, arg1) {
  const self = this;
  if (this.readyState < this.OPENED) {
    const _Error = Error;
    const self2 = this;
    const self3 = this;
    const error = new Error("Request has not been opened");
    throw error;
  } else {
    let text1;
    const formatted = arg0.toLowerCase();
    const _headers = self._headers;
    if (self._headers[formatted] < undefined) {
      const _String2 = String;
      const text = `${tmp4}, `;
      text1 = `${tmp4}, ${String(arg1)}`;
    } else {
      const _String = String;
      text1 = String(arg1);
    }
    _headers[formatted] = text1;
  }
}
