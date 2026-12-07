function f7749(arg0) {
  const charCodeAtResult = arg0.charCodeAt(0);
  let tmp2 = charCodeAtResult < 32;
  if (!tmp2) {
    tmp2 = charCodeAtResult > 126;
  }
  return tmp2;
}
