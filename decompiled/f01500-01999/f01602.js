function select(arg0) {
  let android;
  if ("android" in arg0) {
    android = arg0.android;
  } else {
    android = "native" in arg0 ? arg0.native : arg0.default;
  }
  return android;
}
