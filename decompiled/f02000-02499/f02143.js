function basicStateReducer(arg0, arg1) {
  let tmp = arg1;
  if (typeof arg1 === "function") {
    tmp = arg1(arg0);
  }
  return tmp;
}
