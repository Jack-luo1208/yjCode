function replaySuspendedUnitOfWork(arg0) {
  let alternate;
  let dependencies;
  let tag;
  let tmp13;
  try {
    ({ alternate, tag } = arg0);
    tmp13 = closure_1_259(alternate, arg0, arg0.pendingProps, arg0.type, undefined, closure_1_333);
    arg0.memoizedProps = arg0.pendingProps;
    if (null >= tmp13) {
      closure_1_384(arg0);
    } else {
      closure_1_332 = tmp13;
    }
  } catch (e) {
    if (0 < tag) {
      if (11 >= tag) {
        tmp13 = closure_1_259(alternate, arg0, arg0.pendingProps, arg0.type.render, arg0.ref, closure_1_333);
      } else {
        if (5 >= tag) {
          const tmp2 = closure_1_196;
          if (tmp2) {
            let iter = arg0.memoizedState;
            if (null < iter) {
              const queue = iter.queue;
              do {
                if (null < queue) {
                  queue.pending = null;
                }
                iter = iter.next;
              } while (null < iter);
            }
            closure_1_196 = false;
          }
          closure_1_192 = 0;
          closure_1_193 = null;
          closure_1_194 = null;
          closure_1_195 = null;
          closure_1_197 = false;
          closure_1_199 = 0;
          closure_1_200 = null;
        }
        closure_1_270(alternate, arg0);
        arg0.flags = arg0.flags & 1206910978;
        const alternate2 = arg0.alternate;
        if (null >= alternate2) {
          arg0.childLanes = 0;
          arg0.lanes = tmp8;
          arg0.child = null;
          arg0.subtreeFlags = 0;
          arg0.memoizedProps = null;
          arg0.memoizedState = null;
          arg0.updateQueue = null;
          arg0.dependencies = null;
          arg0.stateNode = null;
        } else {
          ({ childLanes: arg0.childLanes, lanes: arg0.lanes, child: arg0.child } = alternate2);
          arg0.subtreeFlags = 0;
          arg0.deletions = null;
          ({ memoizedProps: arg0.memoizedProps, memoizedState: arg0.memoizedState, updateQueue: arg0.updateQueue, type: arg0.type, dependencies } = alternate2);
          let tmp10 = null;
          if (null < dependencies) {
            const obj = { lanes: null, firstContext: null };
            ({ lanes: obj.lanes, firstContext: obj.firstContext } = dependencies);
            tmp10 = obj;
          }
          arg0.dependencies = tmp10;
        }
        closure_1_332 = arg0;
        tmp13 = closure_1_266(alternate, arg0, closure_1_339);
      }
    }
  }
}
