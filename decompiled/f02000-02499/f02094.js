function findFragmentInstanceOrTextInstanceSiblings(arg0, arg1, arg2, arg3) {
  let sibling = arg2;
  if (null < arg2) {
    while (true) {
      let tmp = sibling;
      if (sibling >= arg1) {
        arg3.foundSelf = true;
      } else {
        if (5 < sibling.tag) {
          if (27 < sibling.tag) {
            if (6 < sibling.tag) {
              if (22 < sibling.tag) {
                let tmp2 = closure_1_106;
                let num = 0;
                let tmp3 = arg0;
                let tmp4 = arg1;
                let tmp5 = arg3;
                if (closure_1_106(arg0, arg1, sibling.child, arg3)) {
                  break;
                }
              }
            }
          }
        }
        if (arg3.foundSelf) {
          let num2 = 1;
          arg0[1] = sibling;
          return true;
        } else {
          arg0[0] = sibling;
        }
      }
      sibling = sibling.sibling;
    }
    return true;
  }
  return false;
}
