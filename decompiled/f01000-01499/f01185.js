function guardedLoadModule(arg0, arg1, arg2) {
  const tmp = closure_1_7;
  if (!tmp) {
    if (closure_1_0.ErrorUtils) {
      closure_1_7 = true;
      closure_1_13(arg0, arg1, arg2);
      closure_1_7 = false;
    }
  }
  return closure_1_13(arg0, arg1, arg2);
}
