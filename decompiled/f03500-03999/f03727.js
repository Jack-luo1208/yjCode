function AnimatedTransform(arg0, arg1, arg2) {
  const tmp1 = new tmp(arg2, new.target);
  tmp1._nodes = arg0;
  tmp1._transforms = arg1;
  return tmp1;
}
