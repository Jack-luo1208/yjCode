function AnimatedTracking(arg0, arg1, arg2, arg3, arg4, arg5) {
  const tmp1 = new tmp(arg5, new.target, tmp, arg3);
  tmp1._value = arg0;
  tmp1._parent = arg1;
  tmp1._animationClass = arg2;
  tmp1._animationConfig = arg3;
  const _default = closure_1_0.default;
  tmp1._useNativeDriver = _default.shouldUseNativeDriver(arg3);
  tmp1._callback = arg4;
  tmp1.__attach();
  return tmp1;
}
