function DOMException(arg0, arg1) {
  const tmp1 = new tmp(arg0, new.target);
  tmp1.name = arg1;
  return tmp1;
}
