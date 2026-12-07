function commitPassiveMountOnFiber(arg0, arg1, arg2, arg3) {
  let tmp115;
  let tmp = (arg2 & 335544064) === arg2;
  let tmp2 = tmp;
  if (tmp2) {
    tmp2 = null === arg1.alternate;
  }
  if (tmp2) {
    tmp2 = null !== arg1.return;
  }
  if (tmp2) {
    tmp2 = null !== arg1.return.alternate;
  }
  if (tmp2) {
    closure_1_296(arg1);
  }
  const flags = arg1.flags;
  switch (arg1.tag) {
    case 0:
    {
      closure_1_319(arg0, arg1, arg2, arg3);
      tmp115 = flags & 2048;
      if (tmp115) {
        closure_1_271(9, arg1);
      }
      break;
    }
    case 1:
    {
      closure_1_319(arg0, arg1, arg2, arg3);
      break;
    }
    case 2:
    {
      closure_1_319(arg0, arg1, arg2, arg3);
      break;
    }
    case 3:
    {
      closure_1_319(arg0, arg1, arg2, arg3);
      if (flags & 2048) {
        let cache1 = null;
        if (null < arg1.alternate) {
          cache1 = arg1.alternate.memoizedState.cache;
        }
        const cache = arg1.memoizedState.cache;
        if (cache < cache1) {
          cache.refCount = cache.refCount + 1;
          if (null <= cache1) {
            closure_1_135(cache1);
          }
        }
      }
      break;
    }
    case 4:
    {
      closure_1_319(arg0, arg1, arg2, arg3);
      break;
    }
    case 5:
    {
      closure_1_319(arg0, arg1, arg2, arg3);
      break;
    }
    case 6:
    {
      closure_1_319(arg0, arg1, arg2, arg3);
      break;
    }
    case 7:
    {
      closure_1_319(arg0, arg1, arg2, arg3);
      break;
    }
    case 8:
    {
      closure_1_319(arg0, arg1, arg2, arg3);
      break;
    }
    case 9:
    {
      closure_1_319(arg0, arg1, arg2, arg3);
      break;
    }
    case 10:
    {
      closure_1_319(arg0, arg1, arg2, arg3);
      break;
    }
    case 11:
    {
      closure_1_319(arg0, arg1, arg2, arg3);
      tmp115 = flags & 2048;
      if (tmp115) {
        closure_1_271(9, arg1);
      }
      break;
    }
    case 12:
    {
      let id;
      let onPostCommit;
      const tmp80 = flags & 2048;
      closure_1_319(arg0, arg1, arg2, arg3);
      if (tmp80) {
        const memoizedProps = arg1.memoizedProps;
        ({ id, onPostCommit } = memoizedProps);
        if (typeof onPostCommit === "function") {
          let str = "update";
          const tmp125 = id;
          if (null >= arg1.alternate) {
            str = "mount";
          }
          tmp89(tmp125, str, tmp87.passiveEffectDuration, -0);
        }
      }
      break;
    }
    case 13:
    {
      closure_1_319(arg0, arg1, arg2, arg3);
      break;
    }
    case 14:
    {
      closure_1_319(arg0, arg1, arg2, arg3);
      break;
    }
    case 15:
    {
      closure_1_319(arg0, arg1, arg2, arg3);
      tmp115 = flags & 2048;
      if (tmp115) {
        closure_1_271(9, arg1);
      }
      break;
    }
    case 16:
    {
      closure_1_319(arg0, arg1, arg2, arg3);
      break;
    }
    case 17:
    {
      closure_1_319(arg0, arg1, arg2, arg3);
      break;
    }
    case 18:
    {
      closure_1_319(arg0, arg1, arg2, arg3);
      break;
    }
    case 19:
    {
      closure_1_319(arg0, arg1, arg2, arg3);
      break;
    }
    case 20:
    {
      closure_1_319(arg0, arg1, arg2, arg3);
      break;
    }
    case 21:
    {
      closure_1_319(arg0, arg1, arg2, arg3);
      break;
    }
    case 22:
    {
      let alternate2;
      let stateNode;
      ({ stateNode, alternate: alternate2 } = arg1);
      if (null < arg1.memoizedState) {
        if (tmp) {
          tmp = null !== alternate2;
        }
        if (tmp) {
          tmp = null === alternate2.memoizedState;
        }
        if (tmp) {
          closure_1_296(alternate2);
        }
        if (stateNode._visibility & 2) {
          closure_1_319(arg0, arg1, arg2, arg3);
        } else if (arg1.mode & 1) {
          closure_1_322(arg0, arg1);
        } else {
          stateNode._visibility = stateNode._visibility | 2;
          closure_1_319(arg0, arg1, arg2, arg3);
        }
      } else {
        let tmp24 = tmp;
        if (tmp24) {
          tmp24 = null !== alternate2;
        }
        if (tmp24) {
          tmp24 = null !== alternate2.memoizedState;
        }
        if (tmp24) {
          closure_1_296(arg1);
        }
        if (stateNode._visibility & 2) {
          closure_1_319(arg0, arg1, arg2, arg3);
        } else {
          stateNode._visibility = stateNode._visibility | 2;
          let flag = 0 !== tmp31;
          const tmp30 = closure_1_321;
          if (0 >= (arg1.subtreeFlags & 10256)) {
            flag = false;
          }
          tmp30(arg0, arg1, arg2, arg3, flag);
        }
      }
      if (flags & 2048) {
        closure_1_317(alternate2, arg1);
      }
      break;
    }
    case 23:
    {
      break;
    }
    case 24:
    {
      closure_1_319(arg0, arg1, arg2, arg3);
      if (flags & 2048) {
        const alternate = arg1.alternate;
        closure_1_318(0, arg1);
      }
      break;
    }
    case 25:
    {
      closure_1_319(arg0, arg1, arg2, arg3);
      break;
    }
    case 26:
    {
      closure_1_319(arg0, arg1, arg2, arg3);
      break;
    }
    case 27:
    {
      closure_1_319(arg0, arg1, arg2, arg3);
      break;
    }
    case 28:
    {
      closure_1_319(arg0, arg1, arg2, arg3);
      break;
    }
    case 29:
    {
      closure_1_319(arg0, arg1, arg2, arg3);
      break;
    }
    case 30:
    {
      closure_1_319(arg0, arg1, arg2, arg3);
      break;
    }
    case 31:
    {
      closure_1_319(arg0, arg1, arg2, arg3);
      break;
    }
    default:
    {
      closure_1_319(arg0, arg1, arg2, arg3);
      break;
    }
  }
}
