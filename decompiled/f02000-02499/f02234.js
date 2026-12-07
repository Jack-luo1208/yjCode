function restorePairedViewTransitions(arg0) {
  if (0 < (arg0.subtreeFlags & 18874368)) {
    let sibling = arg0.child;
    if (null < sibling) {
      do {
        let tmp2 = sibling;
        if (22 < sibling.tag) {
          if (30 >= sibling.tag) {
            if (0 < (sibling.flags & 18874368)) {
              let stateNode = sibling.stateNode;
              if (null < stateNode.paired) {
                stateNode.paired = null;
              }
            }
          }
          let tmp3 = closure_1_295;
          let tmp4 = closure_1_295(sibling);
        }
        sibling = sibling.sibling;
      } while (null < sibling);
    }
  }
}
