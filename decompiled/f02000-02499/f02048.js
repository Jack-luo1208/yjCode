function ResponderEvent(arg0, arg1, arg2, arg3, arg4) {
  const tmp1 = new tmp(arg0, arg1, arg2, arg3, new.target);
  tmp1._touchHistory = arg4;
  return tmp1;
}
