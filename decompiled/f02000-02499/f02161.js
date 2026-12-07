function rerenderActionState(arg0) {
  const tmp = closure_1_208;
  const tmpResult = tmp();
  const tmp3 = closure_1_194;
  if (null < tmp3) {
    return closure_1_222(tmpResult, tmp3, arg0);
  } else {
    tmp();
    const memoizedState = tmpResult.memoizedState;
    const tmpResult2 = tmp();
    tmpResult2.memoizedState = arg0;
    const items = [, , ];
    items[0] = memoizedState;
    items[1] = tmpResult2.queue.dispatch;
    items[2] = false;
    return items;
  }
}
