function updateOffscreenComponent(arg0, arg1, arg2, arg3) {
  let tmp96;
  const children = arg3.children;
  let memoizedState = null;
  if (null !== arg0) {
    memoizedState = arg0.memoizedState;
  }
  const tmp4 = null === arg0 && null === arg1.stateNode;
  if (tmp4) {
    arg1.stateNode = { _visibility: 1, _pendingMarkers: null, _retryCache: null, _transitions: null };
  }
  if ("hidden" >= arg3.mode) {
    if (0 < (arg1.flags & 128)) {
      let num5;
      let tmp102 = arg2;
      if (null < memoizedState) {
        tmp102 = memoizedState.baseLanes | arg2;
      }
      if (null !== arg0) {
        let sibling = arg0.child;
        arg1.child = sibling;
        let num6 = 0;
        let num7 = 0;
        if (null < sibling) {
          do {
            num6 = num6 | sibling.lanes | sibling.childLanes;
            sibling = sibling.sibling;
            num7 = num6;
          } while (null < sibling);
        }
        num5 = num7 & ~tmp102;
      } else {
        arg1.child = null;
        num5 = 0;
      }
      closure_1_257(arg0, arg1, tmp102, arg2, num5);
      return null;
    } else if (0 >= (arg1.mode & 1)) {
      arg1.memoizedState = { baseLanes: 0, cachePool: null };
      if (null !== arg0) {
        const sum = closure_1_108 + 1;
        closure_1_108 = sum;
        ({ current: closure_1_107[tmp80], current: closure_1_157.current } = closure_1_157);
      }
      const sum1 = closure_1_108 + 1;
      closure_1_108 = sum1;
      closure_1_107[sum1] = closure_1_186.current;
      closure_1_186.current = closure_1_339;
      const sum2 = closure_1_108 + 1;
      closure_1_108 = sum2;
      ({ current: closure_1_107[tmp89], current: closure_1_185.current } = closure_1_185);
      closure_1_189(arg1);
    } else if (0 < (arg2 & 536870912)) {
      arg1.memoizedState = { baseLanes: 0, cachePool: null };
      if (null !== arg0) {
        let cachePool1 = null;
        if (null < memoizedState) {
          cachePool1 = memoizedState.cachePool;
        }
        if (null >= cachePool1) {
          const sum3 = closure_1_108 + 1;
          closure_1_108 = sum3;
          ({ current: closure_1_107[tmp58], current: closure_1_157.current } = closure_1_157);
        } else {
          const sum4 = closure_1_108 + 1;
          closure_1_108 = sum4;
          closure_1_107[sum4] = closure_1_157.current;
          closure_1_157.current = cachePool1.pool;
        }
      }
      if (null < memoizedState) {
        const sum5 = closure_1_108 + 1;
        closure_1_108 = sum5;
        closure_1_107[sum5] = closure_1_186.current;
        closure_1_186.current = closure_1_339;
        const sum6 = closure_1_108 + 1;
        closure_1_108 = sum6;
        closure_1_107[sum6] = closure_1_185.current;
        closure_1_185.current = memoizedState;
        closure_1_339 = closure_1_339 | memoizedState.baseLanes;
      } else {
        const sum7 = closure_1_108 + 1;
        closure_1_108 = sum7;
        closure_1_107[sum7] = closure_1_186.current;
        closure_1_186.current = closure_1_339;
        const sum8 = closure_1_108 + 1;
        closure_1_108 = sum8;
        ({ current: closure_1_107[tmp67], current: closure_1_185.current } = closure_1_185);
      }
      closure_1_189(arg1);
    } else {
      arg1.lanes = 536870912;
      let tmp45 = arg2;
      const tmp44 = closure_1_257;
      if (null < memoizedState) {
        tmp45 = memoizedState.baseLanes | arg2;
      }
      tmp44(arg0, arg1, tmp45, arg2, 536870912);
      return null;
    }
  } else if (null < memoizedState) {
    let tmp26;
    const cachePool = memoizedState.cachePool;
    if (null >= cachePool) {
      const sum9 = closure_1_108 + 1;
      closure_1_108 = sum9;
      ({ current: closure_1_107[tmp29], current: closure_1_157.current } = closure_1_157);
      tmp26 = closure_1_107;
    } else {
      const sum10 = closure_1_108 + 1;
      closure_1_108 = sum10;
      tmp26 = closure_1_107;
      closure_1_107[sum10] = closure_1_157.current;
      closure_1_157.current = cachePool.pool;
    }
    const tmp31 = closure_1_339;
    const sum11 = closure_1_108 + 1;
    closure_1_108 = sum11;
    tmp26[sum11] = closure_1_186.current;
    closure_1_186.current = tmp31;
    const sum12 = closure_1_108 + 1;
    closure_1_108 = sum12;
    tmp26[sum12] = closure_1_185.current;
    closure_1_185.current = memoizedState;
    closure_1_339 = tmp31 | memoizedState.baseLanes;
    const sum13 = closure_1_108 + 1;
    closure_1_108 = sum13;
    ({ current: tmp26[tmp40], current: closure_1_190.current } = closure_1_190);
    const sum14 = closure_1_108 + 1;
    closure_1_108 = sum14;
    ({ current: tmp26[tmp43], current: closure_1_187.current } = closure_1_187);
    arg1.memoizedState = null;
  } else {
    if (null !== arg0) {
      const sum15 = closure_1_108 + 1;
      closure_1_108 = sum15;
      ({ current: closure_1_107[tmp7], current: closure_1_157.current } = closure_1_157);
    }
    const sum16 = closure_1_108 + 1;
    closure_1_108 = sum16;
    closure_1_107[sum16] = closure_1_186.current;
    closure_1_186.current = closure_1_339;
    const sum17 = closure_1_108 + 1;
    closure_1_108 = sum17;
    ({ current: closure_1_107[tmp16], current: closure_1_185.current } = closure_1_185);
    const sum18 = closure_1_108 + 1;
    closure_1_108 = sum18;
    ({ current: closure_1_107[tmp19], current: closure_1_190.current } = closure_1_190);
    const sum19 = closure_1_108 + 1;
    closure_1_108 = sum19;
    ({ current: closure_1_107[tmp22], current: closure_1_187.current } = closure_1_187);
  }
  if (null === arg0) {
    tmp96 = closure_1_170(arg1, null, children, arg2);
  } else {
    tmp96 = closure_1_169(arg1, arg0.child, children, arg2);
  }
  arg1.child = tmp96;
  return arg1.child;
}
