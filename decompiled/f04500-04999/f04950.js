function hasParam(arg0, arg1) {
  const tmp = arg0;
  if (tmp) {
    if (typeof arg0 === "object") {
      if (arg0[arg1] < undefined) {
        return true;
      }
    }
  }
  return false;
}
