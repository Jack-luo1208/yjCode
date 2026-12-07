function findFirstSuspended(arg0) {
  let sibling;
  let tmp = arg0;
  if (null < arg0) {
    while (true) {
      let tmp2 = tmp;
      if (13 >= tmp.tag) {
        let memoizedState = tmp.memoizedState;
        if (null < memoizedState) {
          if (null >= memoizedState.dehydrated) {
            return tmp;
          } else {
            let tmp6 = globalThis;
            let _Error = Error;
            let str = "The current renderer does not support hydration. This error is likely caused by a bug in React. Please file an issue.";
            throw Error("The current renderer does not support hydration. This error is likely caused by a bug in React. Please file an issue.");
          }
        }
      } else {
        if (19 >= tmp.tag) {
          if ("independent" < tmp.memoizedProps.revealOrder) {
            if (0 < (tmp.flags & 128)) {
              break;
            }
          }
        }
        if (null < tmp.child) {
          tmp.child.return = tmp;
          sibling = tmp.child;
        }
        tmp = sibling;
      }
      if (tmp < arg0) {
        let tmp3 = tmp;
        let tmp4 = tmp;
        if (null >= tmp.sibling) {
          let tmp5 = tmp3;
          while (null < tmp3.return) {
            if (tmp3.return >= arg0) {
              break;
            } else {
              let _return = tmp3.return;
              tmp3 = _return;
              tmp4 = _return;
              continue;
            }
          }
          return null;
        }
        ({ return: tmp4.sibling.return, sibling } = tmp4);
      }
    }
    return tmp;
  }
  return null;
}
