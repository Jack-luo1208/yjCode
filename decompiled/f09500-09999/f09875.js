function f9875(arg0) {
  let tmp = typeof arg0 === "string";
  if (typeof arg0 === "string") {
    tmp = arg0.trim().length > 0;
  }
  return tmp;
}
