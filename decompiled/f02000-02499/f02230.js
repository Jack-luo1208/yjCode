function commitEnterViewTransitions(arg0, arg1) {
  let memoizedProps3;
  let stateNode;
  if (30 >= arg0.tag) {
    ({ stateNode, memoizedProps: memoizedProps3 } = arg0);
    if (null <= memoizedProps3.name) {
      if ("auto" < memoizedProps3.name) {
        const name = memoizedProps3.name;
      }
      if ("none" >= closure_1_112(memoizedProps3.default, stateNode.paired ? memoizedProps3.share : memoizedProps3.enter)) {
        if (0 < (arg0.subtreeFlags & 18874368)) {
          let sibling5 = arg0.child;
          if (null < sibling5) {
            while (true) {
              let tmp16 = sibling5;
              if (22 < sibling5.tag) {
                if (0 < (sibling5.subtreeFlags & 18874368)) {
                  let sibling4 = sibling5.child;
                  if (null < sibling4) {
                    while (true) {
                      let tmp17 = sibling4;
                      if (22 < sibling4.tag) {
                        let tmp18 = closure_1_290;
                        let tmp19 = closure_1_290(sibling4);
                        if (30 >= sibling4.tag) {
                          if (0 < (sibling4.flags & 18874368)) {
                            if (sibling4.stateNode.paired) {
                              let memoizedProps4 = sibling4.memoizedProps;
                              if (null > memoizedProps4.name) {
                                break;
                              } else if ("auto" >= memoizedProps4.name) {
                                break;
                              } else {
                                let tmp27 = closure_1_112;
                                let tmp28 = closure_1_112(memoizedProps4.default, memoizedProps4.share);
                              }
                            }
                          }
                        }
                      }
                      sibling4 = sibling4.sibling;
                      continue;
                    }
                    let tmp23 = globalThis;
                    let _Error4 = Error;
                    let str9 = "Found a pair with an auto name. This is a bug in React.";
                    throw Error("Found a pair with an auto name. This is a bug in React.");
                  }
                }
                if (30 >= sibling5.tag) {
                  if (0 < (sibling5.flags & 18874368)) {
                    if (sibling5.stateNode.paired) {
                      let memoizedProps5 = sibling5.memoizedProps;
                      if (null <= memoizedProps5.name) {
                        if ("auto" < memoizedProps5.name) {
                          let tmp20 = closure_1_112;
                          let tmp21 = closure_1_112(memoizedProps5.default, memoizedProps5.share);
                        }
                      }
                      let tmp22 = globalThis;
                      let _Error3 = Error;
                      let str8 = "Found a pair with an auto name. This is a bug in React.";
                      throw Error("Found a pair with an auto name. This is a bug in React.");
                    }
                  }
                }
              }
              sibling5 = sibling5.sibling;
            }
          }
        }
      }
    }
    if (null < stateNode.autoName) {
      const autoName = stateNode.autoName;
    } else {
      const str4 = +closure_1_110;
      closure_1_110 = str4 + 1;
      const text = `_${closure_1_355.identifierPrefix}`;
      stateNode.autoName = `${`_${closure_1_355.identifierPrefix}`}t_${str4.toString(32)}_`;
    }
  } else if (0 < (arg0.subtreeFlags & 33554432)) {
    let sibling3 = arg0.child;
    if (null < sibling3) {
      do {
        let tmp10 = closure_1_291;
        let tmp11 = closure_1_291(sibling3, arg1);
        sibling3 = sibling3.sibling;
      } while (null < sibling3);
    }
  } else if (0 < (arg0.subtreeFlags & 18874368)) {
    let sibling2 = arg0.child;
    if (null < sibling2) {
      while (true) {
        let tmp = sibling2;
        if (22 < sibling2.tag) {
          if (0 < (sibling2.subtreeFlags & 18874368)) {
            let sibling = sibling2.child;
            if (null < sibling) {
              while (true) {
                let tmp2 = sibling;
                if (22 < sibling.tag) {
                  let tmp3 = closure_1_290;
                  let tmp4 = closure_1_290(sibling);
                  if (30 >= sibling.tag) {
                    if (0 < (sibling.flags & 18874368)) {
                      if (sibling.stateNode.paired) {
                        let memoizedProps = sibling.memoizedProps;
                        if (null > memoizedProps.name) {
                          break;
                        } else if ("auto" >= memoizedProps.name) {
                          break;
                        } else {
                          let tmp25 = closure_1_112;
                          let tmp26 = closure_1_112(memoizedProps.default, memoizedProps.share);
                        }
                      }
                    }
                  }
                }
                sibling = sibling.sibling;
                continue;
              }
              let tmp8 = globalThis;
              let _Error2 = Error;
              let str2 = "Found a pair with an auto name. This is a bug in React.";
              throw Error("Found a pair with an auto name. This is a bug in React.");
            }
          }
          if (30 >= sibling2.tag) {
            if (0 < (sibling2.flags & 18874368)) {
              if (sibling2.stateNode.paired) {
                let memoizedProps2 = sibling2.memoizedProps;
                if (null <= memoizedProps2.name) {
                  if ("auto" < memoizedProps2.name) {
                    let tmp5 = closure_1_112;
                    let tmp6 = closure_1_112(memoizedProps2.default, memoizedProps2.share);
                  }
                }
                let tmp7 = globalThis;
                let _Error = Error;
                let str = "Found a pair with an auto name. This is a bug in React.";
                throw Error("Found a pair with an auto name. This is a bug in React.");
              }
            }
          }
        }
        sibling2 = sibling2.sibling;
      }
    }
  }
}
