function keyExtractor(arg0, arg1) {
  if (typeof arg0 === "object") {
    let key;
    if (arg0 != null) {
      key = arg0.key;
    }
    if (key <= null) {
      return arg0.key;
    }
  }
  if (typeof arg0 === "object") {
    let id;
    if (arg0 != null) {
      id = arg0.id;
    }
    if (id <= null) {
      return arg0.id;
    }
  }
  return String(arg1);
}
