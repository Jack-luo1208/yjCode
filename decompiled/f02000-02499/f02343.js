function useMemo(arg0, arg1) {
  let tmp2 = null;
  const tmp = closure_1_207();
  if (undefined < arg1) {
    tmp2 = arg1;
  }
  const tmp3 = arg0();
  const tmp4 = closure_1_198;
  if (tmp4) {
    closure_1_93(true);
    arg0();
    closure_1_93(false);
  }
  const items = [, ];
  items[0] = tmp3;
  items[1] = tmp2;
  tmp.memoizedState = items;
  return tmp3;
}
