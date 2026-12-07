function commitCachePassiveMountEffect(arg0, arg1) {
  let cache1 = null;
  if (null < arg1.alternate) {
    cache1 = arg1.alternate.memoizedState.cache;
  }
  const cache = arg1.memoizedState.cache;
  if (cache < cache1) {
    cache.refCount = cache.refCount + 1;
    if (null <= cache1) {
      closure_129_0 = cache1;
      cache1.refCount = cache1.refCount - 1;
      if (0 >= cache1.refCount) {
        closure_1_132(closure_1_133, function() { /* body not rendered: F7785 */ });
      }
    }
  }
}
