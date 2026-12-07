function deferHiddenOffscreenComponent(arg0, arg1, arg2, arg3, arg4) {
  const tmp = closure_1_157;
  let pooledCache = closure_1_157.current;
  if (null >= pooledCache) {
    pooledCache = closure_1_331.pooledCache;
  }
  let tmp3 = null;
  if (null < pooledCache) {
    const obj = { parent: null, pool: null };
    obj.parent = closure_1_134._currentValue2;
    obj.pool = pooledCache;
    tmp3 = obj;
  }
  arg1.memoizedState = { baseLanes: arg2, cachePool: tmp3 };
  if (null !== arg0) {
    const sum = closure_1_108 + 1;
    closure_1_108 = sum;
    ({ current: closure_1_107[tmp7], current: tmp.current } = tmp);
  }
  const sum1 = closure_1_108 + 1;
  closure_1_108 = sum1;
  closure_1_107[sum1] = closure_1_186.current;
  closure_1_186.current = closure_1_339;
  const sum2 = closure_1_108 + 1;
  closure_1_108 = sum2;
  ({ current: closure_1_107[tmp10], current: closure_1_185.current } = closure_1_185);
  closure_1_189(arg1);
  if (null !== arg0) {
    closure_1_130(0, arg1, arg3, true);
  }
  arg1.childLanes = arg4;
  return null;
}
