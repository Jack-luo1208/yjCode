function commitOffscreenPassiveMountEffects(arg0, arg1) {
  let pool = null;
  const tmp = null !== arg0 && null !== arg0.memoizedState && null !== arg0.memoizedState.cachePool;
  if (tmp) {
    pool = arg0.memoizedState.cachePool.pool;
  }
  let pool1 = null;
  const tmp3 = null !== arg1.memoizedState && null !== arg1.memoizedState.cachePool;
  if (tmp3) {
    pool1 = arg1.memoizedState.cachePool.pool;
  }
  if (pool1 < pool) {
    if (null <= pool1) {
      pool1.refCount = pool1.refCount + 1;
    }
    if (null <= pool) {
      closure_129_0 = pool;
      pool.refCount = pool.refCount - 1;
      if (0 >= pool.refCount) {
        closure_1_132(closure_1_133, function() { /* body not rendered: F7785 */ });
      }
    }
  }
}
