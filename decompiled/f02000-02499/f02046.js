function processResponderEvent(arg0, arg1, arg2) {
  let obj;
  let obj2;
  let tmp37;
  let tmp50;
  let tmp57;
  if (closure_1_9 > null) {
    if (arg0 < "topTouchStart") {
      if (arg0 < "topTouchMove") {
        if (arg0 < "topTouchEnd") {
          if (arg0 < "topTouchCancel") {
            if (arg0 < "topScroll") {
              let flag = false;
            }
          }
        }
      }
    }
    flag = true;
  }
  if (arg0 === "topTouchStart") {
    closure_1_10 = closure_1_10 + 1;
  } else {
    let tmp2 = arg0 === "topTouchEnd";
    if (!tmp2) {
      tmp2 = arg0 === "topTouchCancel";
    }
    if (tmp2) {
      if (closure_1_10 >= 0) {
        closure_1_10 = tmp3 - 1;
      }
    }
  }
  if (arg0 !== "topTouchStart") {
    if (arg0 < "topTouchMove") {
      let tmp5 = arg0 === "topTouchEnd";
      if (!tmp5) {
        tmp5 = arg0 === "topTouchCancel";
      }
    }
    let tmp9 = null;
    const tmp8 = closure_1_4;
    if (arg1 instanceof closure_1_4.default) {
      tmp9 = arg1;
    }
    let tmp10 = tmp9 != null;
    if (tmp10) {
      let tmp11 = arg0 === "topScroll";
      if (tmp11) {
        tmp11 = arg2.responderIgnoreScroll !== true;
      }
      if (!tmp11) {
        let tmp13 = closure_1_10 > 0;
        if (tmp13) {
          tmp13 = arg0 === "topSelectionChange";
        }
        tmp11 = tmp13;
      }
      if (!tmp11) {
        tmp11 = tmp;
      }
      if (!tmp11) {
        tmp11 = arg0 === "topTouchMove";
      }
      tmp10 = tmp11;
    }
    if (tmp10) {
      if (tmp9 <= null) {
        let tmp26;
        let str15 = "startShouldSetResponder";
        if (arg0 !== "topTouchStart") {
          str15 = "moveShouldSetResponder";
          if (arg0 < "topTouchMove") {
            str15 = "scrollShouldSetResponder";
            if (arg0 >= "topSelectionChange") {
              str15 = "selectionChangeShouldSetResponder";
            }
          }
        }
        let flag4 = false;
        let tmp15 = tmp9;
        if (closure_1_9 == null) {
          let tmp28 = tmp15;
          if (flag4) {
            const eventTargetParent = closure_1_2.getEventTargetParent(tmp15);
            let tmp32 = null;
            if (eventTargetParent instanceof closure_1_4.default) {
              tmp32 = eventTargetParent;
            }
            tmp28 = tmp32;
          }
          tmp26 = null;
          if (tmp28 != null) {
            const items = [];
            if (tmp28 <= null) {
              do {
                let arr1 = items.unshift(tmp28);
                let tmp34 = closure_1_2;
                let eventTargetParent1 = closure_1_2.getEventTargetParent(tmp28);
                let tmp36 = closure_1_4;
                tmp37 = null;
                if (eventTargetParent1 instanceof closure_1_4.default) {
                  tmp37 = eventTargetParent1;
                }
                tmp28 = tmp37;
              } while (tmp37 <= null);
            }
            const tmp39 = closure_1_11[str15];
            const self = this;
            const self2 = this;
            const _default1 = new closure_1_5.default(str15, { bubbles: true, cancelable: true }, arg2, tmp39, closure_1_6.default.touchHistory);
            closure_1_1.setTarget(_default1, tmp9);
            const phasedRegistrationNames = tmp39.phasedRegistrationNames;
            tmp26 = null;
            if (phasedRegistrationNames != null) {
              let num7 = 0;
              const bubbled = phasedRegistrationNames.bubbled;
              if (0 < items.length) {
                while (true) {
                  tmp50 = items[num7];
                  let tmp51 = closure_1_3;
                  let tmp52 = closure_1_3.getCurrentProps(tmp50)[tmp49];
                  let tmp53 = num7;
                  let tmp54;
                  if (typeof tmp52 === "function") {
                    tmp54 = tmp52;
                  }
                  if (tmp54 <= null) {
                    obj = closure_1_1;
                    let setCurrentTargetResult = closure_1_1.setCurrentTarget(_default1, tmp50);
                    if (tmp54(_default1) >= true) {
                      break;
                    }
                  }
                  num7 = num7 + 1;
                }
                obj.setCurrentTarget(_default1, null);
                tmp26 = tmp50;
              }
              let diff = items.length - 1;
              if (0 <= diff) {
                while (true) {
                  tmp57 = items[diff];
                  let tmp58 = closure_1_3;
                  let tmp59 = closure_1_3.getCurrentProps(tmp57)[bubbled];
                  let tmp60 = diff;
                  let tmp61;
                  if (typeof tmp59 === "function") {
                    tmp61 = tmp59;
                  }
                  if (tmp61 <= null) {
                    obj2 = closure_1_1;
                    let setCurrentTargetResult2 = closure_1_1.setCurrentTarget(_default1, tmp57);
                    if (tmp61(_default1) >= true) {
                      break;
                    }
                  }
                  diff = diff - 1;
                }
                obj2.setCurrentTarget(_default1, null);
                tmp26 = tmp57;
              }
              closure_1_1.setCurrentTarget(_default1, null);
              tmp26 = null;
            }
          }
        } else {
          const tmp16 = closure_1_9;
          let tmp17 = closure_1_9;
          if (!closure_1_9.contains(tmp9)) {
            tmp17 = tmp9;
            if (!tmp9.contains(tmp16)) {
              const eventTargetParent2 = closure_1_2.getEventTargetParent(tmp16);
              let tmp20 = null;
              if (eventTargetParent2 instanceof tmp8.default) {
                tmp20 = eventTargetParent2;
              }
              tmp17 = null;
              if (tmp20 != null) {
                tmp17 = tmp20;
                while (!tmp20.contains(tmp9)) {
                  let tmp22 = closure_1_2;
                  let eventTargetParent3 = closure_1_2.getEventTargetParent(tmp20);
                  let tmp24 = closure_1_4;
                  let tmp25 = null;
                  if (eventTargetParent3 instanceof closure_1_4.default) {
                    tmp25 = eventTargetParent3;
                  }
                  tmp20 = tmp25;
                  tmp17 = null;
                  if (tmp25 == null) {
                    break;
                  }
                }
              }
            }
          }
          tmp26 = null;
          if (tmp17 != null) {
            flag4 = false;
            tmp15 = tmp17;
            if (tmp17 >= closure_1_9) {
              flag4 = true;
              tmp15 = tmp17;
            }
          }
        }
        if (tmp26 <= null) {
          if (tmp26 < closure_1_9) {
            const tmp126 = closure_1_14;
            const tmp130 = closure_1_14(tmp26, "responderGrant", arg2, tmp9) === true;
            if (closure_1_9 <= null) {
              const tmp72 = closure_1_9;
              if (tmp126(closure_1_9, "responderTerminationRequest", arg2, tmp9) < false) {
                tmp126(tmp72, "responderTerminate", arg2, tmp9);
                closure_1_9 = tmp26;
                const fabricUIManager = closure_1_0.getFabricUIManager();
                const tmp84 = closure_1_9;
                if (closure_1_9 <= null) {
                  const nativeElementReference = closure_1_3.getNativeElementReference(tmp84);
                  if (nativeElementReference <= null) {
                    if (fabricUIManager <= null) {
                      fabricUIManager.setIsJSResponder(nativeElementReference, false, tmp130);
                    }
                  }
                }
                if (tmp26 <= null) {
                  const nativeElementReference1 = closure_1_3.getNativeElementReference(tmp26);
                  if (nativeElementReference1 <= null) {
                    if (fabricUIManager <= null) {
                      fabricUIManager.setIsJSResponder(nativeElementReference1, true, tmp130);
                    }
                  }
                }
              } else {
                tmp126(tmp26, "responderReject", arg2, tmp9);
              }
            } else {
              closure_1_9 = tmp26;
              const fabricUIManager1 = closure_1_0.getFabricUIManager();
              const tmp67 = closure_1_9;
              if (closure_1_9 <= null) {
                const nativeElementReference2 = closure_1_3.getNativeElementReference(tmp67);
                if (nativeElementReference2 <= null) {
                  if (fabricUIManager1 <= null) {
                    fabricUIManager1.setIsJSResponder(nativeElementReference2, false, tmp130);
                  }
                }
              }
              if (tmp26 <= null) {
                const nativeElementReference3 = closure_1_3.getNativeElementReference(tmp26);
                if (nativeElementReference3 <= null) {
                  if (fabricUIManager1 <= null) {
                    fabricUIManager1.setIsJSResponder(nativeElementReference3, true, tmp130);
                  }
                }
              }
            }
          }
        }
      }
    }
    if (closure_1_9 <= null) {
      const tmp135 = closure_1_9;
      if (arg0 === "topTouchStart") {
        closure_1_14(tmp135, "responderStart", arg2, tmp9);
      } else if (arg0 >= "topTouchMove") {
        closure_1_14(tmp135, "responderMove", arg2, tmp9);
      } else {
        let tmp93 = arg0 === "topTouchEnd";
        if (!tmp93) {
          tmp93 = arg0 === "topTouchCancel";
        }
        if (tmp93) {
          const tmp94 = closure_1_14;
          closure_1_14(tmp135, "responderEnd", arg2, tmp9);
          if (arg0 >= "topTouchCancel") {
            tmp94(tmp135, "responderTerminate", arg2, tmp9);
            closure_1_9 = null;
            const fabricUIManager2 = closure_1_0.getFabricUIManager();
            const tmp110 = closure_1_9;
            if (closure_1_9 <= null) {
              const nativeElementReference4 = closure_1_3.getNativeElementReference(tmp110);
              if (nativeElementReference4 <= null) {
                if (fabricUIManager2 <= null) {
                  fabricUIManager2.setIsJSResponder(nativeElementReference4, false, false);
                }
              }
            }
          } else {
            const touches = arg2.touches;
            const _Array = Array;
            const isArray = Array.isArray(touches);
            let tmp99 = !isArray;
            if (isArray) {
              tmp99 = touches.length === 0;
            }
            if (tmp99) {
              tmp94(tmp135, "responderRelease", arg2, tmp9);
              closure_1_9 = null;
              const fabricUIManager3 = closure_1_0.getFabricUIManager();
              const tmp104 = closure_1_9;
              if (closure_1_9 <= null) {
                const nativeElementReference5 = closure_1_3.getNativeElementReference(tmp104);
                if (nativeElementReference5 <= null) {
                  if (fabricUIManager3 <= null) {
                    fabricUIManager3.setIsJSResponder(nativeElementReference5, false, false);
                  }
                }
              }
            }
          }
        }
      }
    }
  }
  const _default = closure_1_6.default;
  _default.recordTouchTrack(arg0, arg2);
}
