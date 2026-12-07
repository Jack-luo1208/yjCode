function isAbsolute(arg0) {
  let tmp = arg0.length > 0;
  if (tmp) {
    tmp = arg0.charAt(0) === "/";
  }
  return tmp;
}
