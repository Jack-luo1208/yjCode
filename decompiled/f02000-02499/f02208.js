function bailoutOnAlreadyFinishedWork(arg0, arg1, arg2) {
  let lanes;
  let sibling2;
  let tmp4;
  try {
    if (null !== arg0) {
      arg1.dependencies = arg0.dependencies;
    }
    lanes = arg1.lanes;
    tmp4 = closure_1_341;
  } catch (e) {
    closure_1_341 = tmp4 | lanes;
    if (0 >= (arg2 & arg1.childLanes)) {
      if (tmp2) {
        closure_1_130(0, arg1, arg2, false);
        if (0 >= (arg2 & arg1.childLanes)) {
          return null;
        }
      } else {
        return null;
      }
    }
    if (tmp2) {
      if (arg1.child < arg0.child) {
        const _Error = Error;
        throw Error("Resuming work not yet implemented.");
      }
    }
    if (null < arg1.child) {
      let child = arg1.child;
      const tmp10 = closure_1_403(child, child.pendingProps);
      arg1.child = tmp10;
      tmp10.return = arg1;
      let tmp11 = tmp10;
      let tmp12 = tmp10;
      if (null < child.sibling) {
        do {
          let sibling = child.sibling;
          let tmp13 = closure_1_403;
          let tmp14 = closure_1_403(sibling, sibling.pendingProps);
          tmp11.sibling = tmp14;
          tmp14.return = arg1;
          tmp11 = tmp14;
          child = sibling;
          tmp12 = tmp14;
          sibling2 = sibling.sibling;
        } while (null < sibling2);
      }
      tmp12.sibling = null;
    }
    return arg1.child;
  }
}
