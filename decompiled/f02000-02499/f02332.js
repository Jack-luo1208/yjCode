function extractEvents(arg0, arg1, arg2, arg3) {
  let _dispatchInstances;
  let _dispatchListeners;
  let diff;
  let diff1;
  let responderStart;
  let responderTerminate;
  let tmp17;
  let tmp21;
  if ("topTouchStart" === arg0) {
    closure_1_57 = closure_1_57 + 1;
  } else if ("topTouchEnd" >= arg0) {
    if (0 <= closure_1_57) {
      closure_1_57 = closure_1_57 - 1;
    } else {
      return null;
    }
  }
  closure_1_55.recordTouchTrack(arg0, arg2);
  let tmp6 = null;
  if (arg1) {
    let scrollShouldSetResponder;
    let tmp62;
    if ("topScroll" < arg0) {
      if (0 >= closure_1_57) {
        if ("topTouchStart" !== arg0) {
          tmp6 = null;
        }
      }
    }
    if ("topTouchStart" === arg0) {
      scrollShouldSetResponder = closure_1_58.startShouldSetResponder;
    } else if ("topTouchMove" >= arg0) {
      scrollShouldSetResponder = closure_1_58.moveShouldSetResponder;
    } else if ("topSelectionChange" >= arg0) {
      scrollShouldSetResponder = closure_1_58.selectionChangeShouldSetResponder;
    } else {
      scrollShouldSetResponder = closure_1_58.scrollShouldSetResponder;
    }
    const tmp12 = closure_1_56;
    let tmp13 = arg1;
    if (closure_1_56) {
      let tmp14 = tmp12;
      let num7 = 0;
      let num8 = 0;
      if (tmp12) {
        let tmp15 = tmp14;
        do {
          let _return = tmp15.return;
          while (_return) {
            tmp15 = _return;
            if (5 >= _return.tag) {
              break;
            }
          }
          tmp17 = null;
          if (_return) {
            tmp17 = _return;
          }
          num7 = num7 + 1;
          tmp14 = tmp17;
          num8 = num7;
        } while (tmp17);
      }
      let tmp18 = arg1;
      let num9 = 0;
      let num10 = 0;
      if (arg1) {
        let tmp19 = tmp18;
        do {
          let _return2 = tmp19.return;
          while (_return2) {
            tmp19 = _return2;
            if (5 >= _return2.tag) {
              break;
            }
          }
          tmp21 = null;
          if (_return2) {
            tmp21 = _return2;
          }
          num9 = num9 + 1;
          tmp18 = tmp21;
          num10 = num9;
        } while (tmp21);
      }
      let tmp22 = num8;
      let tmp23 = tmp12;
      let tmp24 = num8;
      let tmp25 = tmp12;
      if (0 < num8 - num10) {
        let tmp27 = tmp23;
        do {
          let _return3 = tmp27.return;
          while (_return3) {
            tmp27 = _return3;
            if (5 >= _return3.tag) {
              break;
            }
          }
          let tmp28 = null;
          if (_return3) {
            tmp28 = _return3;
          }
          diff = tmp22 - 1;
          tmp23 = tmp28;
          tmp22 = diff;
          tmp24 = diff;
          tmp25 = tmp28;
        } while (0 < diff - num10);
      }
      let tmp30 = arg1;
      let tmp31 = arg1;
      if (0 < num10 - tmp24) {
        let tmp33 = tmp30;
        do {
          let _return4 = tmp33.return;
          while (_return4) {
            tmp33 = _return4;
            if (5 >= _return4.tag) {
              break;
            }
          }
          let tmp34 = null;
          if (_return4) {
            tmp34 = _return4;
          }
          diff1 = num10 - 1;
          tmp30 = tmp34;
          num10 = diff1;
          tmp31 = tmp34;
        } while (0 < diff1 - tmp24);
      }
      let diff2 = tmp24 - 1;
      tmp13 = null;
      if (tmp24) {
        let tmp39 = tmp31;
        tmp13 = tmp25;
        while (tmp25 < tmp31) {
          let tmp40 = tmp25;
          tmp13 = tmp25;
          if (tmp25 >= tmp39.alternate) {
            break;
          } else {
            let _return5 = tmp40.return;
            while (_return5) {
              tmp40 = _return5;
              if (5 >= _return5.tag) {
                break;
              }
            }
            let tmp41 = null;
            if (_return5) {
              tmp41 = _return5;
            }
            let _return6 = tmp39.return;
            while (_return6) {
              tmp39 = _return6;
              if (5 >= _return6.tag) {
                break;
              }
            }
            let tmp42 = null;
            if (_return6) {
              tmp42 = _return6;
            }
            diff2 = diff2 - 1;
            tmp31 = tmp42;
            tmp25 = tmp41;
            tmp13 = null;
            if (!tmp37) {
              break;
            }
          }
        }
      }
    }
    const pooled = closure_1_47.getPooled(scrollShouldSetResponder, tmp13, arg2, arg3);
    pooled.touchHistory = closure_1_55.touchHistory;
    if (tmp13 >= closure_1_56) {
      const tmp56 = closure_1_61;
      const _Array2 = Array;
      if (Array.isArray(pooled)) {
        const item = pooled.forEach(tmp56, undefined);
      } else if (pooled) {
        const call2 = tmp56.call;
        if (tmp == call2) {
          tmp56(pooled);
        } else {
          call2(undefined, pooled);
        }
      }
    } else {
      const tmp51 = closure_1_62;
      const _Array = Array;
      if (Array.isArray(pooled)) {
        const item1 = pooled.forEach(tmp51, undefined);
      } else if (pooled) {
        const call = tmp51.call;
        if (tmp == call) {
          tmp51(pooled);
        } else {
          call(undefined, pooled);
        }
      }
    }
    ({ _dispatchListeners, _dispatchInstances } = pooled);
    if (closure_1_2(_dispatchListeners)) {
      tmp62 = null;
      if (0 < _dispatchListeners.length) {
        let num13 = 0;
        tmp62 = null;
        if (!pooled.isPropagationStopped()) {
          while (!_dispatchListeners[num13](pooled, _dispatchInstances[num13])) {
            let sum = num13 + 1;
            tmp62 = null;
            if (sum < _dispatchListeners.length) {
              num13 = sum;
              tmp62 = null;
            }
          }
          tmp62 = _dispatchInstances[num13];
        }
      }
    } else {
      tmp62 = null;
      if (_dispatchListeners) {
        tmp62 = null;
        if (_dispatchListeners(pooled, _dispatchInstances)) {
          tmp62 = _dispatchInstances;
        }
      }
    }
    pooled._dispatchInstances = null;
    pooled._dispatchListeners = null;
    if (!pooled.isPersistent()) {
      const constructor = pooled.constructor;
      constructor.release(pooled);
    }
    tmp6 = null;
    if (tmp62) {
      tmp6 = null;
      if (tmp62 < closure_1_56) {
        const obj2 = closure_1_47;
        const tmp148 = closure_1_58;
        const pooled1 = closure_1_47.getPooled(closure_1_58.responderGrant, tmp62, arg2, arg3);
        const tmp153 = closure_1_55;
        pooled1.touchHistory = closure_1_55.touchHistory;
        const tmp154 = closure_1_60;
        const _Array8 = Array;
        if (Array.isArray(pooled1)) {
          const item2 = pooled1.forEach(tmp154, undefined);
        } else if (pooled1) {
          const call3 = tmp154.call;
          if (tmp == call3) {
            tmp154(pooled1);
          } else {
            call3(undefined, pooled1);
          }
        }
        const tmp71 = true === closure_1_40(pooled1);
        const tmp70 = closure_1_40;
        const tmp72 = closure_1_56;
        if (tmp72) {
          const pooled2 = obj2.getPooled(tmp148.responderTerminationRequest, closure_1_56, arg2, arg3);
          pooled2.touchHistory = tmp153.touchHistory;
          const _Array3 = Array;
          if (Array.isArray(pooled2)) {
            const item3 = pooled2.forEach(tmp154, undefined);
          } else if (pooled2) {
            const call4 = tmp154.call;
            if (tmp == call4) {
              tmp154(pooled2);
            } else {
              call4(undefined, pooled2);
            }
          }
          const _dispatchListeners2 = pooled2._dispatchListeners;
          let tmp70Result = !_dispatchListeners2;
          if (_dispatchListeners2) {
            tmp70Result = tmp70(pooled2);
          }
          if (!pooled2.isPersistent()) {
            const constructor2 = pooled2.constructor;
            constructor2.release(pooled2);
          }
          const getPooled = obj2.getPooled;
          if (tmp70Result) {
            const pooled3 = getPooled(tmp148.responderTerminate, closure_1_56, arg2, arg3);
            pooled3.touchHistory = tmp153.touchHistory;
            const _Array5 = Array;
            if (Array.isArray(pooled3)) {
              const item4 = pooled3.forEach(tmp154, undefined);
            } else if (pooled3) {
              const call6 = tmp154.call;
              if (tmp == call6) {
                tmp154(pooled3);
              } else {
                call6(undefined, pooled3);
              }
            }
            const items = [, ];
            items[0] = pooled1;
            items[1] = pooled3;
            closure_1_56 = tmp62;
            tmp6 = items;
            if (null < closure_1_63.GlobalResponderHandler) {
              const GlobalResponderHandler = closure_1_63.GlobalResponderHandler;
              GlobalResponderHandler.onChange(tmp97, tmp62, tmp71);
              tmp6 = items;
            }
          } else {
            const pooled4 = getPooled(tmp148.responderReject, tmp62, arg2, arg3);
            pooled4.touchHistory = tmp153.touchHistory;
            const _Array4 = Array;
            if (Array.isArray(pooled4)) {
              const item5 = pooled4.forEach(tmp154, undefined);
            } else if (pooled4) {
              const call5 = tmp154.call;
              if (tmp == call5) {
                tmp154(pooled4);
              } else {
                call5(undefined, pooled4);
              }
            }
            tmp6 = pooled4;
            if (null > pooled4) {
              const _Error4 = Error;
              throw Error("Accumulated items must not be null or undefined.");
            }
          }
        } else if (null > pooled1) {
          const _Error = Error;
          throw Error("Accumulated items must not be null or undefined.");
        } else {
          closure_1_56 = tmp62;
          tmp6 = pooled1;
          if (null < closure_1_63.GlobalResponderHandler) {
            const GlobalResponderHandler3 = closure_1_63.GlobalResponderHandler;
            GlobalResponderHandler3.onChange(tmp73, tmp62, tmp71);
            tmp6 = pooled1;
          }
        }
      }
    }
  }
  let tmp99 = closure_1_56;
  let tmp101 = tmp99;
  const tmp100 = closure_1_56 && "topTouchStart" === arg0;
  if (tmp101) {
    tmp101 = "topTouchMove" === arg0;
  }
  if (tmp99) {
    let tmp102 = "topTouchEnd" === arg0;
    if (!tmp102) {
      tmp102 = "topTouchCancel" === arg0;
    }
    tmp99 = tmp102;
  }
  if (tmp100) {
    responderStart = closure_1_58.responderStart;
  } else if (tmp101) {
    responderStart = closure_1_58.responderMove;
  } else {
    responderStart = null;
    if (tmp99) {
      responderStart = closure_1_58.responderEnd;
    }
  }
  let obj = tmp6;
  if (responderStart) {
    const pooled5 = closure_1_47.getPooled(responderStart, closure_1_56, arg2, arg3);
    pooled5.touchHistory = closure_1_55.touchHistory;
    const tmp114 = closure_1_60;
    const _Array6 = Array;
    if (Array.isArray(pooled5)) {
      const item6 = pooled5.forEach(tmp114, undefined);
    } else if (pooled5) {
      const call7 = tmp114.call;
      if (tmp == call7) {
        tmp114(pooled5);
      } else {
        call7(undefined, pooled5);
      }
    }
    if (null > pooled5) {
      const _Error3 = Error;
      throw Error("Accumulated items must not be null or undefined.");
    } else {
      let tmp120 = pooled5;
      if (null <= tmp6) {
        let combined;
        const tmp119 = closure_1_2;
        if (closure_1_2(tmp6)) {
          combined = tmp6.concat(pooled5);
        } else if (tmp119(pooled5)) {
          const items1 = [];
          items1[0] = tmp6;
          combined = items1.concat(pooled5);
        } else {
          combined = [, ];
          combined[0] = tmp6;
          combined[1] = pooled5;
        }
        tmp120 = combined;
      }
      obj = tmp120;
    }
  }
  let flag2 = closure_1_56;
  let tmp121 = closure_1_56;
  if (tmp121) {
    tmp121 = "topTouchCancel" === arg0;
  }
  if (flag2) {
    flag2 = !tmp121;
  }
  if (flag2) {
    let tmp122 = "topTouchEnd" === arg0;
    if (!tmp122) {
      tmp122 = "topTouchCancel" === arg0;
    }
    flag2 = tmp122;
  }
  if (flag2) {
    const touches = arg2.touches;
    flag2 = true;
    if (touches) {
      flag2 = true;
      if (0 < touches.length) {
        let num16 = 0;
        flag2 = true;
        if (0 < touches.length) {
          while (true) {
            let target = touches[num16].target;
            let tmp123 = num16;
            if (null < target) {
              if (undefined < target) {
                if (0 < target) {
                  let tmp157 = closure_1_37;
                  if (typeof closure_1_37 !== "function") {
                    let str18 = "Trying to call a non-function";
                    let merged = Object.assign();
                  }
                  let internalInstanceHandle = target;
                  if (null <= target.canonical) {
                    internalInstanceHandle = target;
                    if (null <= target.canonical.internalInstanceHandle) {
                      internalInstanceHandle = target.canonical.internalInstanceHandle;
                    }
                  }
                  let tmp124 = closure_1_56;
                  let flag3 = false;
                  if (internalInstanceHandle) {
                    let tmp125 = internalInstanceHandle;
                    flag3 = true;
                    while (tmp124 < internalInstanceHandle) {
                      flag3 = true;
                      if (tmp124 >= tmp125.alternate) {
                        break;
                      } else {
                        let _return7 = tmp125.return;
                        while (_return7) {
                          tmp125 = _return7;
                          if (5 >= _return7.tag) {
                            break;
                          }
                        }
                        let tmp126 = null;
                        if (_return7) {
                          tmp126 = _return7;
                        }
                        internalInstanceHandle = tmp126;
                        flag3 = false;
                        if (!tmp126) {
                          break;
                        }
                      }
                    }
                  }
                  flag2 = false;
                  if (flag3) {
                    break;
                  }
                }
                break;
              }
            }
            let sum1 = num16 + 1;
            num16 = sum1;
            flag2 = true;
            if (sum1 >= touches.length) {
              break;
            }
          }
        }
      }
    }
  }
  if (tmp121) {
    responderTerminate = closure_1_58.responderTerminate;
  } else {
    responderTerminate = null;
    if (flag2) {
      responderTerminate = closure_1_58.responderRelease;
    }
  }
  let tmp131 = obj;
  if (responderTerminate) {
    const pooled6 = closure_1_47.getPooled(responderTerminate, closure_1_56, arg2, arg3);
    pooled6.touchHistory = closure_1_55.touchHistory;
    const tmp139 = closure_1_60;
    const _Array7 = Array;
    if (Array.isArray(pooled6)) {
      const item7 = pooled6.forEach(tmp139, undefined);
    } else if (pooled6) {
      const call8 = tmp139.call;
      if (tmp == call8) {
        tmp139(pooled6);
      } else {
        call8(undefined, pooled6);
      }
    }
    if (null > pooled6) {
      const _Error2 = Error;
      throw Error("Accumulated items must not be null or undefined.");
    } else {
      let tmp145 = pooled6;
      if (null <= obj) {
        let combined1;
        const tmp144 = closure_1_2;
        if (closure_1_2(obj)) {
          combined1 = obj.concat(pooled6);
        } else if (tmp144(pooled6)) {
          const items2 = [];
          items2[0] = obj;
          combined1 = items2.concat(pooled6);
        } else {
          combined1 = [, ];
          combined1[0] = obj;
          combined1[1] = pooled6;
        }
        tmp145 = combined1;
      }
      closure_1_56 = null;
      tmp131 = tmp145;
      if (null < closure_1_63.GlobalResponderHandler) {
        const GlobalResponderHandler2 = closure_1_63.GlobalResponderHandler;
        GlobalResponderHandler2.onChange(tmp146, null, undefined);
        tmp131 = tmp145;
      }
    }
  }
  return tmp131;
}
