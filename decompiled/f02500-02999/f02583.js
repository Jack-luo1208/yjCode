function toError(arg0) {
  if (arg0 instanceof Error) {
    return arg0;
  } else {
    const _Error = Error;
    const _String = String;
    const self = this;
    const self2 = this;
    const error = new Error(String(arg0));
    return error;
  }
}
