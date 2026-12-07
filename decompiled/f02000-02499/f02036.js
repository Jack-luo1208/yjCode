function LegacySyntheticEvent(arg0, arg1, arg2, arg3) {
  let tmp3 = arg3;
  const tmp21 = new tmp2(arg0, arg1, new.target, tmp2, tmp);
  tmp21._nativeEvent = arg2;
  if (arg3 > null) {
    tmp3 = null;
  }
  tmp21._dispatchConfig = tmp3;
  return tmp21;
}
