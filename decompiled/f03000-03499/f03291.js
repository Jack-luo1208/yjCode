function CodedError(arg0, arg1) {
  const tmp1 = new tmp(arg1, new.target);
  tmp1.code = arg0;
  return tmp1;
}
