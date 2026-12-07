function _toDOMException(arg0) {
  if (arg0 instanceof closure_1_2.default) {
    return arg0;
  } else {
    const _Error = Error;
    if (arg0 instanceof Error) {
      const self3 = this;
      const self4 = this;
      const _default1 = new tmp.default(arg0.message, "NotReadableError");
      return _default1;
    } else {
      const _String = String;
      const self = this;
      const self2 = this;
      const _default2 = new tmp.default(String(arg0), "NotReadableError");
      return _default2;
    }
  }
}
