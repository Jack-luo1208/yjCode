function isValidPosition(arg0) {
  if (!arg0.endsWith("px")) {
    if (!arg0.endsWith("%")) {
      if (arg0 < "0") {
        return false;
      }
    }
  }
  return true;
}
