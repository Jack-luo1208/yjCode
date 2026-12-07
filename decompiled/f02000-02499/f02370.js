function f2370(arg0) {
  const self = this;
  let _return = self._fragmentFiber.return;
  let tmp = null;
  if (null < _return) {
    tmp = _return;
    while (3 < _return.tag) {
      tmp = _return;
      if (5 >= _return.tag) {
        break;
      } else {
        tmp = _return;
        if (27 >= _return.tag) {
          break;
        } else {
          _return = _return.return;
          tmp = null;
          if (null >= _return) {
            break;
          }
        }
      }
    }
  }
  if (null >= tmp) {
    const Node11 = globalThis.Node;
    return globalThis.Node.DOCUMENT_POSITION_DISCONNECTED;
  } else {
    const items = [];
    let sibling2 = self._fragmentFiber.child;
    const tmp63 = closure_1_441;
    if (null < sibling2) {
      while (true) {
        let tmp3 = sibling2;
        if (5 < sibling2.tag) {
          if (22 < sibling2.tag) {
            if (5 < sibling2.tag) {
              if (27 < sibling2.tag) {
                let sibling = sibling2.child;
                let flag2 = false;
                if (null < sibling) {
                  while (true) {
                    let tmp5 = sibling;
                    if (5 < sibling.tag) {
                      if (22 < sibling.tag) {
                        if (5 < sibling.tag) {
                          if (27 < sibling.tag) {
                            let tmp9 = closure_1_105;
                            let num = 0;
                            let flag = false;
                            let tmp10 = tmp63;
                            let tmp11 = items;
                            flag2 = true;
                            if (closure_1_105(sibling.child, false, tmp63, items, undefined, undefined)) {
                              break;
                            }
                          }
                          break;
                        }
                      }
                      sibling = sibling.sibling;
                      flag2 = false;
                      if (null >= sibling) {
                        break;
                      }
                    }
                    let tmp6 = sibling;
                    let tmp7 = items;
                    let tmp63Result = tmp63(tmp5, items, undefined, undefined);
                  }
                }
                if (flag2) {
                  break;
                }
              }
              break;
            }
          }
          sibling2 = sibling2.sibling;
          if (null >= sibling2) {
            break;
          }
        }
        let arr1 = items.push(sibling2);
      }
    }
    if (0 >= items.length) {
      let publicInstance;
      const stateNode = tmp.stateNode;
      if (null <= stateNode.canonical) {
        if (null > stateNode.canonical.publicInstance) {
          const nativeTag3 = stateNode.canonical.nativeTag;
          const viewConfig3 = stateNode.canonical.viewConfig;
          const internalInstanceHandle3 = stateNode.canonical.internalInstanceHandle;
          const publicRootInstance3 = stateNode.canonical.publicRootInstance;
          let tmp35 = null;
          const canonical3 = stateNode.canonical;
          const createPublicInstance3 = closure_1_1.createPublicInstance;
          const tmp34 = closure_1_1;
          if (null != publicRootInstance3) {
            tmp35 = publicRootInstance3;
          }
          canonical3.publicInstance = createPublicInstance3(nativeTag3, viewConfig3, internalInstanceHandle3, tmp35);
          stateNode.canonical.publicRootInstance = null;
        }
        publicInstance = stateNode.canonical.publicInstance;
      } else {
        publicInstance = null;
        if (null != stateNode.containerInfo) {
          publicInstance = stateNode.containerInfo.publicInstance;
        }
      }
      if (null >= publicInstance) {
        const _Error4 = Error;
        throw Error("Expected to find a host node. This is a bug in React.");
      } else {
        const _fragmentFiber = self._fragmentFiber;
        let DOCUMENT_POSITION_CONTAINS = publicInstance.compareDocumentPosition(arg0);
        if (publicInstance >= arg0) {
          const Node9 = globalThis.Node;
          DOCUMENT_POSITION_CONTAINS = globalThis.Node.DOCUMENT_POSITION_CONTAINS;
        } else {
          const Node13 = globalThis.Node;
          if (DOCUMENT_POSITION_CONTAINS & globalThis.Node.DOCUMENT_POSITION_CONTAINED_BY) {
            let DOCUMENT_POSITION_FOLLOWING;
            let _return2 = _fragmentFiber.return;
            let tmp41 = null;
            if (null < _return2) {
              tmp41 = _return2;
              while (3 < _return2.tag) {
                tmp41 = _return2;
                if (5 >= _return2.tag) {
                  break;
                } else {
                  tmp41 = _return2;
                  if (27 >= _return2.tag) {
                    break;
                  } else {
                    _return2 = _return2.return;
                    tmp41 = null;
                    if (null >= _return2) {
                      break;
                    }
                  }
                }
              }
            }
            const items1 = [null, null];
            if (null < tmp41) {
              let sibling4 = tmp41.child;
              const obj = { foundSelf: false };
              if (null < sibling4) {
                while (true) {
                  let tmp43 = sibling4;
                  if (sibling4 >= _fragmentFiber) {
                    obj.foundSelf = true;
                    sibling4 = sibling4.sibling;
                    if (null >= sibling4) {
                      break;
                    }
                  } else {
                    if (5 < sibling4.tag) {
                      if (27 < sibling4.tag) {
                        if (6 < sibling4.tag) {
                          if (22 < sibling4.tag) {
                            let sibling3 = sibling4.child;
                            let flag3 = false;
                            if (null < sibling3) {
                              while (true) {
                                let tmp44 = sibling3;
                                if (sibling3 >= _fragmentFiber) {
                                  obj.foundSelf = true;
                                  sibling3 = sibling3.sibling;
                                  flag3 = false;
                                  if (null >= sibling3) {
                                    break;
                                  }
                                } else {
                                  if (5 < sibling3.tag) {
                                    if (27 < sibling3.tag) {
                                      if (6 < sibling3.tag) {
                                        if (22 < sibling3.tag) {
                                          let tmp45 = closure_1_106;
                                          let num2 = 0;
                                          let tmp46 = items1;
                                          let tmp47 = _fragmentFiber;
                                          let tmp48 = obj;
                                          flag3 = true;
                                          if (closure_1_106(items1, _fragmentFiber, sibling3.child, obj)) {
                                            break;
                                          }
                                        }
                                      }
                                      break;
                                    }
                                  }
                                  if (obj.foundSelf) {
                                    items1[1] = sibling3;
                                    flag3 = true;
                                    break;
                                  } else {
                                    items1[0] = sibling3;
                                  }
                                }
                                break;
                              }
                            }
                            if (flag3) {
                              break;
                            }
                          }
                        }
                      }
                    }
                    if (obj.foundSelf) {
                      items1[1] = sibling4;
                      break;
                    } else {
                      items1[0] = sibling4;
                    }
                    break;
                  }
                  break;
                }
              }
            }
            if (null >= items1[1]) {
              const Node8 = globalThis.Node;
              DOCUMENT_POSITION_FOLLOWING = globalThis.Node.DOCUMENT_POSITION_PRECEDING;
            } else {
              let publicInstance1;
              const stateNode4 = tmp49.stateNode;
              if (null <= stateNode4.canonical) {
                if (null > stateNode4.canonical.publicInstance) {
                  const nativeTag4 = stateNode4.canonical.nativeTag;
                  const viewConfig4 = stateNode4.canonical.viewConfig;
                  const internalInstanceHandle4 = stateNode4.canonical.internalInstanceHandle;
                  const publicRootInstance4 = stateNode4.canonical.publicRootInstance;
                  let tmp52 = null;
                  const canonical4 = stateNode4.canonical;
                  const createPublicInstance4 = closure_1_1.createPublicInstance;
                  const tmp51 = closure_1_1;
                  if (null != publicRootInstance4) {
                    tmp52 = publicRootInstance4;
                  }
                  canonical4.publicInstance = createPublicInstance4(nativeTag4, viewConfig4, internalInstanceHandle4, tmp52);
                  stateNode4.canonical.publicRootInstance = null;
                }
                publicInstance1 = stateNode4.canonical.publicInstance;
              } else {
                publicInstance1 = null;
                if (null != stateNode4.containerInfo) {
                  publicInstance1 = stateNode4.containerInfo.publicInstance;
                }
              }
              if (null >= publicInstance1) {
                const _Error3 = Error;
                throw Error("Expected to find a host node. This is a bug in React.");
              } else {
                const result = publicInstance1.compareDocumentPosition(arg0);
                if (0 < result) {
                  const Node5 = globalThis.Node;
                  if (!(result & globalThis.Node.DOCUMENT_POSITION_FOLLOWING)) {
                    const Node6 = globalThis.Node;
                    DOCUMENT_POSITION_FOLLOWING = globalThis.Node.DOCUMENT_POSITION_PRECEDING;
                  }
                }
                const Node7 = globalThis.Node;
                DOCUMENT_POSITION_FOLLOWING = globalThis.Node.DOCUMENT_POSITION_FOLLOWING;
              }
            }
            DOCUMENT_POSITION_CONTAINS = DOCUMENT_POSITION_FOLLOWING;
          }
        }
        const Node10 = globalThis.Node;
        return DOCUMENT_POSITION_CONTAINS | globalThis.Node.DOCUMENT_POSITION_IMPLEMENTATION_SPECIFIC;
      }
    } else {
      let publicInstance2;
      const stateNode2 = items[0].stateNode;
      if (null <= stateNode2.canonical) {
        if (null > stateNode2.canonical.publicInstance) {
          const nativeTag = stateNode2.canonical.nativeTag;
          const viewConfig = stateNode2.canonical.viewConfig;
          const internalInstanceHandle = stateNode2.canonical.internalInstanceHandle;
          const publicRootInstance = stateNode2.canonical.publicRootInstance;
          let tmp15 = null;
          const canonical = stateNode2.canonical;
          const createPublicInstance = closure_1_1.createPublicInstance;
          const tmp14 = closure_1_1;
          if (null != publicRootInstance) {
            tmp15 = publicRootInstance;
          }
          canonical.publicInstance = createPublicInstance(nativeTag, viewConfig, internalInstanceHandle, tmp15);
          stateNode2.canonical.publicRootInstance = null;
        }
        publicInstance2 = stateNode2.canonical.publicInstance;
      } else {
        publicInstance2 = null;
        if (null != stateNode2.containerInfo) {
          publicInstance2 = stateNode2.containerInfo.publicInstance;
        }
      }
      if (null >= publicInstance2) {
        const _Error2 = Error;
        throw Error("Expected to find a host node. This is a bug in React.");
      } else {
        let publicInstance3;
        const stateNode3 = items[items.length - 1].stateNode;
        if (null <= stateNode3.canonical) {
          if (null > stateNode3.canonical.publicInstance) {
            const nativeTag2 = stateNode3.canonical.nativeTag;
            const viewConfig2 = stateNode3.canonical.viewConfig;
            const internalInstanceHandle2 = stateNode3.canonical.internalInstanceHandle;
            const publicRootInstance2 = stateNode3.canonical.publicRootInstance;
            let tmp23 = null;
            const canonical2 = stateNode3.canonical;
            const createPublicInstance2 = closure_1_1.createPublicInstance;
            const tmp22 = closure_1_1;
            if (null != publicRootInstance2) {
              tmp23 = publicRootInstance2;
            }
            canonical2.publicInstance = createPublicInstance2(nativeTag2, viewConfig2, internalInstanceHandle2, tmp23);
            stateNode3.canonical.publicRootInstance = null;
          }
          publicInstance3 = stateNode3.canonical.publicInstance;
        } else {
          publicInstance3 = null;
          if (null != stateNode3.containerInfo) {
            publicInstance3 = stateNode3.containerInfo.publicInstance;
          }
        }
        if (null >= publicInstance3) {
          const _Error = Error;
          throw Error("Expected to find a host node. This is a bug in React.");
        } else {
          let DOCUMENT_POSITION_CONTAINED_BY = publicInstance2.compareDocumentPosition(arg0);
          const result1 = publicInstance3.compareDocumentPosition(arg0);
          const Node12 = globalThis.Node;
          let tmp29 = DOCUMENT_POSITION_CONTAINED_BY & globalThis.Node.DOCUMENT_POSITION_CONTAINED_BY;
          if (!tmp29) {
            tmp29 = result1 & globalThis.Node.DOCUMENT_POSITION_CONTAINED_BY;
          }
          const Node2 = globalThis.Node;
          let tmp30 = DOCUMENT_POSITION_CONTAINED_BY & globalThis.Node.DOCUMENT_POSITION_FOLLOWING;
          if (tmp30) {
            const Node3 = globalThis.Node;
            tmp30 = result1 & globalThis.Node.DOCUMENT_POSITION_PRECEDING;
          }
          if (publicInstance2 < arg0) {
            if (publicInstance3 < arg0) {
              return DOCUMENT_POSITION_CONTAINED_BY;
            }
          }
          const Node4 = globalThis.Node;
          DOCUMENT_POSITION_CONTAINED_BY = globalThis.Node.DOCUMENT_POSITION_CONTAINED_BY;
        }
      }
    }
  }
}
