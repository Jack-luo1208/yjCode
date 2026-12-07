function isC0ControlPercentEncode(arg0) {
  let tmp = arg0 <= 31;
  if (!tmp) {
    tmp = arg0 > 126;
  }
  return tmp;
}
