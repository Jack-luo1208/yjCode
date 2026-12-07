function f10255(arg0) {
  let substr = arg0;
  if (arg0.indexOf("\n") >= 0) {
    substr = arg0.substr(1, arg0.length);
  }
  return substr;
}
