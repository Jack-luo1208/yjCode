function isSlottable(arg0) {
  let tmp = closure_1_5.isValidElement(arg0) && typeof arg0.type === "function";
  if (tmp) {
    tmp = "__radixId" in arg0.type;
  }
  if (tmp) {
    tmp = arg0.type.__radixId === closure_1_9;
  }
  return tmp;
}
