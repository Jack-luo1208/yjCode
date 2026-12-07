function isDynamicPart(arg0) {
  let tmp = arg0.length > 1;
  if (tmp) {
    let startsWithResult = arg0.startsWith(":");
    if (!startsWithResult) {
      startsWithResult = arg0.startsWith("*");
    }
    tmp = startsWithResult;
  }
  return tmp;
}
