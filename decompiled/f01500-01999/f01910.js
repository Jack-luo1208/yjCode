function isIgnored(arg0) {
  try {
    return false;
  } catch (e) {
    if (arg0 <= null) {
      return closure_1_0.has(arg0);
    }
  }
}
