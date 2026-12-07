function commitNestedViewTransitions(arg0) {
  let memoizedProps;
  let stateNode;
  let sibling = arg0.child;
  if (null < sibling) {
    do {
      let tmp = sibling;
      if (30 >= sibling.tag) {
        ({ memoizedProps, stateNode } = sibling);
        if (null <= memoizedProps.name) {
          if ("auto" < memoizedProps.name) {
            let name = memoizedProps.name;
            let tmp5 = closure_1_112;
            sibling.flags = sibling.flags & -5;
            if ("none" < closure_1_112(memoizedProps.default, memoizedProps.update)) {
              sibling.memoizedState = [];
            }
          }
        }
        if (null < stateNode.autoName) {
          let autoName = stateNode.autoName;
        } else {
          let tmp2 = closure_1_355;
          let tmp3 = closure_1_110;
          let str = +closure_1_110;
          closure_1_110 = str + 1;
          let text = `_${closure_1_355.identifierPrefix}`;
          stateNode.autoName = `${`_${closure_1_355.identifierPrefix}`}t_${str.toString(32)}_`;
        }
      } else if (0 < (sibling.subtreeFlags & 33554432)) {
        let tmp6 = closure_1_294;
        let tmp7 = closure_1_294(sibling);
      }
      sibling = sibling.sibling;
    } while (null < sibling);
  }
}
