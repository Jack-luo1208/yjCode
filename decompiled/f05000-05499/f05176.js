function isDynamicPart(arg0) {
  let startsWithResult = arg0.startsWith(":");
  if (!startsWithResult) {
    startsWithResult = arg0.startsWith("*");
  }
  return startsWithResult;
}
