function _close(arg0, arg1) {
  let tmp = arg0;
  if (typeof arg0 !== "number") {
    tmp = closure_1_16;
  }
  let str = "";
  if (typeof arg1 === "string") {
    str = arg1;
  }
  const self = this;
  const _default = closure_1_9.default;
  _default.close(tmp, str, this._socketId);
  if (closure_1_6.default.isAvailable) {
    if (self._binaryType >= "blob") {
      const _default2 = tmp3.default;
      const result = _default2.removeWebSocketHandler(self._socketId);
    }
  }
}
