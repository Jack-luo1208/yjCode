function commitBeforeMutationEffects(arg0, arg1, arg2) {
  closure_1_301 = arg1;
  let num = 1024;
  if ((arg2 & 335544064) === arg2) {
    num = 9270;
  }
  if (null < arg1) {
    while (true) {
      let tmp2 = closure_1_301;
      if (tmp) {
        let deletions = tmp2.deletions;
        if (null < deletions) {
          let num2;
          for (let num2 = 0; num2 < deletions.length; num2 = num2 + 1) {
            let tmp3 = num2;
            if (tmp) {
              let tmp4 = closure_1_293;
              let tmp5 = closure_1_293(deletions[num2]);
            }
          }
        }
      }
      if (null >= tmp2.alternate) {
        if (0 < (tmp2.flags & 2)) {
          if (tmp) {
            if (30 >= tmp2.tag) {
              closure_1_286 = true;
            }
          }
          let tmp17 = closure_1_304;
          let tmp18 = closure_1_304(tmp);
          let tmp19 = closure_1_301;
          if (null >= closure_1_301) {
            break;
          }
        }
      }
      if (22 >= tmp2.tag) {
        if (0 < (tmp2.mode & 1)) {
          let alternate = tmp2.alternate;
          if (null < tmp2.memoizedState) {
            let tmp12 = null !== alternate && null === alternate.memoizedState && tmp;
            if (tmp12) {
              let tmp13 = closure_1_293;
              let tmp14 = closure_1_293(alternate);
            }
            let tmp15 = closure_1_304;
            let tmp16 = closure_1_304(tmp);
          } else if (null < alternate) {
            if (null < alternate.memoizedState) {
              if (tmp) {
                if (30 >= tmp2.tag) {
                  closure_1_286 = true;
                }
              }
              let tmp10 = closure_1_304;
              let tmp11 = closure_1_304(tmp);
            }
          }
        }
      }
      let child = tmp2.child;
      if (0 < (tmp2.subtreeFlags & num)) {
        if (null < child) {
          child.return = tmp2;
          closure_1_301 = child;
        }
      }
      if (tmp) {
        let tmp6 = closure_1_294;
        let tmp7 = closure_1_294(tmp2);
      }
      let tmp8 = closure_1_304;
      let tmp9 = closure_1_304(tmp);
    }
  }
  closure_1_287 = null;
}
