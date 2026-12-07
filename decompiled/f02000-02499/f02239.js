function commitLayoutEffectOnFiber(arg0, arg1, arg2) {
  let tmp33;
  let tmp34;
  let tmp37;
  let tmp42;
  let tmp64;
  const flags = arg2.flags;
  switch (arg2.tag) {
    case 0:
    {
      closure_1_314(arg0, arg2);
      tmp64 = flags & 4;
      if (tmp64) {
        closure_1_271(5, arg2);
      }
      break;
    }
    case 1:
    {
      closure_1_314(arg0, arg2);
      if (flags & 4) {
        const stateNode2 = arg2.stateNode;
        if (null >= arg1) {
          stateNode2.componentDidMount();
        } else {
          stateNode2.componentDidUpdate(closure_1_246(arg2.type, arg1.memoizedProps), arg1.memoizedState, stateNode2.__reactInternalSnapshotBeforeUpdate);
        }
      }
      while (true) {
        let num29 = 64;
        if (!(flags & 64)) {
          break;
        } else {
          let tmp58 = closure_1_273;
          let tmp59 = closure_1_273(arg2);
          break;
        }
        let num30 = 512;
        if (flags & 512) {
          let tmp60 = closure_1_275;
          let tmp61 = closure_1_275(arg2, arg2.return);
        }
      }
      break;
    }
    case 2:
    {
      closure_1_314(arg0, arg2);
      break;
    }
    case 3:
    {
      closure_1_314(arg0, arg2);
      if (flags & 64) {
        const updateQueue = arg2.updateQueue;
        if (null < updateQueue) {
          let stateNode1 = null;
          if (null < arg2.child) {
            const tag = arg2.child.tag;
            if (27 < tag) {
              if (5 < tag) {
                stateNode1 = null;
                if (1 >= tag) {
                  stateNode1 = arg2.child.stateNode;
                }
              }
            }
            stateNode1 = closure_1_434(arg2.child.stateNode);
          }
          closure_1_184(updateQueue, stateNode1);
        }
      }
      break;
    }
    case 4:
    {
      closure_1_314(arg0, arg2);
      break;
    }
    case 5:
    {
      let memoizedProps;
      let stateNode;
      let type;
      closure_1_314(arg0, arg2);
      if (null >= arg1) {
        tmp33 = flags & 4;
        if (tmp33) {
          closure_1_283(arg2);
        } else {
          tmp34 = flags & 64;
          if (tmp34) {
            ({ type, memoizedProps, stateNode } = arg2);
            closure_1_409(0, 0, 0, 0);
            tmp37 = __exception;
            closure_1_395(arg2, arg2.return, tmp37);
          }
        }
      }
      tmp42 = flags & 512;
      if (tmp42) {
        closure_1_275(arg2, arg2.return);
      }
      break;
    }
    case 6:
    {
      closure_1_314(arg0, arg2);
      break;
    }
    case 7:
    {
      if (flags & 512) {
        closure_1_275(arg2, arg2.return);
      }
      break;
    }
    case 8:
    {
      closure_1_314(arg0, arg2);
      break;
    }
    case 9:
    {
      closure_1_314(arg0, arg2);
      break;
    }
    case 10:
    {
      closure_1_314(arg0, arg2);
      break;
    }
    case 11:
    {
      closure_1_314(arg0, arg2);
      tmp64 = flags & 4;
      if (tmp64) {
        closure_1_271(5, arg2);
      }
      break;
    }
    case 12:
    {
      closure_1_314(arg0, arg2);
      break;
    }
    case 13:
    {
      closure_1_314(arg0, arg2);
      if (flags & 64) {
        const memoizedState = arg2.memoizedState;
        let tmp21 = null !== memoizedState;
        if (tmp21) {
          tmp21 = null !== memoizedState.dehydrated;
        }
        if (tmp21) {
          closure_1_398.bind(null, arg2);
          closure_1_409();
          closure_1_314(arg0, arg2);
        }
      }
      break;
    }
    case 14:
    {
      closure_1_314(arg0, arg2);
      break;
    }
    case 15:
    {
      closure_1_314(arg0, arg2);
      tmp64 = flags & 4;
      if (tmp64) {
        closure_1_271(5, arg2);
      }
      break;
    }
    case 16:
    {
      closure_1_314(arg0, arg2);
      break;
    }
    case 17:
    {
      closure_1_314(arg0, arg2);
      break;
    }
    case 18:
    {
      closure_1_314(arg0, arg2);
      break;
    }
    case 19:
    {
      closure_1_314(arg0, arg2);
      break;
    }
    case 20:
    {
      closure_1_314(arg0, arg2);
      break;
    }
    case 21:
    {
      closure_1_314(arg0, arg2);
      break;
    }
    case 22:
    {
      if (0 < (arg2.mode & 1)) {
        let tmp10 = null !== arg2.memoizedState;
        if (!tmp10) {
          tmp10 = closure_1_298;
        }
        if (!tmp10) {
          let tmp11 = null !== arg1;
          if (tmp11) {
            tmp11 = null !== arg1.memoizedState;
          }
          if (!tmp11) {
            tmp11 = closure_1_299;
          }
          const tmp13 = closure_1_299;
          closure_1_298 = tmp10;
          closure_1_299 = tmp11;
          if (tmp11) {
            if (!tmp13) {
              let num8 = 0;
              if (0 < (arg2.subtreeFlags & 8772)) {
                num8 = 1;
              }
              closure_1_316(arg0, arg2, num8);
            }
            closure_1_298 = tmp12;
            closure_1_299 = tmp13;
          }
          closure_1_314(arg0, arg2);
        }
      } else {
        closure_1_314(arg0, arg2);
      }
      break;
    }
    case 23:
    {
      closure_1_314(arg0, arg2);
      break;
    }
    case 24:
    {
      closure_1_314(arg0, arg2);
      break;
    }
    case 25:
    {
      closure_1_314(arg0, arg2);
      break;
    }
    case 26:
    {
      let memoizedProps;
      let stateNode;
      let type;
      closure_1_314(arg0, arg2);
      if (null >= arg1) {
        tmp33 = flags & 4;
        if (tmp33) {
          closure_1_283(arg2);
        } else {
          tmp34 = flags & 64;
          if (tmp34) {
            ({ type, memoizedProps, stateNode } = arg2);
            closure_1_409(0, 0, 0, 0);
            tmp37 = __exception;
            closure_1_395(arg2, arg2.return, tmp37);
          }
        }
      }
      tmp42 = flags & 512;
      if (tmp42) {
        closure_1_275(arg2, arg2.return);
      }
      break;
    }
    case 27:
    {
      let memoizedProps;
      let stateNode;
      let type;
      closure_1_314(arg0, arg2);
      if (null >= arg1) {
        tmp33 = flags & 4;
        if (tmp33) {
          closure_1_283(arg2);
        } else {
          tmp34 = flags & 64;
          if (tmp34) {
            ({ type, memoizedProps, stateNode } = arg2);
            closure_1_409(0, 0, 0, 0);
            tmp37 = __exception;
            closure_1_395(arg2, arg2.return, tmp37);
          }
        }
      }
      tmp42 = flags & 512;
      if (tmp42) {
        closure_1_275(arg2, arg2.return);
      }
      break;
    }
    case 28:
    {
      closure_1_314(arg0, arg2);
      break;
    }
    case 29:
    {
      closure_1_314(arg0, arg2);
      break;
    }
    case 30:
    {
      closure_1_314(arg0, arg2);
      if (flags & 512) {
        closure_1_275(arg2, arg2.return);
      }
      break;
    }
    case 31:
    {
      break;
    }
    default:
    {
      closure_1_314(arg0, arg2);
      break;
    }
  }
}
