function commitMutationEffectsOnFiber(arg0, arg1, arg2) {
  let alternate;
  let events;
  let flags;
  let length;
  let num34;
  let tmp102;
  let tmp105;
  let tmp106;
  let tmp111;
  let tmp85;
  let tmp86;
  let updateQueue6;
  ({ alternate, flags } = arg0);
  switch (arg0.tag) {
    case 0:
    {
      tmp102 = flags & 4;
      if (tmp102) {
        updateQueue6 = arg0.updateQueue;
        events = null;
        if (null < updateQueue6) {
          events = updateQueue6.events;
        }
        if (null < events) {
          num34 = 0;
          tmp105 = 0 < events.length;
          if (tmp105) {
            do {
              tmp106 = events[num34];
              tmp106.ref.impl = tmp106.nextImpl;
              num34 = num34 + 1;
              length = events.length;
            } while (num34 < length);
          }
        }
      }
      closure_1_310(arg1, arg0, arg2);
      closure_1_312(arg0);
      tmp111 = flags & 4;
      if (tmp111) {
        closure_1_272(3, arg0, arg0.return);
        closure_1_271(3, arg0);
        closure_1_272(5, arg0, arg0.return);
      }
      break;
    }
    case 1:
    {
      closure_1_310(arg1, arg0, arg2);
      closure_1_312(arg0);
      if (flags & 512) {
        let tmp95 = closure_1_299;
        if (!tmp95) {
          tmp95 = null === alternate;
        }
        if (!tmp95) {
          closure_1_276(alternate, alternate.return);
        }
      }
      let tmp99 = flags & 64;
      if (tmp99) {
        tmp99 = closure_1_298;
      }
      if (tmp99) {
        const updateQueue5 = arg0.updateQueue;
        if (null < updateQueue5) {
          const callbacks = updateQueue5.callbacks;
          if (null < callbacks) {
            let combined = callbacks;
            const shared = updateQueue5.shared;
            if (null < updateQueue5.shared.hiddenCallbacks) {
              combined = hiddenCallbacks.concat(callbacks);
            }
            shared.hiddenCallbacks = combined;
          }
        }
      }
      break;
    }
    case 2:
    {
      closure_1_310(arg1, arg0, arg2);
      closure_1_312(arg0);
      break;
    }
    case 3:
    {
      closure_1_277 = false;
      closure_1_310(arg1, arg0, arg2);
      closure_1_312(arg0);
      if (flags & 4) {
        closure_1_425(arg1.containerInfo.containerTag, arg1.pendingChildren);
        closure_1_277 = true;
      }
      closure_1_277 = false;
      break;
    }
    case 4:
    {
      const tmp64 = closure_1_278();
      closure_1_310(arg1, arg0, arg2);
      closure_1_312(arg0);
      closure_1_277 = tmp64;
      if (flags & 4) {
        closure_1_285(arg0.stateNode, arg0, arg0.stateNode.pendingChildren);
      }
      break;
    }
    case 5:
    {
      let alternate2;
      let stateNode2;
      closure_1_310(arg1, arg0, arg2);
      closure_1_312(arg0);
      tmp85 = flags & 512;
      if (tmp85) {
        tmp86 = closure_1_299;
        if (!tmp86) {
          tmp86 = null === alternate;
        }
        if (!tmp86) {
          closure_1_276(alternate, alternate.return);
        }
      }
      if (null < arg0.alternate) {
        ({ alternate: alternate2, stateNode: stateNode2 } = arg0);
        alternate2.stateNode = stateNode2;
      }
      break;
    }
    case 6:
    {
      closure_1_310(arg1, arg0, arg2);
      closure_1_312(arg0);
      break;
    }
    case 7:
    {
      if (flags & 512) {
        let tmp = closure_1_299;
        if (!tmp) {
          tmp = null === alternate;
        }
        if (!tmp) {
          closure_1_276(alternate, alternate.return);
        }
      }
      let tmp5 = alternate;
      if (tmp5) {
        tmp5 = null !== alternate.stateNode;
      }
      if (tmp5) {
        alternate.stateNode._fragmentFiber = arg0;
      }
      break;
    }
    case 8:
    {
      closure_1_310(arg1, arg0, arg2);
      closure_1_312(arg0);
      break;
    }
    case 9:
    {
      closure_1_310(arg1, arg0, arg2);
      closure_1_312(arg0);
      break;
    }
    case 10:
    {
      closure_1_310(arg1, arg0, arg2);
      closure_1_312(arg0);
      break;
    }
    case 11:
    {
      tmp102 = flags & 4;
      if (tmp102) {
        updateQueue6 = arg0.updateQueue;
        events = null;
        if (null < updateQueue6) {
          events = updateQueue6.events;
        }
        if (null < events) {
          num34 = 0;
          tmp105 = 0 < events.length;
          if (tmp105) {
            do {
              tmp106 = events[num34];
              tmp106.ref.impl = tmp106.nextImpl;
              num34 = num34 + 1;
              length = events.length;
            } while (num34 < length);
          }
        }
      }
      closure_1_310(arg1, arg0, arg2);
      closure_1_312(arg0);
      tmp111 = flags & 4;
      if (tmp111) {
        closure_1_272(3, arg0, arg0.return);
        closure_1_271(3, arg0);
        closure_1_272(5, arg0, arg0.return);
      }
      break;
    }
    case 12:
    {
      closure_1_310(arg1, arg0, arg2);
      closure_1_312(arg0);
      break;
    }
    case 13:
    {
      closure_1_310(arg1, arg0, arg2);
      closure_1_312(arg0);
      if (arg0.child.flags & 8192) {
        let tmp50 = null !== alternate;
        if (tmp50) {
          tmp50 = null !== alternate.memoizedState;
        }
        let tmp51 = null === arg0.memoizedState;
        if (!tmp51) {
          tmp51 = tmp50;
        }
        if (!tmp51) {
          closure_1_349 = closure_1_84();
        }
      }
      if (flags & 4) {
        const updateQueue3 = arg0.updateQueue;
        if (null < updateQueue3) {
          arg0.updateQueue = null;
          closure_1_309(arg0, updateQueue3);
        }
      }
      break;
    }
    case 14:
    {
      tmp102 = flags & 4;
      if (tmp102) {
        updateQueue6 = arg0.updateQueue;
        events = null;
        if (null < updateQueue6) {
          events = updateQueue6.events;
        }
        if (null < events) {
          num34 = 0;
          tmp105 = 0 < events.length;
          if (tmp105) {
            do {
              tmp106 = events[num34];
              tmp106.ref.impl = tmp106.nextImpl;
              num34 = num34 + 1;
              length = events.length;
            } while (num34 < length);
          }
        }
      }
      closure_1_310(arg1, arg0, arg2);
      closure_1_312(arg0);
      tmp111 = flags & 4;
      if (tmp111) {
        closure_1_272(3, arg0, arg0.return);
        closure_1_271(3, arg0);
        closure_1_272(5, arg0, arg0.return);
      }
      break;
    }
    case 15:
    {
      tmp102 = flags & 4;
      if (tmp102) {
        updateQueue6 = arg0.updateQueue;
        events = null;
        if (null < updateQueue6) {
          events = updateQueue6.events;
        }
        if (null < events) {
          num34 = 0;
          tmp105 = 0 < events.length;
          if (tmp105) {
            do {
              tmp106 = events[num34];
              tmp106.ref.impl = tmp106.nextImpl;
              num34 = num34 + 1;
              length = events.length;
            } while (num34 < length);
          }
        }
      }
      closure_1_310(arg1, arg0, arg2);
      closure_1_312(arg0);
      tmp111 = flags & 4;
      if (tmp111) {
        closure_1_272(3, arg0, arg0.return);
        closure_1_271(3, arg0);
        closure_1_272(5, arg0, arg0.return);
      }
      break;
    }
    case 16:
    {
      closure_1_310(arg1, arg0, arg2);
      closure_1_312(arg0);
      break;
    }
    case 17:
    {
      closure_1_310(arg1, arg0, arg2);
      closure_1_312(arg0);
      break;
    }
    case 18:
    {
      closure_1_310(arg1, arg0, arg2);
      closure_1_312(arg0);
      break;
    }
    case 19:
    {
      closure_1_310(arg1, arg0, arg2);
      closure_1_312(arg0);
      if (flags & 4) {
        const updateQueue = arg0.updateQueue;
        if (null < updateQueue) {
          arg0.updateQueue = null;
          closure_1_309(arg0, updateQueue);
        }
      }
      break;
    }
    case 20:
    {
      closure_1_310(arg1, arg0, arg2);
      closure_1_312(arg0);
      break;
    }
    case 21:
    {
      break;
    }
    case 22:
    {
      let tmp27 = null !== alternate;
      const memoizedState = arg0.memoizedState;
      if (tmp27) {
        tmp27 = null !== alternate.memoizedState;
      }
      let tmp28 = null !== memoizedState;
      if (arg0.mode & 1) {
        const tmp32 = closure_1_299;
        let tmp33 = closure_1_298;
        const tmp31 = closure_1_298;
        if (!tmp31) {
          tmp33 = tmp28;
        }
        closure_1_298 = tmp33;
        let tmp34 = tmp32;
        if (!tmp34) {
          tmp34 = tmp27;
        }
        closure_1_299 = tmp34;
        closure_1_310(arg1, arg0, arg2);
        closure_1_299 = tmp32;
        closure_1_298 = tmp31;
      } else {
        closure_1_310(arg1, arg0, arg2);
      }
      closure_1_312(arg0);
      if (flags & 8192) {
        let tmp39;
        const stateNode = arg0.stateNode;
        const _visibility = stateNode._visibility;
        if (tmp28) {
          tmp39 = _visibility & -2;
        } else {
          tmp39 = _visibility | 1;
        }
        stateNode._visibility = tmp39;
        let tmp40 = !tmp28;
        if (!tmp40) {
          tmp40 = null === alternate;
        }
        if (!tmp40) {
          tmp40 = tmp27;
        }
        if (!tmp40) {
          tmp40 = closure_1_298;
        }
        if (!tmp40) {
          tmp40 = closure_1_299;
        }
        if (!tmp40) {
          tmp40 = 0 === (arg0.mode & 1);
        }
        if (!tmp40) {
          if (!tmp27) {
            tmp27 = closure_1_299;
          }
          const tmp41 = closure_1_298;
          const tmp42 = closure_1_299;
          if (!tmp28) {
            tmp28 = tmp41;
          }
          closure_1_298 = tmp28;
          closure_1_299 = tmp27;
          closure_1_315(arg0);
          closure_1_298 = tmp41;
          closure_1_299 = tmp42;
        }
      }
      if (flags & 4) {
        const updateQueue2 = arg0.updateQueue;
        if (null < updateQueue2) {
          const retryQueue = updateQueue2.retryQueue;
          if (null < retryQueue) {
            updateQueue2.retryQueue = null;
            closure_1_309(arg0, retryQueue);
          }
        }
      }
      break;
    }
    case 23:
    {
      closure_1_310(arg1, arg0, arg2);
      closure_1_312(arg0);
      break;
    }
    case 24:
    {
      closure_1_310(arg1, arg0, arg2);
      closure_1_312(arg0);
      break;
    }
    case 25:
    {
      closure_1_310(arg1, arg0, arg2);
      closure_1_312(arg0);
      break;
    }
    case 26:
    {
      let alternate2;
      let stateNode2;
      closure_1_310(arg1, arg0, arg2);
      closure_1_312(arg0);
      tmp85 = flags & 512;
      if (tmp85) {
        tmp86 = closure_1_299;
        if (!tmp86) {
          tmp86 = null === alternate;
        }
        if (!tmp86) {
          closure_1_276(alternate, alternate.return);
        }
      }
      if (null < arg0.alternate) {
        ({ alternate: alternate2, stateNode: stateNode2 } = arg0);
        alternate2.stateNode = stateNode2;
      }
      break;
    }
    case 27:
    {
      let alternate2;
      let stateNode2;
      closure_1_310(arg1, arg0, arg2);
      closure_1_312(arg0);
      tmp85 = flags & 512;
      if (tmp85) {
        tmp86 = closure_1_299;
        if (!tmp86) {
          tmp86 = null === alternate;
        }
        if (!tmp86) {
          closure_1_276(alternate, alternate.return);
        }
      }
      if (null < arg0.alternate) {
        ({ alternate: alternate2, stateNode: stateNode2 } = arg0);
        alternate2.stateNode = stateNode2;
      }
      break;
    }
    case 28:
    {
      closure_1_310(arg1, arg0, arg2);
      closure_1_312(arg0);
      break;
    }
    case 29:
    {
      closure_1_310(arg1, arg0, arg2);
      closure_1_312(arg0);
      break;
    }
    case 30:
    {
      if (flags & 512) {
        let tmp7 = closure_1_299;
        if (!tmp7) {
          tmp7 = null === alternate;
        }
        if (!tmp7) {
          closure_1_276(alternate, alternate.return);
        }
      }
      let tmp13 = (arg2 & 335544064) === arg2;
      const memoizedProps = arg0.memoizedProps;
      const tmp12 = closure_1_278();
      if (tmp13) {
        closure_1_112(memoizedProps.default, memoizedProps.update);
      }
      closure_1_310(arg1, arg0, arg2);
      closure_1_312(arg0);
      if (tmp13) {
        tmp13 = null !== alternate;
      }
      if (tmp13) {
        tmp13 = closure_1_277;
      }
      if (tmp13) {
        arg0.flags = arg0.flags | 4;
      }
      closure_1_277 = tmp12;
      break;
    }
    case 31:
    {
      closure_1_310(arg1, arg0, arg2);
      closure_1_312(arg0);
      if (flags & 4) {
        const updateQueue4 = arg0.updateQueue;
        if (null < updateQueue4) {
          arg0.updateQueue = null;
          closure_1_309(arg0, updateQueue4);
        }
      }
      break;
    }
    default:
    {
      closure_1_310(arg1, arg0, arg2);
      closure_1_312(arg0);
      break;
    }
  }
}
