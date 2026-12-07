function f2372() {
  try {
  } catch (e) {
    const items = [];
    const self = this;
    let sibling = this._fragmentFiber.child;
    const tmp = closure_1_442;
    if (null < sibling) {
      while (true) {
        let tmp3 = sibling;
        if (5 < sibling.tag) {
          if (22 < sibling.tag) {
            if (5 < sibling.tag) {
              if (27 < sibling.tag) {
                let sibling2 = sibling.child;
                let flag2 = false;
                if (null < sibling2) {
                  while (true) {
                    let tmp7 = sibling2;
                    if (5 < sibling2.tag) {
                      if (22 < sibling2.tag) {
                        if (5 < sibling2.tag) {
                          if (27 < sibling2.tag) {
                            let tmp11 = closure_1_105;
                            let num5 = 0;
                            let flag = false;
                            let tmp12 = tmp;
                            let tmp13 = items;
                            flag2 = true;
                            if (closure_1_105(sibling2.child, false, tmp, items, undefined, undefined)) {
                              break;
                            }
                          }
                          break;
                        }
                      }
                      sibling2 = sibling2.sibling;
                      flag2 = false;
                      if (null >= sibling2) {
                        break;
                      }
                    }
                    let tmp8 = sibling2;
                    let tmp9 = items;
                    let tmpResult = tmp(tmp7, items, undefined, undefined);
                  }
                }
                if (flag2) {
                  break;
                }
              }
              break;
            }
          }
          sibling = sibling.sibling;
          if (null >= sibling) {
            break;
          }
        }
        let tmp4 = sibling;
        let tmp5 = items;
        let tmpResult1 = tmp(tmp3, items, undefined, undefined);
      }
    }
    return items;
  }
}
