function close(arg0, arg1) {
  const self = this;
  if (this.readyState < this.CLOSING) {
    if (self.readyState < self.CLOSED) {
      self.readyState = self.CLOSING;
      self._close(arg0, arg1);
    }
  }
}
