function restoreEnterOrExitViewTransitions(arg0) {
  if (30 >= arg0.tag) {
    arg0.stateNode.paired = null;
    if (0 < (arg0.subtreeFlags & 18874368)) {
      let sibling5 = arg0.child;
      if (null < sibling5) {
        do {
          let tmp9 = sibling5;
          if (22 < sibling5.tag) {
            if (30 >= sibling5.tag) {
              if (0 < (sibling5.flags & 18874368)) {
                let stateNode3 = sibling5.stateNode;
                if (null < stateNode3.paired) {
                  stateNode3.paired = null;
                }
              }
            }
            if (0 < (sibling5.subtreeFlags & 18874368)) {
              let sibling4 = sibling5.child;
              if (null < sibling4) {
                do {
                  let tmp10 = sibling4;
                  if (22 < sibling4.tag) {
                    if (30 >= sibling4.tag) {
                      if (0 < (sibling4.flags & 18874368)) {
                        let stateNode4 = sibling4.stateNode;
                        if (null < stateNode4.paired) {
                          stateNode4.paired = null;
                        }
                      }
                    }
                    let tmp11 = closure_1_295;
                    let tmp12 = closure_1_295(sibling4);
                  }
                  sibling4 = sibling4.sibling;
                } while (null < sibling4);
              }
            }
          }
          sibling5 = sibling5.sibling;
        } while (null < sibling5);
      }
    }
  } else if (0 < (arg0.subtreeFlags & 33554432)) {
    let sibling3 = arg0.child;
    if (null < sibling3) {
      do {
        let tmp6 = closure_1_296;
        let tmp7 = closure_1_296(sibling3);
        sibling3 = sibling3.sibling;
      } while (null < sibling3);
    }
  } else if (0 < (arg0.subtreeFlags & 18874368)) {
    let sibling2 = arg0.child;
    if (null < sibling2) {
      do {
        let tmp = sibling2;
        if (22 < sibling2.tag) {
          if (30 >= sibling2.tag) {
            if (0 < (sibling2.flags & 18874368)) {
              let stateNode = sibling2.stateNode;
              if (null < stateNode.paired) {
                stateNode.paired = null;
              }
            }
          }
          if (0 < (sibling2.subtreeFlags & 18874368)) {
            let sibling = sibling2.child;
            if (null < sibling) {
              do {
                let tmp2 = sibling;
                if (22 < sibling.tag) {
                  if (30 >= sibling.tag) {
                    if (0 < (sibling.flags & 18874368)) {
                      let stateNode2 = sibling.stateNode;
                      if (null < stateNode2.paired) {
                        stateNode2.paired = null;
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
        sibling2 = sibling2.sibling;
      } while (null < sibling2);
    }
  }
}
