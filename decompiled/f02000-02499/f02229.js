function commitAppearingPairViewTransitions(arg0) {
  if (0 < (arg0.subtreeFlags & 18874368)) {
    let sibling = arg0.child;
    if (null < sibling) {
      while (true) {
        let tmp = sibling;
        if (22 < sibling.tag) {
          let tmp2 = closure_1_290;
          let tmp3 = closure_1_290(sibling);
          if (30 >= sibling.tag) {
            if (0 < (sibling.flags & 18874368)) {
              if (sibling.stateNode.paired) {
                let memoizedProps = sibling.memoizedProps;
                if (null > memoizedProps.name) {
                  break;
                } else if ("auto" >= memoizedProps.name) {
                  break;
                } else {
                  let tmp4 = closure_1_112;
                  let tmp5 = closure_1_112(memoizedProps.default, memoizedProps.share);
                }
              }
            }
          }
        }
        sibling = sibling.sibling;
      }
      const _Error = Error;
      throw Error("Found a pair with an auto name. This is a bug in React.");
    }
  }
}
