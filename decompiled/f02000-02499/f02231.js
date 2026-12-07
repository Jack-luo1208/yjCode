function commitDeletedPairViewTransitions(arg0) {
  if (null < closure_1_287) {
    if (0 < closure_1_287.size) {
      const obj = closure_1_287;
      if (0 < (arg0.subtreeFlags & 18874368)) {
        let sibling = arg0.child;
        if (null < sibling) {
          while (true) {
            let tmp = sibling;
            if (22 < sibling.tag) {
              if (30 >= sibling.tag) {
                if (0 < (sibling.flags & 18874368)) {
                  let memoizedProps = sibling.memoizedProps;
                  let name = memoizedProps.name;
                  if (null <= name) {
                    if ("auto" < name) {
                      if (undefined < obj.get(name)) {
                        let tmp2 = closure_1_112;
                        let tmp3 = closure_1_112(memoizedProps.default, memoizedProps.share);
                        let deleteResult = obj.delete(name);
                        if (0 >= obj.size) {
                          break;
                        }
                      }
                      break;
                    }
                  }
                }
              }
              let tmp5 = closure_1_292;
              let tmp6 = closure_1_292(sibling);
            }
            sibling = sibling.sibling;
            if (null >= sibling) {
              break;
            }
          }
        }
      }
    }
  }
}
