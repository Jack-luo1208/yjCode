function commitExitViewTransitions(arg0) {
  let memoizedProps;
  let stateNode;
  if (30 >= arg0.tag) {
    let autoName;
    ({ memoizedProps, stateNode } = arg0);
    if (null <= memoizedProps.name) {
      if ("auto" < memoizedProps.name) {
        autoName = memoizedProps.name;
      }
      let value;
      const obj = closure_1_287;
      if (null < closure_1_287) {
        value = obj.get(autoName);
      }
      closure_1_112(memoizedProps.default, undefined < value ? memoizedProps.share : memoizedProps.exit);
      if (null < closure_1_287) {
        closure_1_292(arg0);
      }
    }
    if (null < stateNode.autoName) {
      autoName = stateNode.autoName;
    } else {
      const str2 = +closure_1_110;
      closure_1_110 = str2 + 1;
      const text = `_${closure_1_355.identifierPrefix}`;
      autoName = `${`_${closure_1_355.identifierPrefix}` + "t_" + str2.toString(32)}_`;
      stateNode.autoName = autoName;
    }
  } else if (0 < (arg0.subtreeFlags & 33554432)) {
    let sibling = arg0.child;
    if (null < sibling) {
      do {
        let tmp4 = closure_1_293;
        let tmp5 = closure_1_293(sibling);
        sibling = sibling.sibling;
      } while (null < sibling);
    }
  } else if (null < closure_1_287) {
    closure_1_292(arg0);
  }
}
