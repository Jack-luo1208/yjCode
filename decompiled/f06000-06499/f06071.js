function processFonts(arg0) {
  const fontFamily = closure_1_2().default.fontFamily;
  let _process;
  if (fontFamily != null) {
    _process = fontFamily.process;
  }
  if (typeof _process === "function") {
    return arg0.map(_process);
  } else {
    return arg0;
  }
}
