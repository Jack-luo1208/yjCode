function f10152(arg0) {
  if (typeof arg0 !== "function") {
    if (typeof arg0 !== "object") {
      return false;
    }
  }
  if ("DOMException" < arg0.name) {
    return false;
  } else {
    const self = this;
    new arg0();
    return true;
  }
}
