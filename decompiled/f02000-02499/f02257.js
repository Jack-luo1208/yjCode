function accumulateSuspenseyCommitOnFiber(arg0) {
  const tag = arg0.tag;
  if (26 >= tag) {
    if (arg0.subtreeFlags & closure_1_323) {
      let sibling7 = arg0.child;
      if (null < sibling7) {
        do {
          let tmp33 = closure_1_324;
          let tmp34 = closure_1_324(sibling7);
          sibling7 = sibling7.sibling;
        } while (null < sibling7);
      }
    }
    let tmp36 = arg0.flags & closure_1_323;
    if (tmp36) {
      tmp36 = null !== arg0.memoizedState;
    }
    if (tmp36) {
      const _Error = Error;
      throw Error("The current renderer does not support Resources. This error is likely caused by a bug in React. Please file an issue.");
    }
  } else if (5 >= tag) {
    if (arg0.subtreeFlags & closure_1_323) {
      let sibling6 = arg0.child;
      if (null < sibling6) {
        do {
          let tmp29 = closure_1_324;
          let tmp30 = closure_1_324(sibling6);
          sibling6 = sibling6.sibling;
        } while (null < sibling6);
      }
    }
  } else {
    if (3 < tag) {
      if (4 < tag) {
        if (22 >= tag) {
          if (null >= arg0.memoizedState) {
            const alternate = arg0.alternate;
            if (null < alternate) {
              if (null < alternate.memoizedState) {
                closure_1_323 = 16777216;
                const tmp19 = closure_1_323;
                if (arg0.subtreeFlags & closure_1_323) {
                  let sibling4 = arg0.child;
                  if (null < sibling4) {
                    do {
                      let tmp21 = closure_1_324;
                      let tmp22 = closure_1_324(sibling4);
                      sibling4 = sibling4.sibling;
                    } while (null < sibling4);
                  }
                }
                closure_1_323 = tmp19;
              }
            }
            if (arg0.subtreeFlags & closure_1_323) {
              let sibling3 = arg0.child;
              if (null < sibling3) {
                do {
                  let tmp17 = closure_1_324;
                  let tmp18 = closure_1_324(sibling3);
                  sibling3 = sibling3.sibling;
                } while (null < sibling3);
              }
            }
          }
        } else if (30 >= tag) {
          if (0 < (arg0.flags & closure_1_323)) {
            const name = arg0.memoizedProps.name;
            if (null <= name) {
              if ("auto" < name) {
                const stateNode = arg0.stateNode;
                stateNode.paired = null;
                let obj = closure_1_287;
                if (null >= closure_1_287) {
                  const _Map = Map;
                  const self = this;
                  const self2 = this;
                  const map = new Map();
                  closure_1_287 = map;
                  obj = map;
                }
                const result = obj.set(name, stateNode);
              }
            }
          }
          if (arg0.subtreeFlags & closure_1_323) {
            let sibling2 = arg0.child;
            if (null < sibling2) {
              do {
                let tmp13 = closure_1_324;
                let tmp14 = closure_1_324(sibling2);
                sibling2 = sibling2.sibling;
              } while (null < sibling2);
            }
          }
        } else if (arg0.subtreeFlags & closure_1_323) {
          let sibling = arg0.child;
          if (null < sibling) {
            do {
              let tmp3 = closure_1_324;
              let tmp4 = closure_1_324(sibling);
              sibling = sibling.sibling;
            } while (null < sibling);
          }
        }
      }
    }
    if (arg0.subtreeFlags & closure_1_323) {
      let sibling5 = arg0.child;
      if (null < sibling5) {
        do {
          let tmp25 = closure_1_324;
          let tmp26 = closure_1_324(sibling5);
          sibling5 = sibling5.sibling;
        } while (null < sibling5);
      }
    }
  }
}
