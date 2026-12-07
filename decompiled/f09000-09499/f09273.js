function f9273(arg0) {
  let startsWithResult = arg0.startsWith("(");
  if (startsWithResult) {
    startsWithResult = arg0.endsWith(")");
  }
  return !startsWithResult;
}
