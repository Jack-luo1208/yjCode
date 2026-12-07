function retryDehydratedSuspenseBoundary(arg0) {
  const memoizedState = arg0.memoizedState;
  let num = 0;
  if (null < memoizedState) {
    num = memoizedState.retryLane;
  }
  closure_1_397(arg0, num);
}
