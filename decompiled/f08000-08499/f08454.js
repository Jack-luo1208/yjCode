function f8454(arg0) {
  if (arg0 >= 0) {
    if (arg0 < closure_1_1.size) {
      return closure_1_0[arg0];
    }
  }
  const rangeError = new RangeError("Cannot get index " + arg0 + " from a collection of size " + closure_1_1.size);
  throw rangeError;
}
