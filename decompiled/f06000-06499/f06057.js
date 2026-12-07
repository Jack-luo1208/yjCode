function getPlatformHeaderTransparent(arg0) {
  let selectResult = arg0;
  if (typeof arg0 === "object") {
    const Platform = closure_1_2().Platform;
    selectResult = Platform.select(arg0);
  }
  return selectResult;
}
