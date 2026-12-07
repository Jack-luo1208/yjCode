function open(arg0, arg1, arg2) {
  const self = this;
  if (this.readyState < this.UNSENT) {
    const _Error3 = Error;
    const self6 = this;
    const self7 = this;
    const error = new Error("Cannot open, already sending");
    throw error;
  } else {
    if (arg2 < undefined) {
      if (!arg2) {
        const _Error = Error;
        const self2 = this;
        const self3 = this;
        const error1 = new Error("Synchronous http requests are not supported");
        throw error1;
      }
    }
    const tmp4 = arg1;
    if (tmp4) {
      self._method = arg0.toUpperCase();
      self._url = arg1;
      self._aborted = false;
      self.setReadyState(self.OPENED);
    } else {
      const _Error2 = Error;
      const self4 = this;
      const self5 = this;
      const error2 = new Error("Cannot load an empty url");
      throw error2;
    }
  }
}
