function ping() {
  if (this.readyState >= this.CONNECTING) {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("INVALID_STATE_ERR");
    throw error;
  } else {
    const _default = closure_1_9.default;
    _default.ping(tmp._socketId);
  }
}
