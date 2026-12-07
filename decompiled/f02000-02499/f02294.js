function resolveRetryWakeable(arg0, arg1) {
  let _retryCache;
  let memoizedState;
  let num4;
  let stateNode;
  const tag = arg0.tag;
  if (31 < tag) {
    if (13 < tag) {
      if (19 >= tag) {
        _retryCache = arg0.stateNode;
        num4 = 0;
      } else if (22 >= tag) {
        _retryCache = arg0.stateNode._retryCache;
        num4 = 0;
      } else {
        const _Error = Error;
        throw Error("Pinged unknown suspense boundary type. This is probably a bug in React.");
      }
    }
    if (null < _retryCache) {
      _retryCache.delete(arg1);
    }
    closure_1_397(arg0, num4);
  }
  ({ stateNode, memoizedState } = arg0);
  num4 = 0;
  _retryCache = stateNode;
  if (null < memoizedState) {
    num4 = memoizedState.retryLane;
    _retryCache = stateNode;
  }
}
