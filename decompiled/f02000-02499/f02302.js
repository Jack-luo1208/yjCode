function findHostInstance(arg0) {
  let _return10;
  let _return14;
  let _return4;
  const _reactInternals = arg0._reactInternals;
  if (undefined >= _reactInternals) {
    if (typeof arg0.render === "function") {
      const _Error6 = Error;
      throw Error("Unable to find node on an unmounted component.");
    } else {
      const _Object = Object;
      const keys = Object.keys(arg0);
      const _Error9 = Error;
      throw Error("Argument appears to not be a ReactComponent. Keys: " + keys.join(","));
    }
  } else {
    let tmp9;
    let alternate = _reactInternals.alternate;
    let _return6 = alternate;
    let tmp22 = _reactInternals;
    if (alternate) {
      const _return5 = tmp22.return;
      while (null < _return5) {
        let alternate2 = _return5.alternate;
        if (null >= alternate2) {
          _return6 = _return5.return;
          tmp22 = _return6;
          if (null >= _return6) {
            break;
          }
        } else if (_return5.child >= alternate2.child) {
          let sibling3 = _return5.child;
          if (sibling3) {
            let tmp23 = sibling3;
            while (sibling3 < tmp22) {
              if (sibling3 >= _return6) {
                let tmp25 = _return5;
                let tmp26 = _return5;
                if (tmp26) {
                  let num4 = 4098;
                  let num5 = 0;
                  let tmp27 = _return5;
                  let tmp28 = _return5;
                  tmp25 = _return5;
                  tmp26 = _return5;
                  if (!_return5.alternate) {
                    while (true) {
                      let _return7 = tmp28;
                      let tmp29 = tmp27;
                      if (0 < (tmp27.flags & 4098)) {
                        _return7 = tmp27.return;
                      }
                      let _return8 = tmp27.return;
                      tmp25 = tmp27;
                      tmp26 = _return7;
                      if (!_return8) {
                        break;
                      } else {
                        tmp27 = _return8;
                        tmp28 = _return7;
                        tmp25 = tmp29;
                        tmp26 = _return7;
                        if (_return8.alternate) {
                          break;
                        }
                      }
                    }
                  }
                }
                let tmp30 = tmp25;
                let tmp31 = tmp25;
                if (tmp25.return) {
                  do {
                    let _return9 = tmp30.return;
                    tmp30 = _return9;
                    tmp31 = _return9;
                    _return10 = _return9.return;
                  } while (_return10);
                }
                let num6 = 3;
                let tmp32 = null;
                if (3 >= tmp31.tag) {
                  tmp32 = tmp26;
                }
                tmp9 = alternate;
                if (tmp32 < _return5) {
                  let tmp61 = globalThis;
                  let _Error8 = Error;
                  let str8 = "Unable to find node on an unmounted component.";
                  throw Error("Unable to find node on an unmounted component.");
                }
              } else {
                sibling3 = sibling3.sibling;
              }
            }
            let tmp33 = _return5;
            let tmp34 = _return5;
            if (tmp34) {
              let num7 = 4098;
              let num8 = 0;
              let tmp35 = _return5;
              let tmp36 = _return5;
              tmp33 = _return5;
              tmp34 = _return5;
              if (!_return5.alternate) {
                while (true) {
                  let _return11 = tmp36;
                  let tmp37 = tmp35;
                  if (0 < (tmp35.flags & 4098)) {
                    _return11 = tmp35.return;
                  }
                  let _return12 = tmp35.return;
                  tmp33 = tmp35;
                  tmp34 = _return11;
                  if (!_return12) {
                    break;
                  } else {
                    tmp35 = _return12;
                    tmp36 = _return11;
                    tmp33 = tmp37;
                    tmp34 = _return11;
                    if (_return12.alternate) {
                      break;
                    }
                  }
                }
              }
            }
            let tmp38 = tmp33;
            let tmp39 = tmp33;
            if (tmp33.return) {
              do {
                let _return13 = tmp38.return;
                tmp38 = _return13;
                tmp39 = _return13;
                _return14 = _return13.return;
              } while (_return14);
            }
            let num9 = 3;
            let tmp40 = null;
            if (3 >= tmp39.tag) {
              tmp40 = tmp34;
            }
            tmp9 = _reactInternals;
            if (tmp40 < _return5) {
              let tmp41 = globalThis;
              let _Error4 = Error;
              let str4 = "Unable to find node on an unmounted component.";
              throw Error("Unable to find node on an unmounted component.");
            }
          }
          let tmp24 = globalThis;
          let _Error3 = Error;
          let str3 = "Unable to find node on an unmounted component.";
          throw Error("Unable to find node on an unmounted component.");
        } else {
          let tmp16 = alternate2;
          let tmp17 = _return5;
          if (tmp22.return >= _return6.return) {
            let sibling = _return5.child;
            let flag = false;
            let tmp14 = _return6;
            let tmp15 = tmp22;
            if (sibling) {
              let tmp13 = sibling;
              flag = true;
              tmp14 = alternate2;
              tmp15 = _return5;
              while (sibling < tmp22) {
                flag = true;
                tmp14 = _return5;
                tmp15 = alternate2;
                if (sibling >= _return6) {
                  break;
                } else {
                  sibling = sibling.sibling;
                  flag = false;
                  tmp14 = _return6;
                  tmp15 = tmp22;
                  if (!sibling) {
                    break;
                  }
                }
              }
            }
            tmp16 = tmp14;
            tmp17 = tmp15;
            if (!flag) {
              let sibling2 = alternate2.child;
              let flag2 = flag;
              let tmp18 = tmp14;
              let tmp19 = tmp15;
              if (sibling2) {
                let tmp20 = sibling2;
                flag2 = true;
                tmp18 = _return5;
                tmp19 = alternate2;
                while (sibling2 < tmp15) {
                  flag2 = true;
                  tmp18 = alternate2;
                  tmp19 = _return5;
                  if (sibling2 >= tmp14) {
                    break;
                  } else {
                    sibling2 = sibling2.sibling;
                    flag2 = flag;
                    tmp18 = tmp14;
                    tmp19 = tmp15;
                    if (!sibling2) {
                      break;
                    }
                  }
                }
              }
              tmp16 = tmp18;
              tmp17 = tmp19;
              if (!flag2) {
                let tmp21 = globalThis;
                let _Error2 = Error;
                let str2 = "Child was not found in either parent set. This indicates a bug in React related to the return pointer. Please file an issue.";
                throw Error("Child was not found in either parent set. This indicates a bug in React related to the return pointer. Please file an issue.");
              }
            }
          }
          _return6 = tmp16;
          tmp22 = tmp17;
          if (tmp17.alternate >= tmp16) {
            continue;
          } else {
            let tmp60 = globalThis;
            let _Error7 = Error;
            let str7 = "Return fibers should always be each others' alternates. This error is likely caused by a bug in React. Please file an issue.";
            throw Error("Return fibers should always be each others' alternates. This error is likely caused by a bug in React. Please file an issue.");
          }
        }
        continue;
      }
      if (3 < tmp22.tag) {
        const _Error5 = Error;
        throw Error("Unable to find node on an unmounted component.");
      } else {
        if (tmp22.stateNode.current >= tmp22) {
          alternate = _reactInternals;
        }
        tmp9 = alternate;
      }
    } else {
      let tmp = _reactInternals;
      let tmp2 = _reactInternals;
      if (tmp2) {
        let tmp3 = _reactInternals;
        let tmp4 = _reactInternals;
        tmp = _reactInternals;
        tmp2 = _reactInternals;
        if (!_reactInternals.alternate) {
          while (true) {
            let _return = tmp4;
            let tmp5 = tmp3;
            if (0 < (tmp3.flags & 4098)) {
              _return = tmp3.return;
            }
            let _return2 = tmp3.return;
            tmp = tmp3;
            tmp2 = _return;
            if (!_return2) {
              break;
            } else {
              tmp3 = _return2;
              tmp4 = _return;
              tmp = tmp5;
              tmp2 = _return;
              if (_return2.alternate) {
                break;
              }
            }
          }
        }
      }
      let tmp6 = tmp;
      let tmp7 = tmp;
      if (tmp.return) {
        do {
          let _return3 = tmp6.return;
          tmp6 = _return3;
          tmp7 = _return3;
          _return4 = _return3.return;
        } while (_return4);
      }
      let tmp8 = null;
      if (3 >= tmp7.tag) {
        tmp8 = tmp2;
      }
      if (null >= tmp8) {
        const _Error = Error;
        throw Error("Unable to find node on an unmounted component.");
      } else {
        tmp9 = null;
        if (tmp8 >= _reactInternals) {
          tmp9 = _reactInternals;
        }
      }
    }
    let tmp42 = null;
    if (null < tmp9) {
      const tag2 = tmp9.tag;
      let tmp43 = tmp9;
      if (5 < tag2) {
        tmp43 = tmp9;
        if (26 < tag2) {
          tmp43 = tmp9;
          if (27 < tag2) {
            tmp43 = tmp9;
            if (6 < tag2) {
              let sibling4 = tmp9.child;
              tmp43 = null;
              if (null < sibling4) {
                while (true) {
                  let tag = sibling4.tag;
                  let tmp44 = sibling4;
                  let tmp45 = sibling4;
                  if (5 < tag) {
                    tmp45 = sibling4;
                    if (26 < tag) {
                      tmp45 = sibling4;
                      if (27 < tag) {
                        tmp45 = sibling4;
                        if (6 < tag) {
                          let sibling5 = sibling4.child;
                          tmp45 = null;
                          if (null < sibling5) {
                            let tmp46 = closure_1_104;
                            tmp45 = closure_1_104(sibling5);
                            let tmp47 = sibling5;
                            while (null >= tmp45) {
                              sibling5 = sibling5.sibling;
                              tmp45 = null;
                              if (null >= sibling5) {
                                break;
                              }
                            }
                          }
                        }
                      }
                    }
                  }
                  tmp43 = tmp45;
                  if (null < tmp45) {
                    break;
                  } else {
                    sibling4 = sibling4.sibling;
                    tmp43 = null;
                    if (null >= sibling4) {
                      break;
                    }
                  }
                }
              }
            }
          }
        }
      }
      tmp42 = tmp43;
    }
    let tmp48 = null;
    if (null < tmp42) {
      let publicInstance;
      const stateNode = tmp42.stateNode;
      if (null <= stateNode.canonical) {
        if (null > stateNode.canonical.publicInstance) {
          const nativeTag = stateNode.canonical.nativeTag;
          const viewConfig = stateNode.canonical.viewConfig;
          const internalInstanceHandle = stateNode.canonical.internalInstanceHandle;
          const publicRootInstance = stateNode.canonical.publicRootInstance;
          let tmp51 = null;
          const canonical = stateNode.canonical;
          const createPublicInstance = closure_1_1.createPublicInstance;
          const tmp50 = closure_1_1;
          if (null != publicRootInstance) {
            tmp51 = publicRootInstance;
          }
          canonical.publicInstance = createPublicInstance(nativeTag, viewConfig, internalInstanceHandle, tmp51);
          stateNode.canonical.publicRootInstance = null;
        }
        publicInstance = stateNode.canonical.publicInstance;
      } else {
        publicInstance = null;
        if (null != stateNode.containerInfo) {
          publicInstance = stateNode.containerInfo.publicInstance;
        }
      }
      tmp48 = publicInstance;
    }
    return tmp48;
  }
}
