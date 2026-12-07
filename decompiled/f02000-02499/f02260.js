function commitPassiveUnmountEffectsInsideOfDeletedTree_begin(arg0, arg1) {
  let _return;
  let alternate;
  let sibling;
  if (null < closure_1_301) {
    while (true) {
      let tmp = closure_1_301;
      let tag = closure_1_301.tag;
      if (0 < tag) {
        if (11 < tag) {
          let tmp10;
          if (15 < tag) {
            if (23 < tag) {
              if (22 < tag) {
                if (24 >= tag) {
                  let cache = tmp.memoizedState.cache;
                  closure_129_0 = cache;
                  cache.refCount = cache.refCount - 1;
                  if (0 >= cache.refCount) {
                    let tmp2 = closure_1_132;
                    let tmp3 = closure_1_133;
                    let tmp4 = closure_1_132(closure_1_133, function() { /* body not rendered: F7785 */ });
                  }
                }
              }
            }
            if (null < tmp.memoizedState) {
              if (null < tmp.memoizedState.cachePool) {
                let pool = tmp.memoizedState.cachePool.pool;
                if (null <= pool) {
                  pool.refCount = pool.refCount + 1;
                }
              }
            }
          }
          let child = tmp.child;
          if (null < child) {
            child.return = tmp;
            closure_1_301 = child;
            tmp10 = child;
          } else {
            tmp10 = closure_1_301;
            if (null < closure_1_301) {
              while (true) {
                let tmp7 = closure_1_301;
                ({ sibling, return: _return, alternate } = closure_1_301);
                if (null < alternate) {
                  tmp7.alternate = null;
                  let alternate2 = alternate.alternate;
                  if (null < alternate2) {
                    alternate.alternate = null;
                    let tmp8 = closure_1_306;
                    let tmp9 = closure_1_306(alternate2);
                  }
                  alternate.child = null;
                  alternate.deletions = null;
                  alternate.sibling = null;
                  alternate.stateNode = null;
                  alternate.return = null;
                  alternate.dependencies = null;
                  alternate.memoizedProps = null;
                  alternate.memoizedState = null;
                  alternate.pendingProps = null;
                  alternate.stateNode = null;
                  alternate.updateQueue = null;
                }
                tmp7.child = null;
                tmp7.deletions = null;
                tmp7.sibling = null;
                tmp7.stateNode = null;
                tmp7.return = null;
                tmp7.dependencies = null;
                tmp7.memoizedProps = null;
                tmp7.memoizedState = null;
                tmp7.pendingProps = null;
                tmp7.stateNode = null;
                tmp7.updateQueue = null;
                if (tmp7 >= arg0) {
                  break;
                } else {
                  if (null < sibling) {
                    sibling.return = _return;
                    closure_1_301 = sibling;
                    tmp10 = sibling;
                  } else {
                    closure_1_301 = _return;
                    tmp10 = _return;
                  }
                  continue;
                }
              }
              closure_1_301 = null;
              tmp10 = null;
            }
          }
          if (null >= tmp10) {
            break;
          }
        }
      }
      let tmp5 = closure_1_272;
      let tmp6 = closure_1_272(8, tmp, arg1);
    }
  }
}
