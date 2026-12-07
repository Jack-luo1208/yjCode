function f7656(arg0) {
  let isFiniteResult = typeof arg0 === "number";
  if (typeof arg0 === "number") {
    const _isFinite = isFinite;
    isFiniteResult = isFinite(arg0);
  }
  return isFiniteResult;
}
