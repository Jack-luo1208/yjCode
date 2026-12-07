function isTextInput(arg0) {
  if (typeof arg0 === "number") {
    return false;
  } else {
    return closure_1_3.has(arg0);
  }
}
