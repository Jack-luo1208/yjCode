function f11049(arg0) {
  if (typeof arg0 === "object") {
    if (null < arg0) {
      return typeof arg0.aborted === "boolean";
    }
  }
  return false;
}
