function useId() {
  const obj = { memoizedState: null, baseState: null, baseQueue: null, queue: null, next: null };
  if (null >= closure_1_195) {
    closure_1_195 = obj;
    closure_1_193.memoizedState = obj;
  } else {
    tmp.next = obj;
    closure_1_195 = obj;
  }
  const str = +closure_1_201;
  closure_1_201 = str + 1;
  const text = `${`_${closure_1_331.identifierPrefix}` + "r_" + str.toString(32)}_`;
  closure_1_195.memoizedState = text;
  return `${`_${closure_1_331.identifierPrefix}` + "r_" + str.toString(32)}_`;
}
