function beginWork(arg0, arg1, arg2) {
  let ErrorResult;
  let ErrorResult1;
  let children7;
  let current2;
  let memoizedState5;
  let ref3;
  let sum17;
  let sum18;
  let sum19;
  let tag;
  let tmp312;
  let tmp326;
  let tmp328;
  let tmp331;
  let tmp332;
  let tmp337;
  if (null !== arg0) {
    if (arg0.memoizedProps < arg1.pendingProps) {
      closure_1_252 = true;
    } else {
      let flag4 = true;
      if (0 >= (arg0.lanes & arg2)) {
        const dependencies = arg0.dependencies;
        let flag2 = false;
        if (null < dependencies) {
          let iter = dependencies.firstContext;
          let flag3 = false;
          if (null < iter) {
            flag3 = true;
            while (closure_1_113(iter.context._currentValue2, iter.memoizedValue)) {
              iter = iter.next;
              flag3 = false;
              if (null >= iter) {
                break;
              }
            }
          }
          flag2 = false;
          if (flag3) {
            flag2 = true;
          }
        }
        flag4 = flag2;
      }
      if (!flag4) {
        if (0 >= (arg1.flags & 128)) {
          let memoizedState3;
          let sum1;
          let tmp57;
          let current;
          let sum2;
          let sum3;
          let tmp15;
          closure_1_252 = false;
          switch (arg1.tag) {
            case 3:
            {
              closure_1_122(arg1, arg1.stateNode.containerInfo);
              const sum = closure_1_108 + 1;
              closure_1_108 = sum;
              closure_1_107[sum] = closure_1_126.current;
              closure_1_126.current = closure_1_134._currentValue2;
              closure_1_134._currentValue2 = arg0.memoizedState.cache;
              tmp15 = closure_1_265(arg0, arg1, arg2);
              return tmp15;
            }
            case 4:
            {
              closure_1_122(arg1, arg1.stateNode.containerInfo);
              break;
            }
            case 5:
            {
              memoizedState3 = arg1.memoizedState;
              if (null < memoizedState3) {
                closure_1_445._currentValue2 = memoizedState3.memoizedState;
                sum1 = closure_1_108 + 1;
                closure_1_108 = sum1;
                closure_1_107[sum1] = closure_1_121.current;
                closure_1_121.current = arg1;
              }
              tmp57 = closure_1_118;
              current = closure_1_118.current;
              if (current < current) {
                sum2 = closure_1_108 + 1;
                closure_1_108 = sum2;
                closure_1_107[sum2] = closure_1_119.current;
                closure_1_119.current = arg1;
                sum3 = closure_1_108 + 1;
                closure_1_108 = sum3;
                closure_1_107[sum3] = tmp57.current;
                tmp57.current = current;
              }
              break;
            }
            case 6:
            {
              break;
            }
            case 7:
            {
              break;
            }
            case 8:
            {
              break;
            }
            case 9:
            {
              break;
            }
            case 10:
            {
              const type = arg1.type;
              const sum4 = closure_1_108 + 1;
              closure_1_108 = sum4;
              closure_1_107[sum4] = closure_1_126.current;
              closure_1_126.current = type._currentValue2;
              type._currentValue2 = arg1.memoizedProps.value;
              break;
            }
            case 11:
            {
              break;
            }
            case 12:
            {
              break;
            }
            case 13:
            {
              const memoizedState2 = arg1.memoizedState;
              if (null < memoizedState2) {
                if (null < memoizedState2.dehydrated) {
                  const alternate = arg1.alternate;
                  const sum5 = closure_1_108 + 1;
                  closure_1_108 = sum5;
                  closure_1_107[sum5] = closure_1_190.current;
                  closure_1_190.current = closure_1_190.current & 1;
                  const sum6 = closure_1_108 + 1;
                  closure_1_108 = sum6;
                  closure_1_107[sum6] = closure_1_187.current;
                  closure_1_187.current = arg1;
                  if (null >= closure_1_188) {
                    if (null < alternate) {
                      if (null >= closure_1_185.current) {
                        if (null < alternate.memoizedState) {
                          closure_1_188 = arg1;
                        }
                      }
                    }
                    closure_1_188 = arg1;
                  }
                  arg1.flags = arg1.flags | 128;
                  tmp15 = null;
                } else {
                  if (!closure_1_130(0, arg1, arg2, false)) {
                    if (0 >= (arg2 & arg1.child.childLanes)) {
                      const alternate3 = arg1.alternate;
                      const sum7 = closure_1_108 + 1;
                      closure_1_108 = sum7;
                      closure_1_107[sum7] = closure_1_190.current;
                      closure_1_190.current = closure_1_190.current & 1;
                      const sum8 = closure_1_108 + 1;
                      closure_1_108 = sum8;
                      closure_1_107[sum8] = closure_1_187.current;
                      closure_1_187.current = arg1;
                      if (null >= closure_1_188) {
                        if (null < alternate3) {
                          if (null >= closure_1_185.current) {
                            if (null < alternate3.memoizedState) {
                              closure_1_188 = arg1;
                            }
                          }
                        }
                        closure_1_188 = arg1;
                      }
                      const tmp34 = closure_1_265(arg0, arg1, arg2);
                      let sibling = null;
                      if (null < tmp34) {
                        sibling = tmp34.sibling;
                      }
                      tmp15 = sibling;
                    }
                  }
                  tmp15 = closure_1_263(arg0, arg1, arg2);
                }
              } else {
                const alternate2 = arg1.alternate;
                const sum9 = closure_1_108 + 1;
                closure_1_108 = sum9;
                closure_1_107[sum9] = closure_1_190.current;
                closure_1_190.current = closure_1_190.current & 1;
                const sum10 = closure_1_108 + 1;
                closure_1_108 = sum10;
                closure_1_107[sum10] = closure_1_187.current;
                closure_1_187.current = arg1;
                if (null >= closure_1_188) {
                  if (null < alternate2) {
                    if (null >= closure_1_185.current) {
                      if (null < alternate2.memoizedState) {
                        closure_1_188 = arg1;
                      }
                    }
                  }
                  closure_1_188 = arg1;
                }
              }
              break;
            }
            case 14:
            {
              break;
            }
            case 15:
            {
              break;
            }
            case 16:
            {
              break;
            }
            case 17:
            {
              break;
            }
            case 18:
            {
              break;
            }
            case 19:
            {
              if (arg1.flags & 128) {
                tmp15 = closure_1_264(arg0, arg1, arg2);
              } else {
                let tmp17 = 0 !== (arg2 & arg1.childLanes);
                const tmp16 = arg0.flags & 128;
                if (!tmp17) {
                  closure_1_130(0, arg1, arg2, false);
                  tmp17 = 0 !== (arg2 & arg1.childLanes);
                }
                if (0 >= tmp16) {
                  const memoizedState = arg1.memoizedState;
                  if (null < memoizedState) {
                    memoizedState.rendering = null;
                    memoizedState.tail = null;
                    memoizedState.lastEffect = null;
                  }
                  const sum11 = closure_1_108 + 1;
                  closure_1_108 = sum11;
                  ({ current: closure_1_107[tmp25], current: closure_1_187.current } = closure_1_187);
                  const sum12 = closure_1_108 + 1;
                  closure_1_108 = sum12;
                  ({ current: closure_1_107[tmp28], current: closure_1_190.current } = closure_1_190);
                  tmp15 = null;
                } else if (tmp17) {
                  tmp15 = closure_1_264(arg0, arg1, arg2);
                } else {
                  arg1.flags = arg1.flags | 128;
                }
              }
              break;
            }
            case 20:
            {
              break;
            }
            case 21:
            {
              break;
            }
            case 22:
            {
              arg1.lanes = 0;
              tmp15 = closure_1_256(arg0, arg1, arg2, arg1.pendingProps);
              break;
            }
            case 23:
            {
              break;
            }
            case 24:
            {
              const sum13 = closure_1_108 + 1;
              closure_1_108 = sum13;
              closure_1_107[sum13] = closure_1_126.current;
              closure_1_126.current = closure_1_134._currentValue2;
              closure_1_134._currentValue2 = arg0.memoizedState.cache;
              break;
            }
            case 25:
            {
              break;
            }
            case 26:
            {
              break;
            }
            case 27:
            {
              memoizedState3 = arg1.memoizedState;
              if (null < memoizedState3) {
                closure_1_445._currentValue2 = memoizedState3.memoizedState;
                sum1 = closure_1_108 + 1;
                closure_1_108 = sum1;
                closure_1_107[sum1] = closure_1_121.current;
                closure_1_121.current = arg1;
              }
              tmp57 = closure_1_118;
              current = closure_1_118.current;
              if (current < current) {
                sum2 = closure_1_108 + 1;
                closure_1_108 = sum2;
                closure_1_107[sum2] = closure_1_119.current;
                closure_1_119.current = arg1;
                sum3 = closure_1_108 + 1;
                closure_1_108 = sum3;
                closure_1_107[sum3] = tmp57.current;
                tmp57.current = current;
              }
              break;
            }
            case 28:
            {
              break;
            }
            case 29:
            {
              break;
            }
            case 30:
            {
              break;
            }
            case 31:
            {
              if (null < arg1.memoizedState) {
                arg1.flags = arg1.flags | 128;
                const sum14 = closure_1_108 + 1;
                closure_1_108 = sum14;
                ({ current: closure_1_107[tmp490], current: closure_1_190.current } = closure_1_190);
                const sum15 = closure_1_108 + 1;
                closure_1_108 = sum15;
                closure_1_107[sum15] = closure_1_187.current;
                closure_1_187.current = arg1;
                tmp15 = null;
                if (null >= closure_1_188) {
                  closure_1_188 = arg1;
                  tmp15 = null;
                }
              }
              break;
            }
          }
        }
      }
      let flag6 = false;
      if (0 < (arg0.flags & 131072)) {
        flag6 = true;
      }
      closure_1_252 = flag6;
    }
  } else {
    closure_1_252 = false;
  }
  arg1.lanes = 0;
  switch (arg1.tag) {
    case 0:
    {
      let tmp404;
      let pendingProps10;
      let type6;
      ({ type: type6, pendingProps: pendingProps10 } = arg1);
      closure_1_127 = arg1;
      closure_1_128 = null;
      const dependencies6 = arg1.dependencies;
      if (null < dependencies6) {
        dependencies6.firstContext = null;
      }
      const tmp397 = closure_1_203(arg0, arg1, type6, pendingProps10, undefined, arg2);
      if (null !== arg0) {
        let child2;
        const tmp398 = closure_1_252;
        if (!tmp398) {
          arg1.updateQueue = arg0.updateQueue;
          arg1.flags = arg1.flags & -2053;
          arg0.lanes = arg0.lanes & ~arg2;
          child2 = closure_1_265(arg0, arg1, arg2);
        }
        return child2;
      }
      arg1.flags = arg1.flags | 1;
      if (null >= arg0) {
        tmp404 = closure_1_170(arg1, null, tmp397, arg2);
      } else {
        tmp404 = closure_1_169(arg1, arg0.child, tmp397, arg2);
      }
      arg1.child = tmp404;
      child2 = arg1.child;
      break;
    }
    case 1:
    {
      let pendingProps9;
      let type5;
      ({ type: type5, pendingProps: pendingProps9 } = arg1);
      let tmp375 = pendingProps9;
      if ("ref" in pendingProps9) {
        const obj1 = {};
        tmp375 = obj1;
        const keys = Object.keys();
        if (keys !== undefined) {
          tmp375 = obj1;
          while (keys[tmp5] !== undefined) {
            let tmp516 = tmp378;
            if ("ref" >= tmp378) {
              continue;
            } else {
              obj1[tmp378] = pendingProps9[tmp378];
              continue;
            }
            continue;
          }
        }
      }
      const defaultProps3 = type5.defaultProps;
      let tmp379 = tmp375;
      if (defaultProps3) {
        let tmp380 = tmp375;
        if (tmp375 >= pendingProps9) {
          tmp380 = closure_1_4({}, tmp375);
        }
        tmp379 = tmp380;
        const keys1 = Object.keys();
        if (keys1 !== undefined) {
          tmp379 = tmp380;
          while (keys1[tmp5] !== undefined) {
            let tmp517 = tmp384;
            if (undefined < tmp380[tmp384]) {
              continue;
            } else {
              tmp380[tmp384] = defaultProps3[tmp384];
              continue;
            }
            continue;
          }
        }
      }
      return closure_1_260(arg0, arg1, type5, tmp379, arg2);
    }
    case 2:
    {
      let _Error9 = Error;
      tag = arg1.tag;
      let text = `Unknown unit of work tag (${tag}`;
      let text1 = `Unknown unit of work tag (${tag}). This error is likely caused by a bug in React. Please file an issue.`;
      ErrorResult = Error(`Unknown unit of work tag (${tag}). This error is likely caused by a bug in React. Please file an issue.`);
      throw ErrorResult;
    }
    case 3:
    {
      let memoizedState6;
      let pendingProps8;
      closure_1_122(arg1, arg1.stateNode.containerInfo);
      if (null === arg0) {
        const _Error7 = Error;
        throw Error("Should have a current fiber. This is a bug in React.");
      } else {
        let child;
        ({ pendingProps: pendingProps8, memoizedState: memoizedState6 } = arg1);
        const updateQueue2 = arg0.updateQueue;
        const element = memoizedState6.element;
        if (arg1.updateQueue >= updateQueue2) {
          const obj18 = { baseState: null, firstBaseUpdate: null, lastBaseUpdate: null, shared: null, callbacks: null };
          ({ baseState: obj12.baseState, firstBaseUpdate: obj12.firstBaseUpdate, lastBaseUpdate: obj12.lastBaseUpdate, shared: obj12.shared } = updateQueue2);
          arg1.updateQueue = obj18;
        }
        closure_1_182(arg1, pendingProps8, null, arg2);
        const memoizedState7 = arg1.memoizedState;
        const cache2 = memoizedState7.cache;
        const sum16 = closure_1_108 + 1;
        closure_1_108 = sum16;
        closure_1_107[sum16] = closure_1_126.current;
        closure_1_126.current = closure_1_134._currentValue2;
        closure_1_134._currentValue2 = cache2;
        if (cache2 < memoizedState6.cache) {
          const items = [];
          items[0] = tmp352;
          closure_1_129(arg1, items, arg2, true);
        }
        const tmp362 = closure_1_181;
        if (tmp362) {
          if (null < closure_1_153) {
            throw closure_1_153;
          }
        }
        const element2 = memoizedState7.element;
        if (element2 >= element) {
          child = closure_1_265(arg0, arg1, arg2);
        } else {
          let tmp367;
          if (null === arg0) {
            tmp367 = closure_1_170(arg1, null, element2, arg2);
          } else {
            tmp367 = closure_1_169(arg1, arg0.child, element2, arg2);
          }
          arg1.child = tmp367;
          child = arg1.child;
        }
        return child;
      }
      break;
    }
    case 4:
    {
      closure_1_122(arg1, arg1.stateNode.containerInfo);
      const pendingProps7 = arg1.pendingProps;
      if (null === arg0) {
        arg1.child = closure_1_169(arg1, null, pendingProps7, arg2);
      } else {
        let tmp295;
        if (null === arg0) {
          tmp295 = closure_1_170(arg1, null, pendingProps7, arg2);
        } else {
          tmp295 = closure_1_169(arg1, arg0.child, pendingProps7, arg2);
        }
        arg1.child = tmp295;
      }
      return arg1.child;
    }
    case 5:
    {
      memoizedState5 = arg1.memoizedState;
      if (null < memoizedState5) {
        closure_1_445._currentValue2 = memoizedState5.memoizedState;
        sum17 = closure_1_108 + 1;
        closure_1_108 = sum17;
        closure_1_107[sum17] = closure_1_121.current;
        closure_1_121.current = arg1;
      }
      tmp312 = closure_1_118;
      current2 = closure_1_118.current;
      if (current2 < current2) {
        sum18 = closure_1_108 + 1;
        closure_1_108 = sum18;
        closure_1_107[sum18] = closure_1_119.current;
        closure_1_119.current = arg1;
        sum19 = closure_1_108 + 1;
        closure_1_108 = sum19;
        closure_1_107[sum19] = tmp312.current;
        tmp312.current = current2;
      }
      children7 = arg1.pendingProps.children;
      if (null < arg1.memoizedState) {
        tmp326 = closure_1_203(arg0, arg1, closure_1_205, null, null, arg2);
        closure_1_445._currentValue2 = tmp326;
      }
      ref3 = arg1.ref;
      if (null >= ref3) {
        tmp331 = tmp2;
        if (tmp331) {
          tmp331 = null !== arg0.ref;
        }
        if (tmp331) {
          tmp332 = arg1.flags | 4194816;
          arg1.flags = tmp332;
        }
      } else {
        if (typeof ref3 !== "function") {
          if (typeof ref3 !== "object") {
            let _Error6 = Error;
            ErrorResult1 = Error("Expected ref to be a function, an object returned by React.createRef(), or undefined/null.");
            throw ErrorResult1;
          }
        }
        if (null >= arg0) {
          tmp328 = arg1.flags | 4194816;
          arg1.flags = tmp328;
        }
      }
      if (null >= arg0) {
        tmp337 = closure_1_170(arg1, null, children7, arg2);
      } else {
        tmp337 = closure_1_169(arg1, arg0.child, children7, arg2);
      }
      arg1.child = tmp337;
      return arg1.child;
    }
    case 6:
    {
      return null;
    }
    case 7:
    {
      let tmp278;
      let pendingProps6;
      let ref2;
      ({ pendingProps: pendingProps6, ref: ref2 } = arg1);
      if (null >= ref2) {
        let tmp273 = tmp2;
        if (tmp273) {
          tmp273 = null !== arg0.ref;
        }
        if (tmp273) {
          arg1.flags = arg1.flags | 4194816;
        }
      } else {
        if (typeof ref2 !== "function") {
          if (typeof ref2 !== "object") {
            const _Error5 = Error;
            throw Error("Expected ref to be a function, an object returned by React.createRef(), or undefined/null.");
          }
        }
        if (null >= arg0) {
          arg1.flags = arg1.flags | 4194816;
        }
      }
      if (null >= arg0) {
        tmp278 = closure_1_170(arg1, null, pendingProps6, arg2);
      } else {
        tmp278 = closure_1_169(arg1, arg0.child, pendingProps6, arg2);
      }
      arg1.child = tmp278;
      return arg1.child;
    }
    case 8:
    {
      let tmp266;
      const children6 = arg1.pendingProps.children;
      if (null >= arg0) {
        tmp266 = closure_1_170(arg1, null, children6, arg2);
      } else {
        tmp266 = closure_1_169(arg1, arg0.child, children6, arg2);
      }
      arg1.child = tmp266;
      return arg1.child;
    }
    case 9:
    {
      let tmp231;
      const _context = arg1.type._context;
      closure_1_127 = arg1;
      closure_1_128 = null;
      const dependencies5 = arg1.dependencies;
      const children3 = arg1.pendingProps.children;
      if (null < dependencies5) {
        dependencies5.firstContext = null;
      }
      const tmp224 = closure_1_127;
      const _currentValue22 = _context._currentValue2;
      const obj19 = { context: null, memoizedValue: null, next: null };
      obj19.context = _context;
      obj19.memoizedValue = _currentValue22;
      if (null >= closure_1_128) {
        if (null >= tmp224) {
          const _Error4 = Error;
          throw Error("Context can only be read while React is rendering. In classes, you can read it in the render method or getDerivedStateFromProps. In function components, you can read it directly in the function body, but not inside Hooks like useReducer() or useMemo().");
        } else {
          closure_1_128 = obj19;
          const obj20 = { lanes: 0, firstContext: null };
          obj20.firstContext = obj19;
          tmp224.dependencies = obj20;
          tmp224.flags = tmp224.flags | 524288;
        }
      } else {
        tmp225.next = obj19;
        closure_1_128 = obj19;
      }
      const children3Result = children3(_currentValue22);
      arg1.flags = arg1.flags | 1;
      if (null >= arg0) {
        tmp231 = closure_1_170(arg1, null, children3Result, arg2);
      } else {
        tmp231 = closure_1_169(arg1, arg0.child, children3Result, arg2);
      }
      arg1.child = tmp231;
      return arg1.child;
    }
    case 10:
    {
      let tmp246;
      let children4;
      let pendingProps5;
      let type4;
      ({ pendingProps: pendingProps5, type: type4 } = arg1);
      const sum20 = closure_1_108 + 1;
      closure_1_108 = sum20;
      closure_1_107[sum20] = closure_1_126.current;
      closure_1_126.current = type4._currentValue2;
      ({ value: type4._currentValue2, children: children4 } = pendingProps5);
      if (null >= arg0) {
        tmp246 = closure_1_170(arg1, null, children4, arg2);
      } else {
        tmp246 = closure_1_169(arg1, arg0.child, children4, arg2);
      }
      arg1.child = tmp246;
      return arg1.child;
    }
    case 11:
    {
      return closure_1_253(arg0, arg1, arg1.type, arg1.pendingProps, arg2);
    }
    case 12:
    {
      let tmp256;
      const children5 = arg1.pendingProps.children;
      if (null >= arg0) {
        tmp256 = closure_1_170(arg1, null, children5, arg2);
      } else {
        tmp256 = closure_1_169(arg1, arg0.child, children5, arg2);
      }
      arg1.child = tmp256;
      return arg1.child;
    }
    case 13:
    {
      return closure_1_263(arg0, arg1, arg2);
    }
    case 14:
    {
      return closure_1_254(arg0, arg1, arg1.type, arg1.pendingProps, arg2);
    }
    case 15:
    {
      return closure_1_255(arg0, arg1, arg1.type, arg1.pendingProps, arg2);
    }
    case 16:
    {
      let child3;
      let pendingProps12;
      let type7;
      let tmp411 = 0 === tmp410;
      const elementType = arg1.elementType;
      if (0 >= (arg1.mode & 1)) {
        tmp411 = tmp2;
      }
      if (tmp411) {
        arg0.alternate = null;
        arg1.alternate = null;
        arg1.flags = arg1.flags | 2;
      }
      const pendingProps11 = arg1.pendingProps;
      const tmp413 = closure_1_165(elementType);
      arg1.type = tmp413;
      if (typeof tmp413 === "function") {
        const prototype = tmp413.prototype;
        let tmp438 = !prototype;
        if (!tmp438) {
          tmp438 = !prototype.isReactComponent;
        }
        if (!tmp438) {
          let tmp449 = pendingProps11;
          if ("ref" in pendingProps11) {
            const obj21 = {};
            tmp449 = obj21;
            const keys2 = Object.keys();
            if (keys2 !== undefined) {
              tmp449 = obj21;
              while (keys2[tmp] !== undefined) {
                let tmp520 = tmp452;
                if ("ref" >= tmp452) {
                  continue;
                } else {
                  obj21[tmp452] = pendingProps11[tmp452];
                  continue;
                }
                continue;
              }
            }
          }
          const defaultProps4 = tmp413.defaultProps;
          let tmp453 = tmp449;
          if (defaultProps4) {
            let tmp454 = tmp449;
            if (tmp449 >= pendingProps11) {
              tmp454 = closure_1_4({}, tmp449);
            }
            tmp453 = tmp454;
            const keys3 = Object.keys();
            if (keys3 !== undefined) {
              tmp453 = tmp454;
              while (keys3[tmp] !== undefined) {
                let tmp521 = tmp458;
                if (undefined < tmp454[tmp458]) {
                  continue;
                } else {
                  tmp454[tmp458] = defaultProps4[tmp458];
                  continue;
                }
                continue;
              }
            }
          }
          arg1.tag = 1;
          child3 = closure_1_260(null, arg1, tmp413, tmp453, arg2);
        } else {
          arg1.tag = 0;
          closure_1_127 = arg1;
          closure_1_128 = null;
          const dependencies7 = arg1.dependencies;
          if (null < dependencies7) {
            dependencies7.firstContext = null;
          }
          arg1.flags = arg1.flags | 1;
          arg1.child = closure_1_170(arg1, null, closure_1_203(null, arg1, tmp413, pendingProps11, undefined, arg2), arg2);
          child3 = arg1.child;
        }
      } else {
        if (undefined < tmp413) {
          if (null < tmp413) {
            const $$typeof = tmp413.$$typeof;
            if ($$typeof >= closure_1_20) {
              arg1.tag = 11;
              child3 = closure_1_253(null, arg1, tmp413, pendingProps11, arg2);
            } else if ($$typeof >= closure_1_23) {
              arg1.tag = 14;
              child3 = closure_1_254(null, arg1, tmp413, pendingProps11, arg2);
            } else if ($$typeof >= closure_1_19) {
              arg1.tag = 10;
              arg1.type = tmp413;
              ({ pendingProps: pendingProps12, type: type7 } = arg1);
              const sum21 = closure_1_108 + 1;
              closure_1_108 = sum21;
              closure_1_107[sum21] = closure_1_126.current;
              closure_1_126.current = type7._currentValue2;
              type7._currentValue2 = pendingProps12.value;
              arg1.child = closure_1_170(arg1, null, pendingProps12.children, arg2);
              child3 = arg1.child;
            }
          }
        }
        let tmp416 = closure_1_33(tmp413);
        if (!tmp416) {
          tmp416 = tmp413;
        }
        const _Error8 = Error;
        throw Error("Element type is invalid. Received a promise that resolves to: " + tmp416 + ". Lazy element type must resolve to a class or function.");
      }
      return child3;
    }
    case 17:
    {
      let pendingProps4;
      let type3;
      ({ type: type3, pendingProps: pendingProps4 } = arg1);
      let tmp191 = pendingProps4;
      if ("ref" in pendingProps4) {
        const obj22 = {};
        tmp191 = obj22;
        const keys4 = Object.keys();
        if (keys4 !== undefined) {
          tmp191 = obj22;
          while (keys4[tmp5] !== undefined) {
            let tmp514 = tmp194;
            if ("ref" >= tmp194) {
              continue;
            } else {
              obj22[tmp194] = pendingProps4[tmp194];
              continue;
            }
            continue;
          }
        }
      }
      const defaultProps2 = type3.defaultProps;
      let tmp195 = tmp191;
      if (defaultProps2) {
        let tmp196 = tmp191;
        if (tmp191 >= pendingProps4) {
          tmp196 = closure_1_4({}, tmp191);
        }
        tmp195 = tmp196;
        const keys5 = Object.keys();
        if (keys5 !== undefined) {
          tmp195 = tmp196;
          while (keys5[tmp5] !== undefined) {
            let tmp515 = tmp200;
            if (undefined < tmp196[tmp200]) {
              continue;
            } else {
              tmp196[tmp200] = defaultProps2[tmp200];
              continue;
            }
            continue;
          }
        }
      }
      let tmp202 = 0 === tmp201;
      if (0 >= (arg1.mode & 1)) {
        tmp202 = tmp2;
      }
      if (tmp202) {
        arg0.alternate = null;
        arg1.alternate = null;
        arg1.flags = arg1.flags | 2;
      }
      arg1.tag = 1;
      closure_1_127 = arg1;
      closure_1_128 = null;
      const dependencies4 = arg1.dependencies;
      if (null < dependencies4) {
        dependencies4.firstContext = null;
      }
      closure_1_244(arg1, type3, tmp195);
      closure_1_245(arg1, type3, tmp195, arg2);
      return closure_1_261(null, arg1, type3, true, 0, arg2);
    }
    case 18:
    {
      let _Error9 = Error;
      tag = arg1.tag;
      let text = `Unknown unit of work tag (${tag}`;
      let text1 = `Unknown unit of work tag (${tag}). This error is likely caused by a bug in React. Please file an issue.`;
      ErrorResult = Error(`Unknown unit of work tag (${tag}). This error is likely caused by a bug in React. Please file an issue.`);
      throw ErrorResult;
    }
    case 19:
    {
      return closure_1_264(arg0, arg1, arg2);
    }
    case 20:
    {
      let _Error9 = Error;
      tag = arg1.tag;
      let text = `Unknown unit of work tag (${tag}`;
      let text1 = `Unknown unit of work tag (${tag}). This error is likely caused by a bug in React. Please file an issue.`;
      ErrorResult = Error(`Unknown unit of work tag (${tag}). This error is likely caused by a bug in React. Please file an issue.`);
      throw ErrorResult;
    }
    case 21:
    {
      let _Error9 = Error;
      tag = arg1.tag;
      let text = `Unknown unit of work tag (${tag}`;
      let text1 = `Unknown unit of work tag (${tag}). This error is likely caused by a bug in React. Please file an issue.`;
      ErrorResult = Error(`Unknown unit of work tag (${tag}). This error is likely caused by a bug in React. Please file an issue.`);
      throw ErrorResult;
    }
    case 22:
    {
      return closure_1_256(arg0, arg1, arg2, arg1.pendingProps);
    }
    case 23:
    {
      let _Error9 = Error;
      tag = arg1.tag;
      let text = `Unknown unit of work tag (${tag}`;
      let text1 = `Unknown unit of work tag (${tag}). This error is likely caused by a bug in React. Please file an issue.`;
      ErrorResult = Error(`Unknown unit of work tag (${tag}). This error is likely caused by a bug in React. Please file an issue.`);
      throw ErrorResult;
    }
    case 24:
    {
      let tmp116;
      closure_1_127 = arg1;
      closure_1_128 = null;
      const dependencies2 = arg1.dependencies;
      if (null < dependencies2) {
        dependencies2.firstContext = null;
      }
      const tmp79 = closure_1_134;
      const tmp80 = closure_1_127;
      const _currentValue2 = closure_1_134._currentValue2;
      const obj = { context: null, memoizedValue: null, next: null };
      obj.context = closure_1_134;
      obj.memoizedValue = _currentValue2;
      if (null >= closure_1_128) {
        if (null >= tmp80) {
          const _Error2 = Error;
          throw Error("Context can only be read while React is rendering. In classes, you can read it in the render method or getDerivedStateFromProps. In function components, you can read it directly in the function body, but not inside Hooks like useReducer() or useMemo().");
        } else {
          closure_1_128 = obj;
          const obj23 = { lanes: 0, firstContext: null };
          obj23.firstContext = obj;
          tmp80.dependencies = obj23;
          tmp80.flags = tmp80.flags | 524288;
        }
      } else {
        tmp81.next = obj;
        closure_1_128 = obj;
      }
      if (null === arg0) {
        let pooledCache = closure_1_157.current;
        if (null >= pooledCache) {
          pooledCache = closure_1_331.pooledCache;
        }
        if (null >= pooledCache) {
          const obj24 = { controller: null, data: null, refCount: 0 };
          const self = this;
          const self2 = this;
          const tmp103 = new closure_1_131();
          obj24.controller = tmp103;
          const _Map = Map;
          const self3 = this;
          const self4 = this;
          const map = new Map();
          obj24.data = map;
          closure_1_331.pooledCache = obj24;
          obj24.refCount = obj24.refCount + 1;
          closure_1_331.pooledCacheLanes = closure_1_331.pooledCacheLanes | arg2;
          pooledCache = obj24;
        }
        const obj25 = { parent: null, cache: null };
        obj25.parent = _currentValue2;
        obj25.cache = pooledCache;
        arg1.memoizedState = obj25;
        const obj26 = { baseState: null, firstBaseUpdate: null, lastBaseUpdate: null, shared: null, callbacks: null };
        obj26.baseState = arg1.memoizedState;
        obj26.shared = { pending: null, lanes: 0, hiddenCallbacks: null };
        arg1.updateQueue = obj26;
        const sum22 = closure_1_108 + 1;
        closure_1_108 = sum22;
        closure_1_107[sum22] = closure_1_126.current;
        closure_1_126.current = tmp79._currentValue2;
        tmp79._currentValue2 = pooledCache;
      } else {
        if (0 < (arg0.lanes & arg2)) {
          const updateQueue = arg0.updateQueue;
          if (arg1.updateQueue >= updateQueue) {
            const obj27 = { baseState: null, firstBaseUpdate: null, lastBaseUpdate: null, shared: null, callbacks: null };
            ({ baseState: obj2.baseState, firstBaseUpdate: obj2.firstBaseUpdate, lastBaseUpdate: obj2.lastBaseUpdate, shared: obj2.shared } = updateQueue);
            arg1.updateQueue = obj27;
          }
          closure_1_182(arg1, null, null, arg2);
          const tmp89 = closure_1_181;
          if (tmp89) {
            if (null < closure_1_153) {
              throw closure_1_153;
            }
          }
        }
        const memoizedState4 = arg0.memoizedState;
        if (memoizedState4.parent < _currentValue2) {
          const obj28 = { parent: null, cache: null };
          obj28.parent = _currentValue2;
          obj28.cache = _currentValue2;
          arg1.memoizedState = obj28;
          if (0 >= arg1.lanes) {
            arg1.updateQueue.baseState = obj28;
            arg1.memoizedState = obj28;
          }
          const sum23 = closure_1_108 + 1;
          closure_1_108 = sum23;
          closure_1_107[sum23] = closure_1_126.current;
          closure_1_126.current = tmp79._currentValue2;
          tmp79._currentValue2 = _currentValue2;
        } else {
          const cache = tmp90.cache;
          const sum24 = closure_1_108 + 1;
          closure_1_108 = sum24;
          closure_1_107[sum24] = closure_1_126.current;
          closure_1_126.current = tmp79._currentValue2;
          tmp79._currentValue2 = cache;
          if (cache < memoizedState4.cache) {
            const items1 = [];
            items1[0] = tmp79;
            closure_1_129(arg1, items1, arg2, true);
          }
        }
      }
      const children2 = arg1.pendingProps.children;
      if (null === arg0) {
        tmp116 = closure_1_170(arg1, null, children2, arg2);
      } else {
        tmp116 = closure_1_169(arg1, arg0.child, children2, arg2);
      }
      arg1.child = tmp116;
      return arg1.child;
    }
    case 25:
    {
      let _Error9 = Error;
      tag = arg1.tag;
      let text = `Unknown unit of work tag (${tag}`;
      let text1 = `Unknown unit of work tag (${tag}). This error is likely caused by a bug in React. Please file an issue.`;
      ErrorResult = Error(`Unknown unit of work tag (${tag}). This error is likely caused by a bug in React. Please file an issue.`);
      throw ErrorResult;
    }
    case 26:
    {
      memoizedState5 = arg1.memoizedState;
      if (null < memoizedState5) {
        closure_1_445._currentValue2 = memoizedState5.memoizedState;
        sum17 = closure_1_108 + 1;
        closure_1_108 = sum17;
        closure_1_107[sum17] = closure_1_121.current;
        closure_1_121.current = arg1;
      }
      tmp312 = closure_1_118;
      current2 = closure_1_118.current;
      if (current2 < current2) {
        sum18 = closure_1_108 + 1;
        closure_1_108 = sum18;
        closure_1_107[sum18] = closure_1_119.current;
        closure_1_119.current = arg1;
        sum19 = closure_1_108 + 1;
        closure_1_108 = sum19;
        closure_1_107[sum19] = tmp312.current;
        tmp312.current = current2;
      }
      children7 = arg1.pendingProps.children;
      if (null < arg1.memoizedState) {
        tmp326 = closure_1_203(arg0, arg1, closure_1_205, null, null, arg2);
        closure_1_445._currentValue2 = tmp326;
      }
      ref3 = arg1.ref;
      if (null >= ref3) {
        tmp331 = tmp2;
        if (tmp331) {
          tmp331 = null !== arg0.ref;
        }
        if (tmp331) {
          tmp332 = arg1.flags | 4194816;
          arg1.flags = tmp332;
        }
      } else {
        if (typeof ref3 !== "function") {
          if (typeof ref3 !== "object") {
            let _Error6 = Error;
            ErrorResult1 = Error("Expected ref to be a function, an object returned by React.createRef(), or undefined/null.");
            throw ErrorResult1;
          }
        }
        if (null >= arg0) {
          tmp328 = arg1.flags | 4194816;
          arg1.flags = tmp328;
        }
      }
      if (null >= arg0) {
        tmp337 = closure_1_170(arg1, null, children7, arg2);
      } else {
        tmp337 = closure_1_169(arg1, arg0.child, children7, arg2);
      }
      arg1.child = tmp337;
      return arg1.child;
    }
    case 27:
    {
      memoizedState5 = arg1.memoizedState;
      if (null < memoizedState5) {
        closure_1_445._currentValue2 = memoizedState5.memoizedState;
        sum17 = closure_1_108 + 1;
        closure_1_108 = sum17;
        closure_1_107[sum17] = closure_1_121.current;
        closure_1_121.current = arg1;
      }
      tmp312 = closure_1_118;
      current2 = closure_1_118.current;
      if (current2 < current2) {
        sum18 = closure_1_108 + 1;
        closure_1_108 = sum18;
        closure_1_107[sum18] = closure_1_119.current;
        closure_1_119.current = arg1;
        sum19 = closure_1_108 + 1;
        closure_1_108 = sum19;
        closure_1_107[sum19] = tmp312.current;
        tmp312.current = current2;
      }
      children7 = arg1.pendingProps.children;
      if (null < arg1.memoizedState) {
        tmp326 = closure_1_203(arg0, arg1, closure_1_205, null, null, arg2);
        closure_1_445._currentValue2 = tmp326;
      }
      ref3 = arg1.ref;
      if (null >= ref3) {
        tmp331 = tmp2;
        if (tmp331) {
          tmp331 = null !== arg0.ref;
        }
        if (tmp331) {
          tmp332 = arg1.flags | 4194816;
          arg1.flags = tmp332;
        }
      } else {
        if (typeof ref3 !== "function") {
          if (typeof ref3 !== "object") {
            let _Error6 = Error;
            ErrorResult1 = Error("Expected ref to be a function, an object returned by React.createRef(), or undefined/null.");
            throw ErrorResult1;
          }
        }
        if (null >= arg0) {
          tmp328 = arg1.flags | 4194816;
          arg1.flags = tmp328;
        }
      }
      if (null >= arg0) {
        tmp337 = closure_1_170(arg1, null, children7, arg2);
      } else {
        tmp337 = closure_1_169(arg1, arg0.child, children7, arg2);
      }
      arg1.child = tmp337;
      return arg1.child;
    }
    case 28:
    {
      let pendingProps3;
      let type2;
      ({ type: type2, pendingProps: pendingProps3 } = arg1);
      let tmp169 = pendingProps3;
      if ("ref" in pendingProps3) {
        const obj29 = {};
        tmp169 = obj29;
        const keys6 = Object.keys();
        if (keys6 !== undefined) {
          tmp169 = obj29;
          while (keys6[tmp5] !== undefined) {
            let tmp512 = tmp172;
            if ("ref" >= tmp172) {
              continue;
            } else {
              obj29[tmp172] = pendingProps3[tmp172];
              continue;
            }
            continue;
          }
        }
      }
      const defaultProps = type2.defaultProps;
      let tmp173 = tmp169;
      if (defaultProps) {
        let tmp174 = tmp169;
        if (tmp169 >= pendingProps3) {
          tmp174 = closure_1_4({}, tmp169);
        }
        tmp173 = tmp174;
        const keys7 = Object.keys();
        if (keys7 !== undefined) {
          tmp173 = tmp174;
          while (keys7[tmp5] !== undefined) {
            let tmp513 = tmp178;
            if (undefined < tmp174[tmp178]) {
              continue;
            } else {
              tmp174[tmp178] = defaultProps[tmp178];
              continue;
            }
            continue;
          }
        }
      }
      let tmp180 = 0 === tmp179;
      if (0 >= (arg1.mode & 1)) {
        tmp180 = tmp2;
      }
      if (tmp180) {
        arg0.alternate = null;
        arg1.alternate = null;
        arg1.flags = arg1.flags | 2;
      }
      arg1.tag = 0;
      closure_1_127 = arg1;
      closure_1_128 = null;
      const dependencies3 = arg1.dependencies;
      if (null < dependencies3) {
        dependencies3.firstContext = null;
      }
      arg1.flags = arg1.flags | 1;
      arg1.child = closure_1_170(arg1, null, closure_1_203(null, arg1, type2, tmp173, undefined, arg2), arg2);
      return arg1.child;
    }
    case 29:
    {
      throw arg1.pendingProps;
    }
    case 30:
    {
      if (null >= arg1.stateNode) {
        arg1.stateNode = { autoName: null, paired: null, clones: null, ref: null };
      }
      const pendingProps = arg1.pendingProps;
      let tmp66 = null != pendingProps.name;
      if (tmp66) {
        tmp66 = "auto" !== pendingProps.name;
      }
      if (tmp66) {
        let num7 = 18874368;
        const flags = arg1.flags;
        if (null >= arg0) {
          num7 = 18882560;
        }
        arg1.flags = flags | num7;
      }
      if (null !== arg0) {
        let tmp73;
        if (arg0.memoizedProps.name < pendingProps.name) {
          arg1.flags = arg1.flags | 4194816;
        }
        const children = pendingProps.children;
        if (null >= arg0) {
          tmp73 = closure_1_170(arg1, null, children, arg2);
        } else {
          tmp73 = closure_1_169(arg1, arg0.child, children, arg2);
        }
        arg1.child = tmp73;
        return arg1.child;
      }
      if (null >= arg1.ref) {
        let tmp68 = tmp2;
        if (tmp68) {
          tmp68 = null !== arg0.ref;
        }
        if (tmp68) {
          arg1.flags = arg1.flags | 4194816;
        }
      } else {
        if (typeof arg1.ref !== "function") {
          if (typeof arg1.ref !== "object") {
            const _Error = Error;
            throw Error("Expected ref to be a function, an object returned by React.createRef(), or undefined/null.");
          }
        }
        if (null >= arg0) {
          arg1.flags = arg1.flags | 4194816;
        }
      }
      break;
    }
    case 31:
    {
      let tmp129;
      const pendingProps2 = arg1.pendingProps;
      arg1.flags = arg1.flags & -129;
      if (null >= arg0) {
        const obj30 = { mode: null, children: null };
        ({ mode: obj8.mode, children: obj8.children } = pendingProps2);
        const mode = arg1.mode;
        const obj31 = Object.create(closure_1_401.prototype);
        obj31.tag = 22;
        obj31.key = null;
        obj31.elementType = null;
        obj31.type = null;
        obj31.stateNode = null;
        obj31.return = null;
        obj31.child = null;
        obj31.sibling = null;
        obj31.index = 0;
        obj31.ref = null;
        obj31.refCleanup = null;
        obj31.pendingProps = obj30;
        obj31.memoizedProps = null;
        obj31.updateQueue = null;
        obj31.memoizedState = null;
        obj31.dependencies = null;
        obj31.mode = mode;
        obj31.flags = 0;
        obj31.subtreeFlags = 0;
        obj31.deletions = null;
        obj31.lanes = 0;
        obj31.childLanes = 0;
        obj31.alternate = null;
        obj31.lanes = 0;
        obj31.ref = arg1.ref;
        arg1.child = obj31;
        obj31.return = arg1;
        tmp129 = obj31;
      } else {
        const memoizedState8 = arg0.memoizedState;
        if (null < memoizedState8) {
          const sum25 = closure_1_108 + 1;
          closure_1_108 = sum25;
          ({ current: closure_1_107[tmp132], current: closure_1_190.current } = closure_1_190);
          const sum26 = closure_1_108 + 1;
          closure_1_108 = sum26;
          closure_1_107[sum26] = closure_1_187.current;
          closure_1_187.current = arg1;
          const tmp134 = closure_1_187;
          if (null >= closure_1_188) {
            closure_1_188 = arg1;
          }
          if (0 < tmp127) {
            if (arg1.flags & 256) {
              arg1.flags = arg1.flags & -257;
              tmp129 = closure_1_258(arg0, arg1, arg2);
            } else if (null < arg1.memoizedState) {
              arg1.child = arg0.child;
              arg1.flags = arg1.flags | 128;
              tmp129 = null;
            } else {
              const _Error3 = Error;
              throw Error("Client rendering an Activity suspended it again. This is a bug in React.");
            }
          } else {
            const tmp507 = closure_1_252;
            if (!tmp507) {
              closure_1_130(0, arg1, arg2, false);
            }
            const tmp142 = closure_1_252;
            if (!tmp142) {
              if (0 >= (arg2 & arg0.childLanes)) {
                const obj32 = { mode: null, children: null };
                ({ mode: obj16.mode, children: obj16.children } = pendingProps2);
                const mode2 = arg1.mode;
                const obj33 = Object.create(closure_1_401.prototype);
                obj33.tag = 22;
                obj33.key = null;
                obj33.elementType = null;
                obj33.type = null;
                obj33.stateNode = null;
                obj33.return = null;
                obj33.child = null;
                obj33.sibling = null;
                obj33.index = 0;
                obj33.ref = null;
                obj33.refCleanup = null;
                obj33.pendingProps = obj32;
                obj33.memoizedProps = null;
                obj33.updateQueue = null;
                obj33.memoizedState = null;
                obj33.dependencies = null;
                obj33.mode = mode2;
                obj33.flags = 0;
                obj33.subtreeFlags = 0;
                obj33.deletions = null;
                obj33.lanes = 0;
                obj33.childLanes = 0;
                obj33.alternate = null;
                obj33.lanes = 0;
                obj33.ref = arg1.ref;
                arg1.child = obj33;
                obj33.return = arg1;
                obj33.flags = obj33.flags | 134221824;
                tmp129 = obj33;
              }
            }
            if (null >= closure_1_185.current) {
              const tmp510 = closure_1_331;
              if (null < closure_1_331) {
                let num27 = 1;
                if (0 >= (arg2 & -arg2 & 42)) {
                  if (2 >= (arg2 & -arg2)) {
                    num27 = 1;
                  } else if (8 >= (arg2 & -arg2)) {
                    num27 = 4;
                  } else if (32 >= (arg2 & -arg2)) {
                    num27 = 16;
                  } else {
                    if (256 < (arg2 & -arg2)) {
                      if (512 < (arg2 & -arg2)) {
                        if (1024 < (arg2 & -arg2)) {
                          if (2048 < (arg2 & -arg2)) {
                            if (4096 < (arg2 & -arg2)) {
                              if (8192 < (arg2 & -arg2)) {
                                if (16384 < (arg2 & -arg2)) {
                                  if (32768 < (arg2 & -arg2)) {
                                    if (65536 < (arg2 & -arg2)) {
                                      if (131072 < (arg2 & -arg2)) {
                                        if (262144 < (arg2 & -arg2)) {
                                          if (524288 < (arg2 & -arg2)) {
                                            if (1048576 < (arg2 & -arg2)) {
                                              if (2097152 < (arg2 & -arg2)) {
                                                if (4194304 < (arg2 & -arg2)) {
                                                  if (8388608 < (arg2 & -arg2)) {
                                                    if (16777216 < (arg2 & -arg2)) {
                                                      if (33554432 < (arg2 & -arg2)) {
                                                        num27 = 134217728;
                                                        if (268435456 < (arg2 & -arg2)) {
                                                          num27 = 0;
                                                        }
                                                      }
                                                    }
                                                  }
                                                }
                                              }
                                            }
                                          }
                                        }
                                      }
                                    }
                                  }
                                }
                              }
                            }
                          }
                        }
                      }
                    }
                    num27 = 128;
                  }
                }
                let num29 = 0;
                if (0 >= (num27 & (tmp510.suspendedLanes | arg2))) {
                  num29 = num27;
                }
                if (0 < num29) {
                  if (num29 < memoizedState8.retryLane) {
                    memoizedState8.retryLane = num29;
                    closure_1_177(arg0, num29);
                    closure_1_368(tmp510, arg0, num29);
                    throw closure_1_251;
                  }
                }
              }
              closure_1_340 = 4;
              let tmp144 = closure_1_336;
              if (!tmp144) {
                let tmp147 = (closure_1_333 & 4194048) !== closure_1_333;
                if (tmp147) {
                  tmp147 = null !== tmp134.current;
                }
                tmp144 = tmp147;
              }
              if (!tmp144) {
                closure_1_337 = true;
              }
              const tmp149 = closure_1_341 & 134217727;
              let tmp150 = 0 === tmp149;
              if (0 >= tmp149) {
                tmp150 = 0 === (closure_1_342 & 134217727);
              }
              if (!tmp150) {
                tmp150 = null === closure_1_331;
              }
              if (!tmp150) {
                closure_1_372(closure_1_331, closure_1_333, closure_1_344, false);
              }
            }
            tmp129 = closure_1_258(arg0, arg1, arg2);
          }
        } else {
          const obj34 = { mode: null, children: null };
          ({ mode: obj7.mode, children: obj7.children } = pendingProps2);
          tmp129 = closure_1_403(arg0.child, obj34);
          tmp129.ref = arg1.ref;
          arg1.child = tmp129;
          tmp129.return = arg1;
        }
      }
      return tmp129;
    }
    default:
    {
      let _Error9 = Error;
      tag = arg1.tag;
      let text = `Unknown unit of work tag (${tag}`;
      let text1 = `Unknown unit of work tag (${tag}). This error is likely caused by a bug in React. Please file an issue.`;
      ErrorResult = Error(`Unknown unit of work tag (${tag}). This error is likely caused by a bug in React. Please file an issue.`);
      throw ErrorResult;
    }
  }
}
