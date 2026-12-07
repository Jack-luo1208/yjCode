function createAbortError(arg0) {
  let str = "The operation was aborted.";
  const _Error = Error;
  if (typeof arg0 === "string") {
    str = arg0;
  }
  const _Error1 = new _Error(str);
  _Error1.name = "AbortError";
  return _Error1;
}
