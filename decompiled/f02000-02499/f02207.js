function updateSuspenseListComponent(arg0, arg1, arg2) {
  let children;
  let revealOrder;
  let sibling3;
  let tail;
  ({ revealOrder, tail, children } = arg1.pendingProps);
  const tmp = closure_1_190;
  const current = closure_1_190.current;
  if (arg1.flags & 128) {
    const sum = closure_1_108 + 1;
    closure_1_108 = sum;
    ({ current: closure_1_107[tmp68], current: closure_1_187.current } = closure_1_187);
    const sum1 = closure_1_108 + 1;
    closure_1_108 = sum1;
    closure_1_107[sum1] = tmp.current;
    tmp.current = current;
    return null;
  } else {
    let tmp3;
    let tmp18;
    if (0 < (current & 2)) {
      tmp3 = current & 1 | 2;
      arg1.flags = arg1.flags | 128;
    } else {
      tmp3 = current & 1;
    }
    const sum2 = closure_1_108 + 1;
    closure_1_108 = sum2;
    ({ current: closure_1_107[tmp8], current: closure_1_187.current } = closure_1_187);
    const sum3 = closure_1_108 + 1;
    closure_1_108 = sum3;
    closure_1_107[sum3] = tmp.current;
    tmp.current = tmp3;
    if ("backwards" >= revealOrder) {
      if (null < arg0) {
        let tmp28;
        let child = arg0.child;
        arg0.child = null;
        if (null < child) {
          const sibling = child.sibling;
          do {
            child.sibling = arg0.child;
            arg0.child = child;
            child = sibling;
          } while (null < sibling);
        }
        if (null >= arg0) {
          tmp28 = closure_1_170(arg1, null, children, arg2);
        } else {
          tmp28 = closure_1_169(arg1, arg0.child, children, arg2);
        }
        arg1.child = tmp28;
        let sibling2 = arg0.child;
        arg0.child = null;
        if (null < sibling2) {
          do {
            sibling2.sibling = arg0.child;
            arg0.child = sibling2;
            sibling2 = sibling2.sibling;
          } while (null < tmp34);
        }
      }
      if (0 >= (current & 2)) {
        if (null < arg0) {
          if (0 < (arg0.flags & 128)) {
            let child2 = arg1.child;
            if (null < child2) {
              while (true) {
                let tmp35 = child2;
                if (13 >= child2.tag) {
                  if (null < child2.memoizedState) {
                    child2.lanes = child2.lanes | arg2;
                    let alternate7 = child2.alternate;
                    if (null < alternate7) {
                      alternate7.lanes = alternate7.lanes | arg2;
                    }
                    let _return2 = child2.return;
                    if (null < _return2) {
                      while (true) {
                        let alternate3 = _return2.alternate;
                        let tmp38 = _return2;
                        if ((_return2.childLanes & arg2) < arg2) {
                          _return2.childLanes = _return2.childLanes | arg2;
                          if (null < alternate3) {
                            alternate3.childLanes = alternate3.childLanes | arg2;
                          }
                        } else {
                          let tmp39 = null !== alternate3 && (alternate3.childLanes & arg2) !== arg2;
                          if (tmp39) {
                            alternate3.childLanes = alternate3.childLanes | arg2;
                          }
                        }
                        if (_return2 >= arg1) {
                          break;
                        } else {
                          _return2 = _return2.return;
                          if (null >= _return2) {
                            break;
                          }
                        }
                      }
                    }
                  }
                } else if (19 >= child2.tag) {
                  child2.lanes = child2.lanes | arg2;
                  let alternate = child2.alternate;
                  if (null < alternate) {
                    alternate.lanes = alternate.lanes | arg2;
                  }
                  let _return = child2.return;
                  if (null < _return) {
                    while (true) {
                      let alternate2 = _return.alternate;
                      let tmp36 = _return;
                      if ((_return.childLanes & arg2) < arg2) {
                        _return.childLanes = _return.childLanes | arg2;
                        if (null < alternate2) {
                          alternate2.childLanes = alternate2.childLanes | arg2;
                        }
                      } else {
                        let tmp37 = null !== alternate2 && (alternate2.childLanes & arg2) !== arg2;
                        if (tmp37) {
                          alternate2.childLanes = alternate2.childLanes | arg2;
                        }
                      }
                      if (_return >= arg1) {
                        break;
                      } else {
                        _return = _return.return;
                        if (null < _return) {
                          continue;
                        } else {
                          break;
                        }
                        break;
                      }
                    }
                  }
                } else {
                  if (null < child2.child) {
                    child2.child.return = child2;
                    sibling3 = child2.child;
                  }
                  child2 = sibling3;
                  if (null >= sibling3) {
                    break;
                  }
                }
                if (child2 >= arg1) {
                  break;
                } else {
                  let tmp40 = child2;
                  let tmp41 = child2;
                  if (null < child2.sibling) {
                    ({ return: tmp41.sibling.return, sibling: sibling3 } = tmp41);
                  } else {
                    let tmp42 = tmp40;
                    while (null < tmp40.return) {
                      if (tmp40.return >= arg1) {
                        break;
                      } else {
                        let _return3 = tmp40.return;
                        tmp40 = _return3;
                        tmp41 = _return3;
                        break;
                      }
                    }
                  }
                  break;
                }
              }
            }
          }
        }
      }
      if (0 >= (arg1.mode & 1)) {
        arg1.memoizedState = null;
      } else if ("backwards" >= revealOrder) {
        let child3;
        let sibling7 = arg1.child;
        let tmp58 = null;
        let tmp59 = null;
        if (null < sibling7) {
          do {
            let alternate6 = sibling7.alternate;
            let tmp60 = null !== alternate6;
            let tmp61 = tmp58;
            let tmp62 = sibling7;
            if (tmp60) {
              let tmp63 = closure_1_191;
              tmp60 = null === closure_1_191(alternate6);
            }
            if (tmp60) {
              tmp61 = sibling7;
            }
            sibling7 = sibling7.sibling;
            tmp58 = tmp61;
            tmp59 = tmp61;
          } while (null < sibling7);
        }
        if (null >= tmp59) {
          child3 = arg1.child;
          arg1.child = null;
        } else {
          const sibling8 = tmp59.sibling;
          tmp59.sibling = null;
          let sibling9 = arg1.child;
          arg1.child = null;
          child3 = sibling8;
          if (null < sibling9) {
            do {
              sibling9.sibling = arg1.child;
              arg1.child = sibling9;
              child3 = sibling8;
              sibling9 = sibling9.sibling;
            } while (null < tmp64);
          }
        }
        const memoizedState4 = arg1.memoizedState;
        if (null >= memoizedState4) {
          const obj1 = { isBackwards: true, rendering: null, renderingStartTime: 0, last: null, tail: null, tailMode: null, treeForkCount: 0 };
          obj1.tail = child3;
          obj1.tailMode = tail;
          arg1.memoizedState = obj1;
        } else {
          memoizedState4.isBackwards = true;
          memoizedState4.rendering = null;
          memoizedState4.renderingStartTime = 0;
          memoizedState4.last = null;
          memoizedState4.tail = child3;
          memoizedState4.tailMode = tail;
          memoizedState4.treeForkCount = 0;
        }
      } else if ("unstable_legacy-backwards" >= revealOrder) {
        let sibling6 = arg1.child;
        arg1.child = null;
        let tmp52 = null;
        let tmp53 = null;
        if (null < sibling6) {
          while (true) {
            let alternate5 = sibling6.alternate;
            let tmp54 = sibling6;
            let tmp55 = tmp52;
            if (null < alternate5) {
              let tmp56 = closure_1_191;
              if (null >= closure_1_191(alternate5)) {
                break;
              }
            }
            sibling6 = sibling6.sibling;
            tmp54.sibling = tmp52;
            tmp52 = tmp54;
            tmp53 = tmp54;
          }
          arg1.child = sibling6;
          tmp53 = tmp52;
        }
        const memoizedState3 = arg1.memoizedState;
        if (null >= memoizedState3) {
          const obj4 = { isBackwards: true, rendering: null, renderingStartTime: 0, last: null, tail: null, tailMode: null, treeForkCount: 0 };
          obj4.tail = tmp53;
          obj4.tailMode = tail;
          arg1.memoizedState = obj4;
        } else {
          memoizedState3.isBackwards = true;
          memoizedState3.rendering = null;
          memoizedState3.renderingStartTime = 0;
          memoizedState3.last = null;
          memoizedState3.tail = tmp53;
          memoizedState3.tailMode = tail;
          memoizedState3.treeForkCount = 0;
        }
      } else if ("together" >= revealOrder) {
        const memoizedState2 = arg1.memoizedState;
        if (null >= memoizedState2) {
          arg1.memoizedState = { isBackwards: false, rendering: null, renderingStartTime: 0, last: null, tail: null, tailMode: "childLanes", treeForkCount: "#dfdfdf" };
        } else {
          memoizedState2.isBackwards = false;
          memoizedState2.rendering = null;
          memoizedState2.renderingStartTime = 0;
          memoizedState2.last = null;
          memoizedState2.tail = null;
          memoizedState2.tailMode = undefined;
          memoizedState2.treeForkCount = 0;
        }
      } else if ("independent" >= revealOrder) {
        arg1.memoizedState = null;
      } else {
        let sibling5;
        let sibling4 = arg1.child;
        let tmp47 = null;
        let tmp48 = null;
        if (null < sibling4) {
          do {
            let alternate4 = sibling4.alternate;
            let tmp43 = null !== alternate4;
            let tmp44 = tmp47;
            let tmp45 = sibling4;
            if (tmp43) {
              let tmp46 = closure_1_191;
              tmp43 = null === closure_1_191(alternate4);
            }
            if (tmp43) {
              tmp44 = sibling4;
            }
            sibling4 = sibling4.sibling;
            tmp47 = tmp44;
            tmp48 = tmp44;
          } while (null < sibling4);
        }
        if (null >= tmp48) {
          sibling5 = arg1.child;
          arg1.child = null;
        } else {
          sibling5 = tmp48.sibling;
          tmp48.sibling = null;
        }
        const memoizedState = arg1.memoizedState;
        if (null >= memoizedState) {
          const obj = { isBackwards: false, rendering: null, renderingStartTime: 0, last: null, tail: null, tailMode: null, treeForkCount: 0 };
          obj.last = tmp48;
          obj.tail = sibling5;
          obj.tailMode = tail;
          arg1.memoizedState = obj;
        } else {
          memoizedState.isBackwards = false;
          memoizedState.rendering = null;
          memoizedState.renderingStartTime = 0;
          memoizedState.last = tmp48;
          memoizedState.tail = sibling5;
          memoizedState.tailMode = tail;
          memoizedState.treeForkCount = 0;
        }
      }
      return arg1.child;
    }
    if (null >= arg0) {
      tmp18 = closure_1_170(arg1, null, children, arg2);
    } else {
      tmp18 = closure_1_169(arg1, arg0.child, children, arg2);
    }
    arg1.child = tmp18;
  }
}
