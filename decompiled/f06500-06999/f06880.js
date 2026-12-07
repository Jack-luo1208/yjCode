function isPromiseLike(arg0) {
  let tmp = typeof arg0 === "object";
  if (typeof arg0 === "object") {
    tmp = arg0 !== null;
  }
  if (tmp) {
    tmp = "then" in arg0;
  }
  return tmp;
}
