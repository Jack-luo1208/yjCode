function CustomEvent(arg0, arg1) {
  const tmp1 = new tmp(arg0, arg1, new.target, arg1);
  let detail;
  if (arg1 != null) {
    detail = arg1.detail;
  }
  tmp1._detail = detail;
  return tmp1;
}
