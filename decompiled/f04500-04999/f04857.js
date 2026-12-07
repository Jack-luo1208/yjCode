function matchLastGroupName(arg0) {
  const match = arg0.match(/.*(?:\/|^)\(([^\\/]+)\)[^\s]*$/);
  let tmp2;
  if (match != null) {
    tmp2 = match[1];
  }
  return tmp2;
}
