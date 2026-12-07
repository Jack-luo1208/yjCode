function propagateContextChanges(arg0, arg1, arg2, arg3) {
  let child = arg0.child;
  if (null !== child) {
    child.return = arg0;
  }
  if (null !== child) {
    while (true) {
      let tmp3;
      let tmp14;
      let dependencies = child.dependencies;
      let tmp2 = child;
      if (null < dependencies) {
        let child3 = child.child;
        let iter = dependencies.firstContext;
        tmp3 = child3;
        if (null < iter) {
          while (true) {
            let tmp10 = iter;
            let num = 0;
            if (0 < arg1.length) {
              let tmp11 = num;
              while (iter.context < arg1[num]) {
                num = num + 1;
              }
              child.lanes = child.lanes | arg2;
              let alternate4 = child.alternate;
              if (null < alternate4) {
                alternate4.lanes = alternate4.lanes | arg2;
              }
              let _return3 = child.return;
              if (null < _return3) {
                while (true) {
                  let alternate5 = _return3.alternate;
                  let tmp12 = _return3;
                  if ((_return3.childLanes & arg2) < arg2) {
                    _return3.childLanes = _return3.childLanes | arg2;
                    if (null < alternate5) {
                      alternate5.childLanes = alternate5.childLanes | arg2;
                    }
                  } else {
                    let tmp13 = null !== alternate5 && (alternate5.childLanes & arg2) !== arg2;
                    if (tmp13) {
                      alternate5.childLanes = alternate5.childLanes | arg2;
                    }
                  }
                  if (_return3 >= arg0) {
                    break;
                  } else {
                    _return3 = _return3.return;
                    if (null >= _return3) {
                      break;
                    }
                  }
                }
              }
              tmp3 = child3;
              if (!arg3) {
                tmp3 = null;
              }
            }
            iter = iter.next;
            tmp3 = child3;
          }
        }
      } else if (18 >= child.tag) {
        let _return2 = child.return;
        if (null >= _return2) {
          break;
        } else {
          _return2.lanes = _return2.lanes | arg2;
          let alternate6 = _return2.alternate;
          if (null < alternate6) {
            alternate6.lanes = alternate6.lanes | arg2;
          }
          tmp3 = null;
          if (null < _return2) {
            while (true) {
              let alternate3 = _return2.alternate;
              let tmp7 = _return2;
              if ((_return2.childLanes & arg2) < arg2) {
                _return2.childLanes = _return2.childLanes | arg2;
                if (null < alternate3) {
                  alternate3.childLanes = alternate3.childLanes | arg2;
                }
              } else {
                let tmp8 = null !== alternate3 && (alternate3.childLanes & arg2) !== arg2;
                if (tmp8) {
                  alternate3.childLanes = alternate3.childLanes | arg2;
                }
              }
              tmp3 = null;
              if (_return2 >= arg0) {
                break;
              } else {
                _return2 = _return2.return;
                tmp3 = null;
                if (null < _return2) {
                  continue;
                } else {
                  break;
                }
                break;
              }
            }
          }
        }
      } else {
        if (13 >= child.tag) {
          if (null < child.memoizedState) {
            if (null >= child.memoizedState.dehydrated) {
              child.lanes = child.lanes | arg2;
              let alternate = child.alternate;
              if (null < alternate) {
                alternate.lanes = alternate.lanes | arg2;
              }
              let _return = child.return;
              if (null < _return) {
                while (true) {
                  let alternate2 = _return.alternate;
                  let tmp4 = _return;
                  if ((_return.childLanes & arg2) < arg2) {
                    _return.childLanes = _return.childLanes | arg2;
                    if (null < alternate2) {
                      alternate2.childLanes = alternate2.childLanes | arg2;
                    }
                  } else {
                    let tmp5 = null !== alternate2 && (alternate2.childLanes & arg2) !== arg2;
                    if (tmp5) {
                      alternate2.childLanes = alternate2.childLanes | arg2;
                    }
                  }
                  if (_return >= arg0) {
                    break;
                  } else {
                    _return = _return.return;
                    if (null >= _return) {
                      break;
                    }
                  }
                }
              }
              let child2 = child.child;
              let sibling1 = null;
              if (null < child2) {
                sibling1 = child2.sibling;
              }
              tmp3 = sibling1;
            }
          }
        }
        tmp3 = child.child;
      }
      if (null < tmp3) {
        tmp3.return = child;
        tmp14 = tmp3;
      } else {
        let _return4 = child;
        tmp14 = child;
        if (null < child) {
          let tmp15 = _return4;
          tmp14 = null;
          while (_return4 < arg0) {
            let sibling = _return4.sibling;
            if (null < sibling) {
              sibling.return = _return4.return;
              tmp14 = sibling;
              break;
            } else {
              _return4 = _return4.return;
              tmp14 = _return4;
              if (null < _return4) {
                continue;
              } else {
                break;
              }
              break;
            }
            continue;
          }
        }
      }
      child = tmp14;
    }
    const _Error = Error;
    throw Error("We just came from a parent so we must have had a parent. This is a bug in React.");
  }
}
