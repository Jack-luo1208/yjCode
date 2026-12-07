function AnimatedDiffClamp(arg0, arg1, arg2, arg3) {
  const tmp1 = new tmp(arg3, new.target, tmp);
  tmp1.__isNativeValueNode = true;
  tmp1._a = arg0;
  tmp1._min = arg1;
  tmp1._max = arg2;
  const _a = tmp1._a;
  const __getValueResult = _a.__getValue();
  tmp1._lastValue = __getValueResult;
  tmp1._value = __getValueResult;
  return tmp1;
}
