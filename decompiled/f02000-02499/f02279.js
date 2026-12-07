function completeUnitOfWork(arg0) {
  let _return;
  let alternate2;
  let tmp = arg0;
  while (0 >= (tmp.flags & 32768)) {
    let sibling17;
    let tag;
    let ErrorResult;
    let type;
    let tmp282;
    let tmp304;
    let flag11;
    let sibling15;
    let tmp305;
    let tmp307;
    let tmp323;
    let tmp324;
    let result;
    let node;
    let tmp314;
    let tmp312;
    let obj1;
    let tmp310;
    let tmp316;
    let current3;
    let sum;
    let tmp292;
    let attributePayload;
    let obj9;
    let tmp298;
    let obj10;
    let tmp299;
    let ErrorResult1;
    let tmp285;
    let tmp15;
    let tmp16;
    let tmp17;
    let diff4;
    let tmp23;
    let diff5;
    let tmp28;
    let tmp29;
    let tmp30;
    let tmp31;
    let diff6;
    let diff7;
    let tmp40;
    let tmp41;
    let tmp43;
    let tmp44;
    let tmp42;
    let tmp45;
    let tmp48;
    let tmp49;
    let tmp50;
    let tmp53;
    let tmp54;
    let updateQueue;
    let tmp55;
    let tmp56;
    let num;
    let tmp57;
    let tmp58;
    let tmp59;
    let tmp60;
    let tmp62;
    let tmp63;
    let pool2;
    let tmp65;
    let pool3;
    let tmp67;
    let tmp68;
    let tmp69;
    let diff8;
    ({ return: _return, alternate: alternate2 } = tmp);
    let tmp357 = closure_1_339;
    let pendingProps = tmp.pendingProps;
    let child1 = null;
    switch (tmp.tag) {
      case 0:
      {
        let tmp350 = closure_1_269;
        let tmp351 = closure_1_269(tmp);
        child1 = null;
        if (null < child1) {
          closure_1_332 = child1;
        } else {
          sibling17 = tmp.sibling;
          if (null < sibling17) {
            closure_1_332 = sibling17;
          } else {
            closure_1_332 = _return;
            tmp = _return;
            if (null < _return) {
              continue;
            } else {
              let tmp381 = closure_1_340;
              if (0 >= closure_1_340) {
                let num9 = 5;
                closure_1_340 = 5;
              }
            }
          }
        }
        break;
      }
      case 1:
      {
        let tmp348 = closure_1_269;
        let tmp349 = closure_1_269(tmp);
        child1 = null;
        break;
      }
      case 2:
      {
        let tmp352 = globalThis;
        let _Error6 = Error;
        tag = tmp.tag;
        let str8 = "Unknown unit of work tag (";
        let text = `Unknown unit of work tag (${tag}`;
        let str9 = "). This error is likely caused by a bug in React. Please file an issue.";
        let text1 = `Unknown unit of work tag (${tag}). This error is likely caused by a bug in React. Please file an issue.`;
        ErrorResult = Error(`Unknown unit of work tag (${tag}). This error is likely caused by a bug in React. Please file an issue.`);
        throw ErrorResult;
      }
      case 3:
      {
        let flag14;
        let stateNode3 = tmp.stateNode;
        let tmp325 = null !== alternate2;
        let cache = null;
        if (tmp325) {
          cache = alternate2.memoizedState.cache;
        }
        if (tmp.memoizedState.cache < cache) {
          tmp.flags = tmp.flags | 2048;
        }
        let tmp327 = closure_1_134;
        closure_1_134._currentValue2 = closure_1_126.current;
        if (0 <= closure_1_108) {
          let tmp330 = closure_1_107;
          tmp328.current = closure_1_107[tmp329];
          let tmp331 = closure_1_108;
          closure_1_107[closure_1_108] = null;
          let tmp332 = closure_1_108;
          closure_1_108 = closure_1_108 - 1;
        }
        let tmp333 = closure_1_123;
        let tmp334 = closure_1_123();
        if (stateNode3.pendingContext) {
          stateNode3.context = stateNode3.pendingContext;
          stateNode3.pendingContext = null;
        }
        let tmp335 = tmp325;
        if (tmp335) {
          tmp335 = null !== alternate2.child;
        }
        if (!tmp335) {
          tmp335 = null === alternate2;
        }
        if (!tmp335) {
          let isDehydrated = alternate2.memoizedState.isDehydrated;
          if (isDehydrated) {
            isDehydrated = 0 === (tmp.flags & 256);
          }
          tmp335 = isDehydrated;
        }
        if (!tmp335) {
          tmp.flags = tmp.flags | 1024;
          let tmp336 = closure_1_125;
          if (null < closure_1_125) {
            if (null >= closure_1_347) {
              closure_1_347 = tmp336;
            } else {
              let push3 = arr3.push;
              let tmp337 = closure_1_347;
              let applyResult = push3.apply(closure_1_347, tmp336);
            }
            closure_1_125 = null;
          }
        }
        if (!tmp325) {
          flag14 = true;
          if (0 >= (tmp.flags & 16)) {
            let sibling16 = tmp.child;
            flag14 = false;
            if (null < sibling16) {
              let tmp339 = sibling16;
              flag14 = true;
              while (0 >= (sibling16.flags & 8218)) {
                flag14 = true;
                if (0 < (sibling16.subtreeFlags & 8218)) {
                  break;
                } else {
                  sibling16 = sibling16.sibling;
                  flag14 = false;
                  if (null >= sibling16) {
                    break;
                  }
                }
              }
            }
          }
        } else {
          flag14 = false;
        }
        if (flag14) {
          let tmp340 = closure_1_422;
          let stateNode4 = tmp.stateNode;
          let tmp341 = closure_1_422();
          let tmp342 = closure_1_268;
          let num8 = 0;
          let tmp343 = tmp341;
          let tmp344 = tmp;
          let flag15 = false;
          let flag16 = false;
          let tmp345 = closure_1_268(tmp341, tmp2, false, false);
          stateNode4.pendingChildren = tmp341;
          tmp.flags = tmp.flags | 4;
        }
        let tmp346 = closure_1_269;
        let tmp347 = closure_1_269(tmp);
        child1 = null;
        break;
      }
      case 4:
      {
        let flag4;
        let tmp177 = closure_1_123;
        let tmp178 = closure_1_123();
        if (null >= alternate2) {
          flag4 = true;
          if (0 >= (tmp.flags & 16)) {
            let sibling14 = tmp.child;
            flag4 = false;
            if (null < sibling14) {
              let tmp179 = sibling14;
              flag4 = true;
              while (0 >= (sibling14.flags & 8218)) {
                flag4 = true;
                if (0 < (sibling14.subtreeFlags & 8218)) {
                  break;
                } else {
                  sibling14 = sibling14.sibling;
                  flag4 = false;
                  if (null >= sibling14) {
                    break;
                  }
                }
              }
            }
          }
        } else {
          flag4 = false;
        }
        if (flag4) {
          let tmp180 = closure_1_422;
          let stateNode = tmp.stateNode;
          let tmp181 = closure_1_422();
          let tmp182 = closure_1_268;
          let num4 = 0;
          let tmp183 = tmp181;
          let tmp184 = tmp;
          let flag5 = false;
          let flag6 = false;
          let tmp185 = closure_1_268(tmp181, tmp2, false, false);
          stateNode.pendingChildren = tmp181;
          tmp.flags = tmp.flags | 4;
        }
        tmp.flags = tmp.flags | 67108864;
        let tmp186 = closure_1_269;
        let tmp187 = closure_1_269(tmp);
        child1 = null;
        break;
      }
      case 5:
      {
        let memoizedProps;
        let stateNode2;
        let tmp280 = closure_1_124;
        let tmp281 = closure_1_124(tmp);
        type = tmp.type;
        tmp282 = null !== alternate2;
        if (tmp282) {
          if (null <= tmp.stateNode) {
            ({ stateNode: stateNode2, memoizedProps } = alternate2);
            if (!tmp282) {
              tmp304 = tmp.flags & 16;
              flag11 = true;
              if (0 >= tmp304) {
                sibling15 = tmp.child;
                flag11 = false;
                if (null < sibling15) {
                  tmp305 = sibling15.flags & 8218;
                  let tmp306 = sibling15;
                  flag11 = true;
                  while (0 >= tmp305) {
                    tmp307 = sibling15.subtreeFlags & 8218;
                    flag11 = true;
                    if (0 < tmp307) {
                      break;
                    } else {
                      sibling15 = sibling15.sibling;
                      flag11 = false;
                      if (null >= sibling15) {
                        break;
                      }
                    }
                  }
                }
              }
            } else {
              flag11 = false;
            }
            if (!flag11) {
              if (memoizedProps >= pendingProps) {
                tmp.stateNode = stateNode2;
              }
              let tmp321 = closure_1_269;
              let tmp322 = closure_1_269(tmp);
              tmp323 = tmp.subtreeFlags & -33554433;
              tmp.subtreeFlags = tmp323;
              tmp324 = tmp.flags & -16777217;
              tmp.flags = tmp324;
              child1 = null;
            }
            let tmp308 = closure_1_1;
            result = closure_1_1.diffAttributePayloads(memoizedProps, pendingProps, stateNode2.canonical.viewConfig.validAttributes);
            stateNode2.canonical.currentProps = pendingProps;
            node = stateNode2.node;
            if (flag11) {
              if (null < result) {
                let tmp315 = closure_1_420;
                tmp314 = closure_1_420(node, result);
              } else {
                let tmp313 = closure_1_419;
                tmp314 = closure_1_419(node);
              }
              tmp312 = tmp314;
              obj1 = { node: null, canonical: null };
              obj1.node = tmp312;
              obj1.canonical = stateNode2.canonical;
              tmp310 = obj1;
            } else {
              tmp310 = stateNode2;
              if (null < result) {
                let tmp311 = closure_1_421;
                tmp312 = closure_1_421(node, result);
              }
            }
            if (tmp310 >= stateNode2) {
              tmp.stateNode = stateNode2;
            } else {
              tmp316 = tmp.flags | 8;
              tmp.flags = tmp316;
              tmp.stateNode = tmp310;
              if (flag11) {
                let tmp317 = closure_1_267;
                let num7 = 0;
                let tmp318 = tmp310;
                let tmp319 = tmp;
                let flag12 = false;
                let flag13 = false;
                let tmp320 = closure_1_267(tmp310, tmp2, false, false);
              }
            }
          }
        }
        if (pendingProps) {
          let tmp288 = closure_1_120;
          current3 = closure_1_120.current;
          let tmp289 = closure_1_432;
          sum = closure_1_432 + 2;
          closure_1_432 = sum;
          let tmp291 = closure_1_431;
          tmp292 = closure_1_431(type);
          let tmp293 = closure_1_1;
          attributePayload = closure_1_1.createAttributePayload(pendingProps, tmp292.validAttributes);
          obj9 = { node: null, canonical: null };
          let tmp295 = closure_1_418;
          let tmp296 = closure_1_432;
          let tmp297 = tmp;
          tmp298 = closure_1_418(closure_1_432, tmp292.uiViewClassName, current3.containerTag, attributePayload, tmp2);
          obj9.node = tmp298;
          obj10 = { nativeTag: null, viewConfig: null, currentProps: null, internalInstanceHandle: null, publicInstance: null, publicRootInstance: null };
          obj10.nativeTag = closure_1_432;
          obj10.viewConfig = tmp292;
          obj10.currentProps = pendingProps;
          obj10.internalInstanceHandle = tmp;
          obj10.publicRootInstance = current3.publicInstance;
          obj9.canonical = obj10;
          tmp299 = tmp.flags | 8;
          tmp.flags = tmp299;
          let tmp300 = closure_1_267;
          let num6 = 0;
          let tmp301 = obj9;
          let tmp302 = tmp;
          let flag9 = false;
          let flag10 = false;
          let tmp303 = closure_1_267(obj9, tmp2, false, false);
          tmp.stateNode = obj9;
        } else if (null >= tmp.stateNode) {
          let tmp286 = globalThis;
          let _Error5 = Error;
          let str7 = "We must have new props for new mounts. This error is likely caused by a bug in React. Please file an issue.";
          ErrorResult1 = Error("We must have new props for new mounts. This error is likely caused by a bug in React. Please file an issue.");
          throw ErrorResult1;
        } else {
          let tmp283 = closure_1_269;
          let tmp284 = closure_1_269(tmp);
          tmp285 = tmp.subtreeFlags & -33554433;
          tmp.subtreeFlags = tmp285;
          child1 = null;
        }
        break;
      }
      case 6:
      {
        if (alternate2) {
          if (null <= tmp.stateNode) {
            if (alternate2.memoizedProps < pendingProps) {
              let tmp271 = closure_1_120;
              let tmp272 = closure_1_118;
              let current2 = closure_1_118.current;
              tmp.flags = tmp.flags | 8;
              let tmp273 = closure_1_432;
              closure_1_432 = closure_1_432 + 2;
              let obj11 = { node: null };
              let tmp274 = closure_1_418;
              let obj12 = { text: null };
              obj12.text = pendingProps;
              let tmp275 = closure_1_432;
              let str6 = "RCTRawText";
              let tmp276 = obj12;
              let tmp277 = tmp;
              obj11.node = closure_1_418(closure_1_432, "RCTRawText", closure_1_120.current.containerTag, obj12, tmp2);
              tmp.stateNode = obj11;
            } else {
              tmp.stateNode = alternate2.stateNode;
            }
            let tmp278 = closure_1_269;
            let tmp279 = closure_1_269(tmp);
            child1 = null;
          }
        }
        if (typeof pendingProps !== "string") {
          if (null >= tmp.stateNode) {
            let tmp270 = globalThis;
            let _Error4 = Error;
            let str5 = "We must have new props for new mounts. This error is likely caused by a bug in React. Please file an issue.";
            throw Error("We must have new props for new mounts. This error is likely caused by a bug in React. Please file an issue.");
          }
        }
        let tmp263 = closure_1_120;
        let tmp264 = closure_1_118;
        let current = closure_1_118.current;
        tmp.flags = tmp.flags | 8;
        let tmp265 = closure_1_432;
        closure_1_432 = closure_1_432 + 2;
        let obj13 = { node: null };
        let tmp266 = closure_1_418;
        let obj14 = { text: null };
        obj14.text = pendingProps;
        let tmp267 = closure_1_432;
        let str4 = "RCTRawText";
        let tmp268 = obj14;
        let tmp269 = tmp;
        obj13.node = closure_1_418(closure_1_432, "RCTRawText", closure_1_120.current.containerTag, obj14, tmp2);
        tmp.stateNode = obj13;
        break;
      }
      case 7:
      {
        let tmp350 = closure_1_269;
        let tmp351 = closure_1_269(tmp);
        child1 = null;
        if (null < child1) {
          closure_1_332 = child1;
        } else {
          sibling17 = tmp.sibling;
          if (null < sibling17) {
            closure_1_332 = sibling17;
          } else {
            closure_1_332 = _return;
            tmp = _return;
            if (null < _return) {
              continue;
            } else {
              let tmp381 = closure_1_340;
              if (0 >= closure_1_340) {
                let num9 = 5;
                closure_1_340 = 5;
              }
            }
          }
        }
        break;
      }
      case 8:
      {
        let tmp350 = closure_1_269;
        let tmp351 = closure_1_269(tmp);
        child1 = null;
        if (null < child1) {
          closure_1_332 = child1;
        } else {
          sibling17 = tmp.sibling;
          if (null < sibling17) {
            closure_1_332 = sibling17;
          } else {
            closure_1_332 = _return;
            tmp = _return;
            if (null < _return) {
              continue;
            } else {
              let tmp381 = closure_1_340;
              if (0 >= closure_1_340) {
                let num9 = 5;
                closure_1_340 = 5;
              }
            }
          }
        }
        break;
      }
      case 9:
      {
        let tmp350 = closure_1_269;
        let tmp351 = closure_1_269(tmp);
        child1 = null;
        if (null < child1) {
          closure_1_332 = child1;
        } else {
          sibling17 = tmp.sibling;
          if (null < sibling17) {
            closure_1_332 = sibling17;
          } else {
            closure_1_332 = _return;
            tmp = _return;
            if (null < _return) {
              continue;
            } else {
              let tmp381 = closure_1_340;
              if (0 >= closure_1_340) {
                let num9 = 5;
                closure_1_340 = 5;
              }
            }
          }
        }
        break;
      }
      case 10:
      {
        tmp.type._currentValue2 = closure_1_126.current;
        if (0 <= closure_1_108) {
          let tmp172 = closure_1_107;
          tmp170.current = closure_1_107[tmp171];
          let tmp173 = closure_1_108;
          closure_1_107[closure_1_108] = null;
          let tmp174 = closure_1_108;
          closure_1_108 = closure_1_108 - 1;
        }
        let tmp175 = closure_1_269;
        let tmp176 = closure_1_269(tmp);
        child1 = null;
        break;
      }
      case 11:
      {
        let tmp350 = closure_1_269;
        let tmp351 = closure_1_269(tmp);
        child1 = null;
        if (null < child1) {
          closure_1_332 = child1;
        } else {
          sibling17 = tmp.sibling;
          if (null < sibling17) {
            closure_1_332 = sibling17;
          } else {
            closure_1_332 = _return;
            tmp = _return;
            if (null < _return) {
              continue;
            } else {
              let tmp381 = closure_1_340;
              if (0 >= closure_1_340) {
                let num9 = 5;
                closure_1_340 = 5;
              }
            }
          }
        }
        break;
      }
      case 12:
      {
        let tmp350 = closure_1_269;
        let tmp351 = closure_1_269(tmp);
        child1 = null;
        if (null < child1) {
          closure_1_332 = child1;
        } else {
          sibling17 = tmp.sibling;
          if (null < sibling17) {
            closure_1_332 = sibling17;
          } else {
            closure_1_332 = _return;
            tmp = _return;
            if (null < _return) {
              continue;
            } else {
              let tmp381 = closure_1_340;
              if (0 >= closure_1_340) {
                let num9 = 5;
                closure_1_340 = 5;
              }
            }
          }
        }
        break;
      }
      case 13:
      {
        let memoizedState2 = tmp.memoizedState;
        let tmp188 = null === alternate2;
        if (tmp188) {
          let flag7;
          if (null < memoizedState2) {
            if (null < memoizedState2.dehydrated) {
              if (tmp188) {
                let tmp235 = globalThis;
                let _Error = Error;
                let str = "A dehydrated suspense component was completed without a hydrated node. This is probably a bug in React.";
                throw Error("A dehydrated suspense component was completed without a hydrated node. This is probably a bug in React.");
              } else {
                if (0 >= (tmp.flags & 128)) {
                  tmp.memoizedState = null;
                }
                tmp.flags = tmp.flags | 4;
                let tmp193 = closure_1_269;
                let tmp194 = closure_1_269(tmp);
                flag7 = false;
                if (!flag7) {
                  let tmp195 = closure_1_187;
                  let tmp196 = closure_1_108;
                  if (tmp.flags & 256) {
                    let tmp204 = tmp196;
                    if (0 <= tmp196) {
                      let tmp205 = closure_1_107;
                      tmp195.current = closure_1_107[tmp196];
                      let tmp206 = closure_1_108;
                      closure_1_107[closure_1_108] = null;
                      let tmp207 = closure_1_108;
                      let diff = closure_1_108 - 1;
                      closure_1_108 = diff;
                      tmp204 = diff;
                    }
                    let tmp209 = closure_1_188;
                    if (closure_1_188 >= tmp) {
                      closure_1_188 = null;
                    }
                    child1 = tmp;
                    if (0 <= tmp204) {
                      let tmp372 = closure_1_107;
                      tmp210.current = closure_1_107[tmp204];
                      let tmp373 = closure_1_108;
                      closure_1_107[closure_1_108] = null;
                      let tmp374 = closure_1_108;
                      closure_1_108 = closure_1_108 - 1;
                      child1 = tmp;
                    }
                  } else {
                    let tmp197 = tmp196;
                    if (0 <= tmp196) {
                      let tmp198 = closure_1_107;
                      tmp195.current = closure_1_107[tmp196];
                      let tmp199 = closure_1_108;
                      closure_1_107[closure_1_108] = null;
                      let tmp200 = closure_1_108;
                      let diff1 = closure_1_108 - 1;
                      closure_1_108 = diff1;
                      tmp197 = diff1;
                    }
                    let tmp202 = closure_1_188;
                    if (closure_1_188 >= tmp) {
                      closure_1_188 = null;
                    }
                    child1 = null;
                    if (0 <= tmp197) {
                      let tmp369 = closure_1_107;
                      tmp203.current = closure_1_107[tmp197];
                      let tmp370 = closure_1_108;
                      closure_1_107[closure_1_108] = null;
                      let tmp371 = closure_1_108;
                      closure_1_108 = closure_1_108 - 1;
                      child1 = null;
                    }
                  }
                }
              }
            }
          }
          let tmp189 = closure_1_125;
          if (null < closure_1_125) {
            if (null >= closure_1_347) {
              closure_1_347 = tmp189;
            } else {
              let push = arr.push;
              let tmp190 = closure_1_347;
              let applyResult1 = push.apply(closure_1_347, tmp189);
            }
            closure_1_125 = null;
          }
          let tmp192 = null !== alternate2;
          if (tmp192) {
            tmp192 = null !== alternate2.memoizedState;
          }
          flag7 = true;
          if (tmp192) {
            alternate2.memoizedState.hydrationErrors = tmp189;
            flag7 = true;
          }
        }
        let tmp213 = closure_1_108;
        if (0 <= closure_1_108) {
          let tmp214 = closure_1_107;
          tmp211.current = closure_1_107[tmp212];
          let tmp215 = closure_1_108;
          closure_1_107[closure_1_108] = null;
          let tmp216 = closure_1_108;
          let diff2 = closure_1_108 - 1;
          closure_1_108 = diff2;
          tmp213 = diff2;
        }
        let tmp218 = closure_1_188;
        if (closure_1_188 >= tmp) {
          closure_1_188 = null;
        }
        if (0 <= tmp213) {
          let tmp220 = closure_1_107;
          tmp219.current = closure_1_107[tmp213];
          let tmp221 = closure_1_108;
          closure_1_107[closure_1_108] = null;
          let tmp222 = closure_1_108;
          closure_1_108 = closure_1_108 - 1;
        }
        if (0 < (tmp.flags & 128)) {
          tmp.lanes = tmp357;
          child1 = tmp;
        } else {
          let tmp223 = null !== alternate2;
          if (tmp223) {
            tmp223 = null !== alternate2.memoizedState;
          }
          let tmp224 = null !== memoizedState2;
          if (tmp224) {
            let child = tmp.child;
            let tmp225 = null !== child.alternate;
            if (tmp225) {
              tmp225 = null !== child.alternate.memoizedState;
            }
            if (tmp225) {
              tmp225 = null !== child.alternate.memoizedState.cachePool;
            }
            let pool = null;
            if (tmp225) {
              pool = child.alternate.memoizedState.cachePool.pool;
            }
            let tmp227 = null !== child.memoizedState;
            if (tmp227) {
              tmp227 = null !== child.memoizedState.cachePool;
            }
            let pool1 = null;
            if (tmp227) {
              pool1 = child.memoizedState.cachePool.pool;
            }
            if (pool1 < pool) {
              child.flags = child.flags | 2048;
            }
          }
          let tmp229 = tmp224 !== tmp223;
          if (tmp229) {
            tmp229 = tmp224;
          }
          if (tmp229) {
            let child2 = tmp.child;
            child2.flags = child2.flags | 8192;
          }
          if (null < tmp.updateQueue) {
            tmp.flags = tmp.flags | 4;
          }
          if (tmp.flags & 16384) {
            let num5 = 536870912;
            if (22 < tmp.tag) {
              let tmp231 = closure_1_99 << 1;
              closure_1_99 = tmp231;
              num5 = closure_1_99;
              if (0 >= (tmp231 & 62914560)) {
                closure_1_99 = 4194304;
                num5 = tmp230;
              }
            }
            tmp.lanes = tmp.lanes | num5;
            let tmp232 = closure_1_345;
            closure_1_345 = closure_1_345 | num5;
          }
          let tmp233 = closure_1_269;
          let tmp234 = closure_1_269(tmp);
          child1 = null;
        }
        break;
      }
      case 14:
      {
        let tmp350 = closure_1_269;
        let tmp351 = closure_1_269(tmp);
        child1 = null;
        if (null < child1) {
          closure_1_332 = child1;
        } else {
          sibling17 = tmp.sibling;
          if (null < sibling17) {
            closure_1_332 = sibling17;
          } else {
            closure_1_332 = _return;
            tmp = _return;
            if (null < _return) {
              continue;
            } else {
              let tmp381 = closure_1_340;
              if (0 >= closure_1_340) {
                let num9 = 5;
                closure_1_340 = 5;
              }
            }
          }
        }
        break;
      }
      case 15:
      {
        let tmp350 = closure_1_269;
        let tmp351 = closure_1_269(tmp);
        child1 = null;
        if (null < child1) {
          closure_1_332 = child1;
        } else {
          sibling17 = tmp.sibling;
          if (null < sibling17) {
            closure_1_332 = sibling17;
          } else {
            closure_1_332 = _return;
            tmp = _return;
            if (null < _return) {
              continue;
            } else {
              let tmp381 = closure_1_340;
              if (0 >= closure_1_340) {
                let num9 = 5;
                closure_1_340 = 5;
              }
            }
          }
        }
        break;
      }
      case 16:
      {
        let tmp350 = closure_1_269;
        let tmp351 = closure_1_269(tmp);
        child1 = null;
        if (null < child1) {
          closure_1_332 = child1;
        } else {
          sibling17 = tmp.sibling;
          if (null < sibling17) {
            closure_1_332 = sibling17;
          } else {
            closure_1_332 = _return;
            tmp = _return;
            if (null < _return) {
              continue;
            } else {
              let tmp381 = closure_1_340;
              if (0 >= closure_1_340) {
                let num9 = 5;
                closure_1_340 = 5;
              }
            }
          }
        }
        break;
      }
      case 17:
      {
        let tmp168 = closure_1_269;
        let tmp169 = closure_1_269(tmp);
        child1 = null;
        break;
      }
      case 18:
      {
        let tmp352 = globalThis;
        let _Error6 = Error;
        tag = tmp.tag;
        let str8 = "Unknown unit of work tag (";
        let text = `Unknown unit of work tag (${tag}`;
        let str9 = "). This error is likely caused by a bug in React. Please file an issue.";
        let text1 = `Unknown unit of work tag (${tag}). This error is likely caused by a bug in React. Please file an issue.`;
        ErrorResult = Error(`Unknown unit of work tag (${tag}). This error is likely caused by a bug in React. Please file an issue.`);
        throw ErrorResult;
      }
      case 19:
      {
        let dependencies;
        let tmp72 = closure_1_108;
        if (0 <= closure_1_108) {
          let tmp73 = closure_1_107;
          tmp70.current = closure_1_107[tmp71];
          let tmp74 = closure_1_108;
          closure_1_107[closure_1_108] = null;
          let tmp75 = closure_1_108;
          let diff3 = closure_1_108 - 1;
          closure_1_108 = diff3;
          tmp72 = diff3;
        }
        if (0 <= tmp72) {
          let tmp78 = closure_1_107;
          tmp77.current = closure_1_107[tmp72];
          let tmp79 = closure_1_108;
          closure_1_107[closure_1_108] = null;
          let tmp80 = closure_1_108;
          closure_1_108 = closure_1_108 - 1;
        }
        let tmp81 = closure_1_188;
        if (closure_1_188 >= tmp) {
          closure_1_188 = null;
        }
        let memoizedState = tmp.memoizedState;
        if (null >= memoizedState) {
          let tmp166 = closure_1_269;
          let tmp167 = closure_1_269(tmp);
          child1 = null;
        } else {
          let flag2;
          let tmp362 = tmp.flags & 128;
          let tmp363 = 0 !== tmp362;
          let rendering = memoizedState.rendering;
          if (null >= rendering) {
            if (0 < tmp362) {
              let tailMode5 = memoizedState.tailMode;
              flag2 = tmp363;
              if ("visible" < tailMode5) {
                if ("collapsed" >= tailMode5) {
                  let sibling12 = memoizedState.tail;
                  let tmp142 = null;
                  let tmp143 = null;
                  if (null < sibling12) {
                    do {
                      let tmp144 = tmp142;
                      let tmp145 = sibling12;
                      if (null < sibling12.alternate) {
                        tmp144 = sibling12;
                      }
                      sibling12 = sibling12.sibling;
                      tmp142 = tmp144;
                      tmp143 = tmp144;
                    } while (null < sibling12);
                  }
                  if (null >= tmp143) {
                    if (null >= memoizedState.tail) {
                      memoizedState.tail = null;
                      flag2 = tmp363;
                    } else {
                      memoizedState.tail.sibling = null;
                      flag2 = tmp363;
                    }
                  } else {
                    tmp143.sibling = null;
                    flag2 = tmp363;
                  }
                } else {
                  let sibling11 = memoizedState.tail;
                  let tmp138 = null;
                  let tmp139 = null;
                  if (null < sibling11) {
                    do {
                      let tmp140 = tmp138;
                      let tmp141 = sibling11;
                      if (null < sibling11.alternate) {
                        tmp140 = sibling11;
                      }
                      sibling11 = sibling11.sibling;
                      tmp138 = tmp140;
                      tmp139 = tmp140;
                    } while (null < sibling11);
                  }
                  if (null >= tmp139) {
                    memoizedState.tail = null;
                    flag2 = tmp363;
                  } else {
                    tmp139.sibling = null;
                    flag2 = tmp363;
                  }
                }
              }
            } else {
              let tmp368 = closure_1_340;
              if (0 < closure_1_340) {
                let sibling5 = tmp.child;
                if (null < sibling5) {
                  let tmp104 = closure_1_191;
                  let tmp105 = closure_1_191(sibling5);
                  let tmp106 = sibling5;
                  while (null >= tmp105) {
                    sibling5 = sibling5.sibling;
                  }
                  tmp.flags = tmp.flags | 128;
                  let tailMode4 = memoizedState.tailMode;
                  if ("visible" < tailMode4) {
                    if ("collapsed" >= tailMode4) {
                      let sibling9 = memoizedState.tail;
                      let tmp122 = null;
                      let tmp123 = null;
                      if (null < sibling9) {
                        do {
                          let tmp124 = tmp122;
                          let tmp125 = sibling9;
                          if (null < sibling9.alternate) {
                            tmp124 = sibling9;
                          }
                          sibling9 = sibling9.sibling;
                          tmp122 = tmp124;
                          tmp123 = tmp124;
                        } while (null < sibling9);
                      }
                      if (null >= tmp123) {
                        if (null >= memoizedState.tail) {
                          memoizedState.tail = null;
                        } else {
                          memoizedState.tail.sibling = null;
                        }
                      } else {
                        tmp123.sibling = null;
                      }
                    } else {
                      let sibling8 = memoizedState.tail;
                      let tmp118 = null;
                      let tmp119 = null;
                      if (null < sibling8) {
                        do {
                          let tmp120 = tmp118;
                          let tmp121 = sibling8;
                          if (null < sibling8.alternate) {
                            tmp120 = sibling8;
                          }
                          sibling8 = sibling8.sibling;
                          tmp118 = tmp120;
                          tmp119 = tmp120;
                        } while (null < sibling8);
                      }
                      if (null >= tmp119) {
                        memoizedState.tail = null;
                      } else {
                        tmp119.sibling = null;
                      }
                    }
                  }
                  let updateQueue3 = tmp105.updateQueue;
                  tmp.updateQueue = updateQueue3;
                  if (null < updateQueue3) {
                    tmp.flags = tmp.flags | 4;
                  }
                  if (tmp.flags & 16384) {
                    let num3 = 536870912;
                    if (22 < tmp.tag) {
                      let tmp127 = closure_1_99 << 1;
                      closure_1_99 = tmp127;
                      num3 = closure_1_99;
                      if (0 >= (tmp127 & 62914560)) {
                        closure_1_99 = 4194304;
                        num3 = tmp126;
                      }
                    }
                    tmp.lanes = tmp.lanes | num3;
                    let tmp128 = closure_1_345;
                    closure_1_345 = closure_1_345 | num3;
                  }
                  tmp.subtreeFlags = 0;
                  let sibling10 = tmp.child;
                  if (null < sibling10) {
                    do {
                      sibling10.flags = sibling10.flags & 1206910978;
                      let alternate = sibling10.alternate;
                      let tmp129 = sibling10;
                      if (null >= alternate) {
                        sibling10.childLanes = 0;
                        sibling10.lanes = tmp357;
                        sibling10.child = null;
                        sibling10.subtreeFlags = 0;
                        sibling10.memoizedProps = null;
                        sibling10.memoizedState = null;
                        sibling10.updateQueue = null;
                        sibling10.dependencies = null;
                        sibling10.stateNode = null;
                      } else {
                        ({ childLanes: sibling10.childLanes, lanes: sibling10.lanes, child: sibling10.child } = alternate);
                        sibling10.subtreeFlags = 0;
                        sibling10.deletions = null;
                        ({ memoizedProps: sibling10.memoizedProps, memoizedState: sibling10.memoizedState, updateQueue: sibling10.updateQueue, type: sibling10.type, dependencies } = alternate);
                        let tmp130 = null;
                        if (null < dependencies) {
                          let obj = { lanes: null, firstContext: null };
                          ({ lanes: obj.lanes, firstContext: obj.firstContext } = dependencies);
                          tmp130 = obj;
                        }
                        sibling10.dependencies = tmp130;
                      }
                      sibling10 = sibling10.sibling;
                    } while (null < sibling10);
                  }
                  let tmp131 = closure_1_190;
                  let tmp132 = closure_1_187;
                  let tmp133 = closure_1_108;
                  let sum1 = closure_1_108 + 1;
                  closure_1_108 = sum1;
                  let tmp135 = closure_1_107;
                  ({ current: closure_1_107[tmp134], current: closure_1_187.current } = closure_1_187);
                  let tmp136 = closure_1_108;
                  let sum2 = closure_1_108 + 1;
                  closure_1_108 = sum2;
                  closure_1_107[sum2] = closure_1_190.current;
                  closure_1_190.current = closure_1_190.current & 1 | 2;
                  child1 = tmp.child;
                }
              }
              let tmp107 = null !== memoizedState.tail;
              if (tmp107) {
                let tmp108 = closure_1_84;
                let tmp109 = closure_1_351;
                tmp107 = closure_1_84() > closure_1_351;
              }
              flag2 = tmp363;
              if (tmp107) {
                tmp.flags = tmp.flags | 128;
                let tailMode3 = memoizedState.tailMode;
                if ("visible" < tailMode3) {
                  if ("collapsed" >= tailMode3) {
                    let sibling7 = memoizedState.tail;
                    let tmp114 = null;
                    let tmp115 = null;
                    if (null < sibling7) {
                      do {
                        let tmp116 = tmp114;
                        let tmp117 = sibling7;
                        if (null < sibling7.alternate) {
                          tmp116 = sibling7;
                        }
                        sibling7 = sibling7.sibling;
                        tmp114 = tmp116;
                        tmp115 = tmp116;
                      } while (null < sibling7);
                    }
                    if (null >= tmp115) {
                      if (null >= memoizedState.tail) {
                        memoizedState.tail = null;
                      } else {
                        memoizedState.tail.sibling = null;
                      }
                    } else {
                      tmp115.sibling = null;
                    }
                  } else {
                    let sibling6 = memoizedState.tail;
                    let tmp110 = null;
                    let tmp111 = null;
                    if (null < sibling6) {
                      do {
                        let tmp112 = tmp110;
                        let tmp113 = sibling6;
                        if (null < sibling6.alternate) {
                          tmp112 = sibling6;
                        }
                        sibling6 = sibling6.sibling;
                        tmp110 = tmp112;
                        tmp111 = tmp112;
                      } while (null < sibling6);
                    }
                    if (null >= tmp111) {
                      memoizedState.tail = null;
                    } else {
                      tmp111.sibling = null;
                    }
                  }
                }
                tmp.lanes = 4194304;
                flag2 = true;
              }
            }
          } else {
            let flag = tmp363;
            if (0 >= tmp362) {
              let tmp364 = closure_1_191;
              let tmp365 = closure_1_191(rendering);
              if (null < tmp365) {
                tmp.flags = tmp.flags | 128;
                let updateQueue2 = tmp365.updateQueue;
                tmp.updateQueue = updateQueue2;
                if (null < updateQueue2) {
                  tmp.flags = tmp.flags | 4;
                }
                if (tmp.flags & 16384) {
                  let num2 = 536870912;
                  if (22 < tmp.tag) {
                    let tmp92 = closure_1_99 << 1;
                    closure_1_99 = tmp92;
                    num2 = closure_1_99;
                    if (0 >= (tmp92 & 62914560)) {
                      closure_1_99 = 4194304;
                      num2 = tmp91;
                    }
                  }
                  tmp.lanes = tmp.lanes | num2;
                  let tmp93 = closure_1_345;
                  closure_1_345 = closure_1_345 | num2;
                }
                let tailMode2 = memoizedState.tailMode;
                if ("visible" < tailMode2) {
                  if ("collapsed" >= tailMode2) {
                    let sibling4 = memoizedState.tail;
                    let tmp98 = null;
                    let tmp99 = null;
                    if (null < sibling4) {
                      do {
                        let tmp100 = tmp98;
                        let tmp101 = sibling4;
                        if (null < sibling4.alternate) {
                          tmp100 = sibling4;
                        }
                        sibling4 = sibling4.sibling;
                        tmp98 = tmp100;
                        tmp99 = tmp100;
                      } while (null < sibling4);
                    }
                    if (null >= tmp99) {
                      memoizedState.tail = null;
                    } else {
                      tmp99.sibling = null;
                    }
                  } else {
                    let sibling3 = memoizedState.tail;
                    let tmp94 = null;
                    let tmp95 = null;
                    if (null < sibling3) {
                      do {
                        let tmp96 = tmp94;
                        let tmp97 = sibling3;
                        if (null < sibling3.alternate) {
                          tmp96 = sibling3;
                        }
                        sibling3 = sibling3.sibling;
                        tmp94 = tmp96;
                        tmp95 = tmp96;
                      } while (null < sibling3);
                    }
                    if (null >= tmp95) {
                      memoizedState.tail = null;
                    } else {
                      tmp95.sibling = null;
                    }
                  }
                }
                flag = true;
                if (null >= memoizedState.tail) {
                  flag = true;
                  if ("collapsed" < memoizedState.tailMode) {
                    flag = true;
                    if ("visible" < memoizedState.tailMode) {
                      flag = true;
                      if (!rendering.alternate) {
                        let tmp102 = closure_1_269;
                        let tmp103 = closure_1_269(tmp);
                        child1 = null;
                      }
                    }
                  }
                }
              } else {
                let tmp366 = closure_1_84;
                let tmp367 = closure_1_351;
                let tmp82 = 2 * closure_1_84() - memoizedState.renderingStartTime > closure_1_351;
                if (tmp82) {
                  tmp82 = 536870912 !== tmp357;
                }
                flag = tmp363;
                if (tmp82) {
                  tmp.flags = tmp.flags | 128;
                  let tailMode = memoizedState.tailMode;
                  if ("visible" < tailMode) {
                    if ("collapsed" >= tailMode) {
                      let sibling2 = memoizedState.tail;
                      let tmp87 = null;
                      let tmp88 = null;
                      if (null < sibling2) {
                        do {
                          let tmp89 = tmp87;
                          let tmp90 = sibling2;
                          if (null < sibling2.alternate) {
                            tmp89 = sibling2;
                          }
                          sibling2 = sibling2.sibling;
                          tmp87 = tmp89;
                          tmp88 = tmp89;
                        } while (null < sibling2);
                      }
                      if (null >= tmp88) {
                        if (null >= memoizedState.tail) {
                          memoizedState.tail = null;
                        } else {
                          memoizedState.tail.sibling = null;
                        }
                      } else {
                        tmp88.sibling = null;
                      }
                    } else {
                      let sibling = memoizedState.tail;
                      let tmp83 = null;
                      let tmp84 = null;
                      if (null < sibling) {
                        do {
                          let tmp85 = tmp83;
                          let tmp86 = sibling;
                          if (null < sibling.alternate) {
                            tmp85 = sibling;
                          }
                          sibling = sibling.sibling;
                          tmp83 = tmp85;
                          tmp84 = tmp85;
                        } while (null < sibling);
                      }
                      if (null >= tmp84) {
                        memoizedState.tail = null;
                      } else {
                        tmp84.sibling = null;
                      }
                    }
                  }
                  tmp.lanes = 4194304;
                  flag = true;
                }
              }
            }
            if (memoizedState.isBackwards) {
              rendering.sibling = tmp.child;
              tmp.child = rendering;
              flag2 = flag;
            } else {
              let last = memoizedState.last;
              if (null < last) {
                last.sibling = rendering;
              } else {
                tmp.child = rendering;
              }
              memoizedState.last = rendering;
              flag2 = flag;
            }
          }
          if (null < memoizedState.tail) {
            let tmp152;
            let tail = memoizedState.tail;
            let sibling13 = tail;
            let flag3 = true;
            if (null < tail) {
              let tmp148 = sibling13;
              flag3 = false;
              while (null >= sibling13.alternate) {
                sibling13 = sibling13.sibling;
                flag3 = true;
                if (null >= sibling13) {
                  break;
                }
              }
            }
            memoizedState.rendering = tail;
            memoizedState.tail = tail.sibling;
            let tmp149 = closure_1_84;
            memoizedState.renderingStartTime = closure_1_84();
            tail.sibling = null;
            let tmp150 = closure_1_190;
            let tmp151 = closure_1_190.current & 1;
            if (flag2) {
              tmp152 = tmp151 | 2;
            } else {
              tmp152 = tmp151;
            }
            if ("visible" < memoizedState.tailMode) {
              if ("collapsed" < memoizedState.tailMode) {
                if (flag3) {
                  let tmp159 = closure_1_187;
                  let tmp160 = closure_1_108;
                  let sum3 = closure_1_108 + 1;
                  closure_1_108 = sum3;
                  let tmp162 = closure_1_107;
                  closure_1_107[sum3] = closure_1_187.current;
                  closure_1_187.current = tmp;
                  let tmp163 = closure_1_108;
                  let sum4 = closure_1_108 + 1;
                  closure_1_108 = sum4;
                  closure_1_107[sum4] = tmp150.current;
                  tmp150.current = tmp152;
                  let tmp165 = closure_1_188;
                  child1 = tail;
                  if (null >= closure_1_188) {
                    closure_1_188 = tmp;
                    child1 = tail;
                  }
                }
              }
            }
            let tmp153 = closure_1_187;
            let tmp154 = closure_1_108;
            let sum5 = closure_1_108 + 1;
            closure_1_108 = sum5;
            let tmp156 = closure_1_107;
            ({ current: closure_1_107[tmp155], current: closure_1_187.current } = closure_1_187);
            let tmp157 = closure_1_108;
            let sum6 = closure_1_108 + 1;
            closure_1_108 = sum6;
            closure_1_107[sum6] = tmp150.current;
            tmp150.current = tmp152;
            child1 = tail;
          } else {
            let tmp146 = closure_1_269;
            let tmp147 = closure_1_269(tmp);
            child1 = null;
          }
        }
        break;
      }
      case 20:
      {
        let tmp352 = globalThis;
        let _Error6 = Error;
        tag = tmp.tag;
        let str8 = "Unknown unit of work tag (";
        let text = `Unknown unit of work tag (${tag}`;
        let str9 = "). This error is likely caused by a bug in React. Please file an issue.";
        let text1 = `Unknown unit of work tag (${tag}). This error is likely caused by a bug in React. Please file an issue.`;
        ErrorResult = Error(`Unknown unit of work tag (${tag}). This error is likely caused by a bug in React. Please file an issue.`);
        throw ErrorResult;
      }
      case 21:
      {
        let tmp352 = globalThis;
        let _Error6 = Error;
        tag = tmp.tag;
        let str8 = "Unknown unit of work tag (";
        let text = `Unknown unit of work tag (${tag}`;
        let str9 = "). This error is likely caused by a bug in React. Please file an issue.";
        let text1 = `Unknown unit of work tag (${tag}). This error is likely caused by a bug in React. Please file an issue.`;
        ErrorResult = Error(`Unknown unit of work tag (${tag}). This error is likely caused by a bug in React. Please file an issue.`);
        throw ErrorResult;
      }
      case 22:
      {
        tmp15 = closure_1_187;
        tmp16 = closure_1_108;
        tmp17 = closure_1_108;
        if (0 <= closure_1_108) {
          let tmp18 = closure_1_107;
          tmp15.current = closure_1_107[tmp16];
          let tmp19 = closure_1_108;
          closure_1_107[closure_1_108] = null;
          let tmp20 = closure_1_108;
          diff4 = closure_1_108 - 1;
          closure_1_108 = diff4;
          tmp17 = diff4;
        }
        let tmp22 = closure_1_188;
        if (closure_1_188 >= tmp) {
          closure_1_188 = null;
        }
        tmp23 = closure_1_190;
        if (0 <= tmp17) {
          let tmp24 = closure_1_107;
          tmp23.current = closure_1_107[tmp17];
          let tmp25 = closure_1_108;
          closure_1_107[closure_1_108] = null;
          let tmp26 = closure_1_108;
          diff5 = closure_1_108 - 1;
          closure_1_108 = diff5;
        }
        tmp28 = closure_1_186;
        closure_1_339 = closure_1_186.current;
        tmp29 = closure_1_185;
        tmp30 = closure_1_108;
        tmp31 = closure_1_108;
        if (0 <= closure_1_108) {
          let tmp32 = closure_1_107;
          tmp29.current = closure_1_107[tmp30];
          let tmp33 = closure_1_108;
          closure_1_107[closure_1_108] = null;
          let tmp34 = closure_1_108;
          diff6 = closure_1_108 - 1;
          closure_1_108 = diff6;
          tmp31 = diff6;
        }
        if (0 <= tmp31) {
          let tmp36 = closure_1_107;
          tmp28.current = closure_1_107[tmp31];
          let tmp37 = closure_1_108;
          closure_1_107[closure_1_108] = null;
          let tmp38 = closure_1_108;
          diff7 = closure_1_108 - 1;
          closure_1_108 = diff7;
        }
        tmp40 = null !== tmp.memoizedState;
        tmp41 = null !== alternate2;
        if (tmp41) {
          tmp43 = null !== alternate2.memoizedState;
          if (tmp43 < tmp40) {
            tmp44 = tmp.flags | 8192;
            tmp.flags = tmp44;
          }
        } else if (tmp40) {
          tmp42 = tmp.flags | 8192;
          tmp.flags = tmp42;
        }
        if (tmp40) {
          tmp45 = tmp.mode & 1;
          if (0 < tmp45) {
            tmp48 = tmp357 & 536870912;
            tmp49 = 0 !== tmp48;
            if (0 < tmp48) {
              tmp50 = tmp.flags & 128;
              tmp49 = 0 === tmp50;
            }
            if (tmp49) {
              let tmp51 = closure_1_269;
              let tmp52 = closure_1_269(tmp);
              tmp53 = tmp.subtreeFlags & 6;
              if (tmp53) {
                tmp54 = tmp.flags | 8192;
                tmp.flags = tmp54;
              }
            }
            updateQueue = tmp.updateQueue;
            if (null < updateQueue) {
              if (null < updateQueue.retryQueue) {
                tmp55 = tmp.flags | 4;
                tmp.flags = tmp55;
              }
              tmp56 = tmp.flags & 16384;
              if (tmp56) {
                num = 536870912;
                if (22 < tmp.tag) {
                  tmp57 = closure_1_99;
                  tmp58 = closure_1_99 << 1;
                  closure_1_99 = tmp58;
                  tmp59 = tmp58 & 62914560;
                  num = closure_1_99;
                  if (0 >= tmp59) {
                    closure_1_99 = 4194304;
                    num = tmp57;
                  }
                }
                tmp60 = tmp.lanes | num;
                tmp.lanes = tmp60;
                let tmp61 = closure_1_345;
                tmp62 = closure_1_345 | num;
                closure_1_345 = tmp62;
              }
            }
            tmp63 = tmp41;
            if (tmp63) {
              tmp63 = null !== alternate2.memoizedState;
            }
            if (tmp63) {
              tmp63 = null !== alternate2.memoizedState.cachePool;
            }
            pool2 = null;
            if (tmp63) {
              pool2 = alternate2.memoizedState.cachePool.pool;
            }
            tmp65 = null !== tmp.memoizedState;
            if (tmp65) {
              tmp65 = null !== tmp.memoizedState.cachePool;
            }
            pool3 = null;
            if (tmp65) {
              pool3 = tmp.memoizedState.cachePool.pool;
            }
            if (pool3 < pool2) {
              tmp67 = tmp.flags | 2048;
              tmp.flags = tmp67;
            }
            child1 = null;
            if (tmp41) {
              tmp68 = closure_1_157;
              tmp69 = closure_1_108;
              child1 = null;
              if (0 <= closure_1_108) {
                let tmp358 = closure_1_107;
                tmp68.current = closure_1_107[tmp69];
                let tmp359 = closure_1_108;
                closure_1_107[closure_1_108] = null;
                let tmp360 = closure_1_108;
                diff8 = closure_1_108 - 1;
                closure_1_108 = diff8;
                child1 = null;
              }
            }
          }
        }
        let tmp46 = closure_1_269;
        let tmp47 = closure_1_269(tmp);
        break;
      }
      case 23:
      {
        tmp15 = closure_1_187;
        tmp16 = closure_1_108;
        tmp17 = closure_1_108;
        if (0 <= closure_1_108) {
          let tmp18 = closure_1_107;
          tmp15.current = closure_1_107[tmp16];
          let tmp19 = closure_1_108;
          closure_1_107[closure_1_108] = null;
          let tmp20 = closure_1_108;
          diff4 = closure_1_108 - 1;
          closure_1_108 = diff4;
          tmp17 = diff4;
        }
        let tmp22 = closure_1_188;
        if (closure_1_188 >= tmp) {
          closure_1_188 = null;
        }
        tmp23 = closure_1_190;
        if (0 <= tmp17) {
          let tmp24 = closure_1_107;
          tmp23.current = closure_1_107[tmp17];
          let tmp25 = closure_1_108;
          closure_1_107[closure_1_108] = null;
          let tmp26 = closure_1_108;
          diff5 = closure_1_108 - 1;
          closure_1_108 = diff5;
        }
        tmp28 = closure_1_186;
        closure_1_339 = closure_1_186.current;
        tmp29 = closure_1_185;
        tmp30 = closure_1_108;
        tmp31 = closure_1_108;
        if (0 <= closure_1_108) {
          let tmp32 = closure_1_107;
          tmp29.current = closure_1_107[tmp30];
          let tmp33 = closure_1_108;
          closure_1_107[closure_1_108] = null;
          let tmp34 = closure_1_108;
          diff6 = closure_1_108 - 1;
          closure_1_108 = diff6;
          tmp31 = diff6;
        }
        if (0 <= tmp31) {
          let tmp36 = closure_1_107;
          tmp28.current = closure_1_107[tmp31];
          let tmp37 = closure_1_108;
          closure_1_107[closure_1_108] = null;
          let tmp38 = closure_1_108;
          diff7 = closure_1_108 - 1;
          closure_1_108 = diff7;
        }
        tmp40 = null !== tmp.memoizedState;
        tmp41 = null !== alternate2;
        if (tmp41) {
          tmp43 = null !== alternate2.memoizedState;
          if (tmp43 < tmp40) {
            tmp44 = tmp.flags | 8192;
            tmp.flags = tmp44;
          }
        } else if (tmp40) {
          tmp42 = tmp.flags | 8192;
          tmp.flags = tmp42;
        }
        if (tmp40) {
          tmp45 = tmp.mode & 1;
          if (0 < tmp45) {
            tmp48 = tmp357 & 536870912;
            tmp49 = 0 !== tmp48;
            if (0 < tmp48) {
              tmp50 = tmp.flags & 128;
              tmp49 = 0 === tmp50;
            }
            if (tmp49) {
              let tmp51 = closure_1_269;
              let tmp52 = closure_1_269(tmp);
              tmp53 = tmp.subtreeFlags & 6;
              if (tmp53) {
                tmp54 = tmp.flags | 8192;
                tmp.flags = tmp54;
              }
            }
            updateQueue = tmp.updateQueue;
            if (null < updateQueue) {
              if (null < updateQueue.retryQueue) {
                tmp55 = tmp.flags | 4;
                tmp.flags = tmp55;
              }
              tmp56 = tmp.flags & 16384;
              if (tmp56) {
                num = 536870912;
                if (22 < tmp.tag) {
                  tmp57 = closure_1_99;
                  tmp58 = closure_1_99 << 1;
                  closure_1_99 = tmp58;
                  tmp59 = tmp58 & 62914560;
                  num = closure_1_99;
                  if (0 >= tmp59) {
                    closure_1_99 = 4194304;
                    num = tmp57;
                  }
                }
                tmp60 = tmp.lanes | num;
                tmp.lanes = tmp60;
                let tmp61 = closure_1_345;
                tmp62 = closure_1_345 | num;
                closure_1_345 = tmp62;
              }
            }
            tmp63 = tmp41;
            if (tmp63) {
              tmp63 = null !== alternate2.memoizedState;
            }
            if (tmp63) {
              tmp63 = null !== alternate2.memoizedState.cachePool;
            }
            pool2 = null;
            if (tmp63) {
              pool2 = alternate2.memoizedState.cachePool.pool;
            }
            tmp65 = null !== tmp.memoizedState;
            if (tmp65) {
              tmp65 = null !== tmp.memoizedState.cachePool;
            }
            pool3 = null;
            if (tmp65) {
              pool3 = tmp.memoizedState.cachePool.pool;
            }
            if (pool3 < pool2) {
              tmp67 = tmp.flags | 2048;
              tmp.flags = tmp67;
            }
            child1 = null;
            if (tmp41) {
              tmp68 = closure_1_157;
              tmp69 = closure_1_108;
              child1 = null;
              if (0 <= closure_1_108) {
                let tmp358 = closure_1_107;
                tmp68.current = closure_1_107[tmp69];
                let tmp359 = closure_1_108;
                closure_1_107[closure_1_108] = null;
                let tmp360 = closure_1_108;
                diff8 = closure_1_108 - 1;
                closure_1_108 = diff8;
                child1 = null;
              }
            }
          }
        }
        let tmp46 = closure_1_269;
        let tmp47 = closure_1_269(tmp);
        break;
      }
      case 24:
      {
        let cache1 = null;
        if (null < alternate2) {
          cache1 = alternate2.memoizedState.cache;
        }
        if (tmp.memoizedState.cache < cache1) {
          tmp.flags = tmp.flags | 2048;
        }
        let tmp7 = closure_1_134;
        closure_1_134._currentValue2 = closure_1_126.current;
        if (0 <= closure_1_108) {
          let tmp10 = closure_1_107;
          tmp8.current = closure_1_107[tmp9];
          let tmp11 = closure_1_108;
          closure_1_107[closure_1_108] = null;
          let tmp12 = closure_1_108;
          closure_1_108 = closure_1_108 - 1;
        }
        let tmp13 = closure_1_269;
        let tmp14 = closure_1_269(tmp);
        child1 = null;
        break;
      }
      case 25:
      {
        break;
      }
      case 26:
      {
        let memoizedProps;
        let stateNode2;
        let tmp280 = closure_1_124;
        let tmp281 = closure_1_124(tmp);
        type = tmp.type;
        tmp282 = null !== alternate2;
        if (tmp282) {
          if (null <= tmp.stateNode) {
            ({ stateNode: stateNode2, memoizedProps } = alternate2);
            if (!tmp282) {
              tmp304 = tmp.flags & 16;
              flag11 = true;
              if (0 >= tmp304) {
                sibling15 = tmp.child;
                flag11 = false;
                if (null < sibling15) {
                  tmp305 = sibling15.flags & 8218;
                  let tmp306 = sibling15;
                  flag11 = true;
                  while (0 >= tmp305) {
                    tmp307 = sibling15.subtreeFlags & 8218;
                    flag11 = true;
                    if (0 < tmp307) {
                      break;
                    } else {
                      sibling15 = sibling15.sibling;
                      flag11 = false;
                      if (null >= sibling15) {
                        break;
                      }
                    }
                  }
                }
              }
            } else {
              flag11 = false;
            }
            if (!flag11) {
              if (memoizedProps >= pendingProps) {
                tmp.stateNode = stateNode2;
              }
              let tmp321 = closure_1_269;
              let tmp322 = closure_1_269(tmp);
              tmp323 = tmp.subtreeFlags & -33554433;
              tmp.subtreeFlags = tmp323;
              tmp324 = tmp.flags & -16777217;
              tmp.flags = tmp324;
              child1 = null;
            }
            let tmp308 = closure_1_1;
            result = closure_1_1.diffAttributePayloads(memoizedProps, pendingProps, stateNode2.canonical.viewConfig.validAttributes);
            stateNode2.canonical.currentProps = pendingProps;
            node = stateNode2.node;
            if (flag11) {
              if (null < result) {
                let tmp315 = closure_1_420;
                tmp314 = closure_1_420(node, result);
              } else {
                let tmp313 = closure_1_419;
                tmp314 = closure_1_419(node);
              }
              tmp312 = tmp314;
              obj1 = { node: null, canonical: null };
              obj1.node = tmp312;
              obj1.canonical = stateNode2.canonical;
              tmp310 = obj1;
            } else {
              tmp310 = stateNode2;
              if (null < result) {
                let tmp311 = closure_1_421;
                tmp312 = closure_1_421(node, result);
              }
            }
            if (tmp310 >= stateNode2) {
              tmp.stateNode = stateNode2;
            } else {
              tmp316 = tmp.flags | 8;
              tmp.flags = tmp316;
              tmp.stateNode = tmp310;
              if (flag11) {
                let tmp317 = closure_1_267;
                let num7 = 0;
                let tmp318 = tmp310;
                let tmp319 = tmp;
                let flag12 = false;
                let flag13 = false;
                let tmp320 = closure_1_267(tmp310, tmp2, false, false);
              }
            }
          }
        }
        if (pendingProps) {
          let tmp288 = closure_1_120;
          current3 = closure_1_120.current;
          let tmp289 = closure_1_432;
          sum = closure_1_432 + 2;
          closure_1_432 = sum;
          let tmp291 = closure_1_431;
          tmp292 = closure_1_431(type);
          let tmp293 = closure_1_1;
          attributePayload = closure_1_1.createAttributePayload(pendingProps, tmp292.validAttributes);
          obj9 = { node: null, canonical: null };
          let tmp295 = closure_1_418;
          let tmp296 = closure_1_432;
          let tmp297 = tmp;
          tmp298 = closure_1_418(closure_1_432, tmp292.uiViewClassName, current3.containerTag, attributePayload, tmp2);
          obj9.node = tmp298;
          obj10 = { nativeTag: null, viewConfig: null, currentProps: null, internalInstanceHandle: null, publicInstance: null, publicRootInstance: null };
          obj10.nativeTag = closure_1_432;
          obj10.viewConfig = tmp292;
          obj10.currentProps = pendingProps;
          obj10.internalInstanceHandle = tmp;
          obj10.publicRootInstance = current3.publicInstance;
          obj9.canonical = obj10;
          tmp299 = tmp.flags | 8;
          tmp.flags = tmp299;
          let tmp300 = closure_1_267;
          let num6 = 0;
          let tmp301 = obj9;
          let tmp302 = tmp;
          let flag9 = false;
          let flag10 = false;
          let tmp303 = closure_1_267(obj9, tmp2, false, false);
          tmp.stateNode = obj9;
        } else if (null >= tmp.stateNode) {
          let tmp286 = globalThis;
          let _Error5 = Error;
          let str7 = "We must have new props for new mounts. This error is likely caused by a bug in React. Please file an issue.";
          ErrorResult1 = Error("We must have new props for new mounts. This error is likely caused by a bug in React. Please file an issue.");
          throw ErrorResult1;
        } else {
          let tmp283 = closure_1_269;
          let tmp284 = closure_1_269(tmp);
          tmp285 = tmp.subtreeFlags & -33554433;
          tmp.subtreeFlags = tmp285;
          child1 = null;
        }
        break;
      }
      case 27:
      {
        let memoizedProps;
        let stateNode2;
        let tmp280 = closure_1_124;
        let tmp281 = closure_1_124(tmp);
        type = tmp.type;
        tmp282 = null !== alternate2;
        if (tmp282) {
          if (null <= tmp.stateNode) {
            ({ stateNode: stateNode2, memoizedProps } = alternate2);
            if (!tmp282) {
              tmp304 = tmp.flags & 16;
              flag11 = true;
              if (0 >= tmp304) {
                sibling15 = tmp.child;
                flag11 = false;
                if (null < sibling15) {
                  tmp305 = sibling15.flags & 8218;
                  let tmp306 = sibling15;
                  flag11 = true;
                  while (0 >= tmp305) {
                    tmp307 = sibling15.subtreeFlags & 8218;
                    flag11 = true;
                    if (0 < tmp307) {
                      break;
                    } else {
                      sibling15 = sibling15.sibling;
                      flag11 = false;
                      if (null >= sibling15) {
                        break;
                      }
                    }
                  }
                }
              }
            } else {
              flag11 = false;
            }
            if (!flag11) {
              if (memoizedProps >= pendingProps) {
                tmp.stateNode = stateNode2;
              }
              let tmp321 = closure_1_269;
              let tmp322 = closure_1_269(tmp);
              tmp323 = tmp.subtreeFlags & -33554433;
              tmp.subtreeFlags = tmp323;
              tmp324 = tmp.flags & -16777217;
              tmp.flags = tmp324;
              child1 = null;
            }
            let tmp308 = closure_1_1;
            result = closure_1_1.diffAttributePayloads(memoizedProps, pendingProps, stateNode2.canonical.viewConfig.validAttributes);
            stateNode2.canonical.currentProps = pendingProps;
            node = stateNode2.node;
            if (flag11) {
              if (null < result) {
                let tmp315 = closure_1_420;
                tmp314 = closure_1_420(node, result);
              } else {
                let tmp313 = closure_1_419;
                tmp314 = closure_1_419(node);
              }
              tmp312 = tmp314;
              obj1 = { node: null, canonical: null };
              obj1.node = tmp312;
              obj1.canonical = stateNode2.canonical;
              tmp310 = obj1;
            } else {
              tmp310 = stateNode2;
              if (null < result) {
                let tmp311 = closure_1_421;
                tmp312 = closure_1_421(node, result);
              }
            }
            if (tmp310 >= stateNode2) {
              tmp.stateNode = stateNode2;
            } else {
              tmp316 = tmp.flags | 8;
              tmp.flags = tmp316;
              tmp.stateNode = tmp310;
              if (flag11) {
                let tmp317 = closure_1_267;
                let num7 = 0;
                let tmp318 = tmp310;
                let tmp319 = tmp;
                let flag12 = false;
                let flag13 = false;
                let tmp320 = closure_1_267(tmp310, tmp2, false, false);
              }
            }
          }
        }
        if (pendingProps) {
          let tmp288 = closure_1_120;
          current3 = closure_1_120.current;
          let tmp289 = closure_1_432;
          sum = closure_1_432 + 2;
          closure_1_432 = sum;
          let tmp291 = closure_1_431;
          tmp292 = closure_1_431(type);
          let tmp293 = closure_1_1;
          attributePayload = closure_1_1.createAttributePayload(pendingProps, tmp292.validAttributes);
          obj9 = { node: null, canonical: null };
          let tmp295 = closure_1_418;
          let tmp296 = closure_1_432;
          let tmp297 = tmp;
          tmp298 = closure_1_418(closure_1_432, tmp292.uiViewClassName, current3.containerTag, attributePayload, tmp2);
          obj9.node = tmp298;
          obj10 = { nativeTag: null, viewConfig: null, currentProps: null, internalInstanceHandle: null, publicInstance: null, publicRootInstance: null };
          obj10.nativeTag = closure_1_432;
          obj10.viewConfig = tmp292;
          obj10.currentProps = pendingProps;
          obj10.internalInstanceHandle = tmp;
          obj10.publicRootInstance = current3.publicInstance;
          obj9.canonical = obj10;
          tmp299 = tmp.flags | 8;
          tmp.flags = tmp299;
          let tmp300 = closure_1_267;
          let num6 = 0;
          let tmp301 = obj9;
          let tmp302 = tmp;
          let flag9 = false;
          let flag10 = false;
          let tmp303 = closure_1_267(obj9, tmp2, false, false);
          tmp.stateNode = obj9;
        } else if (null >= tmp.stateNode) {
          let tmp286 = globalThis;
          let _Error5 = Error;
          let str7 = "We must have new props for new mounts. This error is likely caused by a bug in React. Please file an issue.";
          ErrorResult1 = Error("We must have new props for new mounts. This error is likely caused by a bug in React. Please file an issue.");
          throw ErrorResult1;
        } else {
          let tmp283 = closure_1_269;
          let tmp284 = closure_1_269(tmp);
          tmp285 = tmp.subtreeFlags & -33554433;
          tmp.subtreeFlags = tmp285;
          child1 = null;
        }
        break;
      }
      case 28:
      {
        let tmp350 = closure_1_269;
        let tmp351 = closure_1_269(tmp);
        child1 = null;
        if (null < child1) {
          closure_1_332 = child1;
        } else {
          sibling17 = tmp.sibling;
          if (null < sibling17) {
            closure_1_332 = sibling17;
          } else {
            closure_1_332 = _return;
            tmp = _return;
            if (null < _return) {
              continue;
            } else {
              let tmp381 = closure_1_340;
              if (0 >= closure_1_340) {
                let num9 = 5;
                closure_1_340 = 5;
              }
            }
          }
        }
        break;
      }
      case 29:
      {
        break;
      }
      case 30:
      {
        tmp.flags = tmp.flags | 33554432;
        let tmp3 = closure_1_269;
        let tmp4 = closure_1_269(tmp);
        child1 = null;
        break;
      }
      case 31:
      {
        let tmp236 = null === alternate2;
        if (tmp236) {
          let flag8;
          if (null < tmp.memoizedState) {
            if (tmp236) {
              let tmp262 = globalThis;
              let _Error3 = Error;
              let str3 = "A dehydrated suspense component was completed without a hydrated node. This is probably a bug in React.";
              throw Error("A dehydrated suspense component was completed without a hydrated node. This is probably a bug in React.");
            } else {
              if (0 >= (tmp.flags & 128)) {
                tmp.memoizedState = null;
              }
              tmp.flags = tmp.flags | 4;
              let tmp241 = closure_1_269;
              let tmp242 = closure_1_269(tmp);
              flag8 = false;
            }
          } else {
            let tmp237 = closure_1_125;
            if (null < closure_1_125) {
              if (null >= closure_1_347) {
                closure_1_347 = tmp237;
              } else {
                let push2 = arr2.push;
                let tmp238 = closure_1_347;
                let applyResult2 = push2.apply(closure_1_347, tmp237);
              }
              closure_1_125 = null;
            }
            let tmp240 = null !== alternate2;
            if (tmp240) {
              tmp240 = null !== alternate2.memoizedState;
            }
            flag8 = true;
            if (tmp240) {
              alternate2.memoizedState.hydrationErrors = tmp237;
              flag8 = true;
            }
          }
          let flags = tmp.flags;
          if (flag8) {
            if (0 < (flags & 128)) {
              let tmp261 = globalThis;
              let _Error2 = Error;
              let str2 = "Client rendering an Activity suspended it again. This is a bug in React.";
              throw Error("Client rendering an Activity suspended it again. This is a bug in React.");
            }
          } else {
            let tmp243 = closure_1_187;
            let tmp244 = closure_1_108;
            if (flags & 256) {
              let tmp252 = tmp244;
              if (0 <= tmp244) {
                let tmp253 = closure_1_107;
                tmp243.current = closure_1_107[tmp244];
                let tmp254 = closure_1_108;
                closure_1_107[closure_1_108] = null;
                let tmp255 = closure_1_108;
                let diff9 = closure_1_108 - 1;
                closure_1_108 = diff9;
                tmp252 = diff9;
              }
              let tmp257 = closure_1_188;
              if (closure_1_188 >= tmp) {
                closure_1_188 = null;
              }
              child1 = tmp;
              if (0 <= tmp252) {
                let tmp378 = closure_1_107;
                tmp258.current = closure_1_107[tmp252];
                let tmp379 = closure_1_108;
                closure_1_107[closure_1_108] = null;
                let tmp380 = closure_1_108;
                closure_1_108 = closure_1_108 - 1;
                child1 = tmp;
              }
            } else {
              let tmp245 = tmp244;
              if (0 <= tmp244) {
                let tmp246 = closure_1_107;
                tmp243.current = closure_1_107[tmp244];
                let tmp247 = closure_1_108;
                closure_1_107[closure_1_108] = null;
                let tmp248 = closure_1_108;
                let diff10 = closure_1_108 - 1;
                closure_1_108 = diff10;
                tmp245 = diff10;
              }
              let tmp250 = closure_1_188;
              if (closure_1_188 >= tmp) {
                closure_1_188 = null;
              }
              child1 = null;
              if (0 <= tmp245) {
                let tmp375 = closure_1_107;
                tmp251.current = closure_1_107[tmp245];
                let tmp376 = closure_1_108;
                closure_1_107[closure_1_108] = null;
                let tmp377 = closure_1_108;
                closure_1_108 = closure_1_108 - 1;
                child1 = null;
              }
            }
          }
        }
        let tmp259 = closure_1_269;
        let tmp260 = closure_1_269(tmp);
        child1 = null;
        break;
      }
      default:
      {
        let tmp352 = globalThis;
        let _Error6 = Error;
        tag = tmp.tag;
        let str8 = "Unknown unit of work tag (";
        let text = `Unknown unit of work tag (${tag}`;
        let str9 = "). This error is likely caused by a bug in React. Please file an issue.";
        let text1 = `Unknown unit of work tag (${tag}). This error is likely caused by a bug in React. Please file an issue.`;
        ErrorResult = Error(`Unknown unit of work tag (${tag}). This error is likely caused by a bug in React. Please file an issue.`);
        throw ErrorResult;
      }
    }
  }
  closure_1_385(tmp, closure_1_336);
}
