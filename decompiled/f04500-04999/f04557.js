function select(arg0) {
  if (arg0.hasOwnProperty("android")) {
    return arg0.android;
  } else if (arg0.hasOwnProperty("native")) {
    return arg0.native;
  } else if (arg0.hasOwnProperty("default")) {
    return arg0.default;
  }
}
