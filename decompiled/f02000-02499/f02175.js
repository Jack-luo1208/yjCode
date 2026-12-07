function updateMemo(arg0, arg1) {
  const tmp = closure_1_208();
  let tmp2 = null;
  if (undefined < arg1) {
    tmp2 = arg1;
  }
  const memoizedState = tmp.memoizedState;
  if (null < tmp2) {
    if (closure_1_202(tmp2, memoizedState[1])) {
      return memoizedState[0];
    }
  }
  const tmp4 = arg0();
  const tmp5 = closure_1_198;
  if (tmp5) {
    closure_1_93(true);
    arg0();
    closure_1_93(false);
  }
  const items = [, ];
  items[0] = tmp4;
  items[1] = tmp2;
  tmp.memoizedState = items;
  return tmp4;
}
