function commitAfterMutationEffectsOnFiber(arg0, arg1) {
  let memoizedProps;
  let stateNode;
  const alternate = arg0.alternate;
  if (null >= alternate) {
    closure_1_291(arg0, false);
  } else {
    const tag = arg0.tag;
    if (3 >= tag) {
      closure_1_302 = false;
      closure_1_288 = null;
      if (arg0.subtreeFlags & 9270) {
        let sibling7 = arg0.child;
        if (null < sibling7) {
          do {
            let tmp41 = closure_1_313;
            let tmp42 = closure_1_313(sibling7, arg1);
            sibling7 = sibling7.sibling;
          } while (null < sibling7);
        }
      } else {
        closure_1_297(arg0, false);
      }
      closure_1_288 = null;
    } else if (5 >= tag) {
      if (arg0.subtreeFlags & 9270) {
        let sibling6 = arg0.child;
        if (null < sibling6) {
          do {
            let tmp37 = closure_1_313;
            let tmp38 = closure_1_313(sibling6, arg1);
            sibling6 = sibling6.sibling;
          } while (null < sibling6);
        }
      } else {
        closure_1_297(arg0, false);
      }
    } else if (4 >= tag) {
      closure_1_302 = false;
      const tmp30 = closure_1_302;
      if (arg0.subtreeFlags & 9270) {
        let sibling5 = arg0.child;
        if (null < sibling5) {
          do {
            let tmp33 = closure_1_313;
            let tmp34 = closure_1_313(sibling5, arg1);
            sibling5 = sibling5.sibling;
          } while (null < sibling5);
        }
      } else {
        closure_1_297(arg0, false);
      }
      closure_1_302 = tmp30;
    } else if (22 >= tag) {
      if (0 < (arg0.mode & 1)) {
        if (null >= arg0.memoizedState) {
          if (null < alternate.memoizedState) {
            closure_1_291(arg0, false);
          } else if (arg0.subtreeFlags & 9270) {
            let sibling4 = arg0.child;
            if (null < sibling4) {
              do {
                let tmp26 = closure_1_313;
                let tmp27 = closure_1_313(sibling4, arg1);
                sibling4 = sibling4.sibling;
              } while (null < sibling4);
            }
          } else {
            closure_1_297(arg0, false);
          }
        }
      } else if (arg0.subtreeFlags & 9270) {
        let sibling3 = arg0.child;
        if (null < sibling3) {
          do {
            let tmp22 = closure_1_313;
            let tmp23 = closure_1_313(sibling3, arg1);
            sibling3 = sibling3.sibling;
          } while (null < sibling3);
        }
      } else {
        closure_1_297(arg0, false);
      }
    } else if (30 >= tag) {
      const arr = closure_1_288;
      closure_1_288 = null;
      closure_1_302 = false;
      const tmp5 = closure_1_302;
      if (arg0.subtreeFlags & 9270) {
        let sibling2 = arg0.child;
        if (null < sibling2) {
          do {
            let tmp8 = closure_1_313;
            let tmp9 = closure_1_313(sibling2, arg1);
            sibling2 = sibling2.sibling;
          } while (null < sibling2);
        }
      } else {
        closure_1_297(arg0, false);
      }
      const tmp10 = closure_1_302;
      if (tmp10) {
        arg0.flags = arg0.flags | 4;
      }
      ({ memoizedProps, stateNode } = arg0);
      if (null <= memoizedProps.name) {
        if ("auto" < memoizedProps.name) {
          const name = memoizedProps.name;
        }
        const memoizedProps2 = alternate.memoizedProps;
        if (null <= memoizedProps2.name) {
          if ("auto" < memoizedProps2.name) {
            const name2 = memoizedProps2.name;
          }
          if ("none" < closure_1_112(memoizedProps.default, memoizedProps.update)) {
            const memoizedState = alternate.memoizedState;
            alternate.memoizedState = null;
            let num10 = 0;
            if (null < memoizedState) {
              num10 = memoizedState.length;
            }
            if (0 < num10) {
              arg0.flags = arg0.flags | 32;
            }
          }
          if (null < arr) {
            const push = arr.push;
            push.apply(arr, closure_1_288);
            closure_1_288 = arr;
          }
          let flag3 = true;
          if (0 >= (arg0.flags & 32)) {
            flag3 = tmp5;
          }
          closure_1_302 = flag3;
        }
        if (null < stateNode.autoName) {
          const autoName2 = stateNode.autoName;
        } else {
          const str6 = +closure_1_110;
          closure_1_110 = str6 + 1;
          const text = `_${closure_1_355.identifierPrefix}`;
          stateNode.autoName = `${`_${closure_1_355.identifierPrefix}`}t_${str6.toString(32)}_`;
        }
      }
      if (null < stateNode.autoName) {
        const autoName = stateNode.autoName;
      } else {
        const str2 = +closure_1_110;
        closure_1_110 = str2 + 1;
        const text1 = `_${closure_1_355.identifierPrefix}`;
        stateNode.autoName = `${`_${closure_1_355.identifierPrefix}`}t_${str2.toString(32)}_`;
      }
    } else if (arg0.subtreeFlags & 9270) {
      let sibling = arg0.child;
      if (null < sibling) {
        do {
          let tmp3 = closure_1_313;
          let tmp4 = closure_1_313(sibling, arg1);
          sibling = sibling.sibling;
        } while (null < sibling);
      }
    } else {
      closure_1_297(arg0, false);
    }
  }
}
