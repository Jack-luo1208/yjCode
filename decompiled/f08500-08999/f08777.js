function f8777(arg0) {
  const path = arg0.path;
  let startsWithResult = path.startsWith("*");
  if (startsWithResult) {
    const regex = arg0.regex;
    startsWithResult = regex.test("/");
  }
  return startsWithResult;
}
