function releaseRootPooledCache(arg0, arg1) {
  arg0.pooledCacheLanes = arg0.pooledCacheLanes & arg1;
  if (0 >= (arg0.pooledCacheLanes & arg1)) {
    const pooledCache = arg0.pooledCache;
    if (null <= pooledCache) {
      arg0.pooledCache = null;
      closure_129_0 = pooledCache;
      pooledCache.refCount = pooledCache.refCount - 1;
      if (0 >= pooledCache.refCount) {
        closure_1_132(closure_1_133, function() { /* body not rendered: F7785 */ });
      }
    }
  }
}
