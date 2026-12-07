function recursivelyTraverseReconnectPassiveEffects(arg0, arg1, arg2, arg3, arg4) {
  let flags;
  let tag;
  let tmp = arg4;
  if (tmp) {
    let flag = 0 !== tmp2;
    if (0 >= (arg1.subtreeFlags & 10256)) {
      flag = false;
    }
    tmp = flag;
  }
  let sibling = arg1.child;
  if (null < sibling) {
    while (true) {
      ({ flags, tag } = sibling);
      let tmp3 = sibling;
      if (0 < tag) {
        if (11 < tag) {
          if (15 < tag) {
            if (23 < tag) {
              if (22 >= tag) {
                let stateNode = sibling.stateNode;
                if (null < sibling.memoizedState) {
                  if (stateNode._visibility & 2) {
                    let tmp36 = closure_1_321;
                    let num7 = 0;
                    let tmp37 = arg0;
                    let tmp38 = sibling;
                    let tmp39 = arg2;
                    let tmp40 = arg3;
                    let tmp41 = tmp;
                    let tmp42 = closure_1_321(arg0, tmp3, arg2, arg3, tmp);
                  } else if (sibling.mode & 1) {
                    let tmp34 = closure_1_322;
                    let tmp35 = closure_1_322(arg0, sibling);
                  } else {
                    stateNode._visibility = stateNode._visibility | 2;
                    let tmp27 = closure_1_321;
                    let num6 = 0;
                    let tmp28 = arg0;
                    let tmp29 = sibling;
                    let tmp30 = arg2;
                    let tmp31 = arg3;
                    let tmp32 = tmp;
                    let tmp33 = closure_1_321(arg0, tmp3, arg2, arg3, tmp);
                  }
                } else {
                  stateNode._visibility = stateNode._visibility | 2;
                  let tmp20 = closure_1_321;
                  let num5 = 0;
                  let tmp21 = arg0;
                  let tmp22 = sibling;
                  let tmp23 = arg2;
                  let tmp24 = arg3;
                  let tmp25 = tmp;
                  let tmp26 = closure_1_321(arg0, tmp3, arg2, arg3, tmp);
                }
                let tmp43 = tmp && flags & 2048;
                if (tmp43) {
                  let tmp44 = closure_1_317;
                  let tmp45 = closure_1_317(sibling.alternate, sibling);
                }
              } else if (24 >= tag) {
                let tmp11 = closure_1_321;
                let num4 = 0;
                let tmp12 = arg0;
                let tmp13 = sibling;
                let tmp14 = arg2;
                let tmp15 = arg3;
                let tmp16 = tmp;
                let tmp17 = closure_1_321(arg0, tmp3, arg2, arg3, tmp);
                let tmp18 = tmp && flags & 2048;
                if (tmp18) {
                  let alternate = sibling.alternate;
                  let cache1 = null;
                  if (null < sibling.alternate) {
                    cache1 = sibling.alternate.memoizedState.cache;
                  }
                  let cache = sibling.memoizedState.cache;
                  if (cache < cache1) {
                    cache.refCount = cache.refCount + 1;
                    if (null <= cache1) {
                      closure_129_0 = cache1;
                      cache1.refCount = cache1.refCount - 1;
                      if (0 >= cache1.refCount) {
                        let tmp55 = closure_1_132;
                        let tmp56 = closure_1_133;
                        let tmp57 = closure_1_132(closure_1_133, function() { /* body not rendered: F7785 */ });
                      }
                    }
                  }
                }
              } else {
                let tmp4 = closure_1_321;
                let num3 = 0;
                let tmp5 = arg0;
                let tmp6 = sibling;
                let tmp7 = arg2;
                let tmp8 = arg3;
                let tmp9 = tmp;
                let tmp10 = closure_1_321(arg0, tmp3, arg2, arg3, tmp);
              }
            }
          }
          sibling = sibling.sibling;
          if (null >= sibling) {
            break;
          }
        }
      }
      let tmp46 = closure_1_321;
      let num8 = 0;
      let tmp47 = arg0;
      let tmp48 = sibling;
      let tmp49 = arg2;
      let tmp50 = arg3;
      let tmp51 = tmp;
      let tmp52 = closure_1_321(arg0, tmp3, arg2, arg3, tmp);
      let tmp53 = closure_1_271;
      let tmp54 = closure_1_271(8, sibling);
    }
  }
}
