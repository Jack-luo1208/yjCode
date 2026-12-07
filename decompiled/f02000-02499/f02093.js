function traverseVisibleInstancesAndTextInstances(arg0, arg1, arg2, arg3, arg4, arg5) {
  let sibling = arg0;
  if (null < arg0) {
    while (true) {
      let tmp = sibling;
      if (5 < sibling.tag) {
        if (22 < sibling.tag) {
          if (arg1) {
            let tmp6 = closure_1_105;
            let num = 0;
            let tmp7 = arg1;
            let tmp8 = arg2;
            let tmp9 = arg3;
            let tmp10 = arg4;
            let tmp11 = arg5;
            if (closure_1_105(sibling.child, arg1, arg2, arg3, arg4, arg5)) {
              break;
            }
          }
        }
        sibling = sibling.sibling;
      }
      let tmp2 = sibling;
      let tmp3 = arg3;
      let tmp4 = arg4;
      let tmp5 = arg5;
      if (arg2(tmp, arg3, arg4, arg5)) {
        break;
      }
    }
    return true;
  }
  return false;
}
