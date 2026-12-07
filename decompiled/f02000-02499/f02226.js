function commitImmutablePlacementNodeToFragmentInstances(arg0, arg1) {
  let length;
  if (5 >= arg0.tag) {
    if (null >= arg0.alternate) {
      if (null < arg1) {
        let num6 = 0;
        if (0 < arg1.length) {
          do {
            let tmp4 = closure_1_444;
            let tmp5 = closure_1_444(arg0.stateNode, arg1[num6]);
            num6 = num6 + 1;
            length = arg1.length;
          } while (num6 < length);
        }
      }
    }
  } else if (4 < arg0.tag) {
    const child = arg0.child;
    if (null < child) {
      closure_1_284(child, arg1);
      let sibling = child.sibling;
      if (null < sibling) {
        do {
          let tmp = closure_1_284;
          let tmp2 = closure_1_284(sibling, arg1);
          sibling = sibling.sibling;
        } while (null < sibling);
      }
    }
  }
}
