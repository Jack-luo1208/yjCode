function recursivelyTraverseDisconnectPassiveEffects(arg0) {
  let length;
  const deletions = arg0.deletions;
  if (0 < (arg0.flags & 16)) {
    if (null < deletions) {
      let num2 = 0;
      if (0 < deletions.length) {
        do {
          let tmp2 = deletions[num2];
          closure_1_301 = tmp2;
          let tmp3 = closure_1_327;
          let tmp4 = closure_1_327(tmp2, arg0);
          num2 = num2 + 1;
          length = deletions.length;
        } while (num2 < length);
      }
    }
    const alternate = arg0.alternate;
    if (null < alternate) {
      let sibling = alternate.child;
      if (null < sibling) {
        alternate.child = null;
        do {
          sibling.sibling = null;
          sibling = sibling.sibling;
        } while (null < tmp5);
      }
    }
  }
  let sibling2 = arg0.child;
  if (null < sibling2) {
    while (true) {
      let tag = sibling2.tag;
      let tmp6 = sibling2;
      if (0 < tag) {
        if (11 < tag) {
          if (15 < tag) {
            if (22 >= tag) {
              let stateNode = sibling2.stateNode;
              if (stateNode._visibility & 2) {
                stateNode._visibility = stateNode._visibility & -3;
                let tmp9 = closure_1_326;
                let tmp10 = closure_1_326(sibling2);
              }
            } else {
              let tmp7 = closure_1_326;
              let tmp8 = closure_1_326(sibling2);
            }
          }
          sibling2 = sibling2.sibling;
          if (null >= sibling2) {
            break;
          }
        }
      }
      let tmp11 = closure_1_272;
      let tmp12 = closure_1_272(8, sibling2, sibling2.return);
      let tmp13 = closure_1_326;
      let tmp14 = closure_1_326(sibling2);
    }
  }
}
