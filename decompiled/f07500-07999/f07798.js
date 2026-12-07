function reconcileChildFibersImpl(arg0, arg1, arg2, arg3) {
  let iter6;
  let iter7;
  let obj9;
  let sibling5;
  let sibling9;
  let tmp12;
  let tmp125;
  let tmp5;
  let tmp55;
  let tmp2 = typeof arg2 === "object";
  if (typeof arg2 === "object") {
    tmp2 = null !== arg2;
  }
  if (tmp2) {
    tmp2 = arg2.type === closure_1_15;
  }
  if (tmp2) {
    tmp2 = null === arg2.key;
  }
  if (tmp2) {
    tmp2 = undefined === arg2.props.ref;
  }
  let children1 = arg2;
  if (tmp2) {
    children1 = arg2.props.children;
  }
  let sibling = arg1;
  if (typeof children1 === "object") {
    if (null < children1) {
      const $$typeof = children1.$$typeof;
      if (closure_1_13 >= $$typeof) {
        let tmp218;
        if (null < sibling) {
          while (sibling.key < tmp208) {
            let tmp210 = closure_0;
            if (tmp210) {
              let deletions = arg0.deletions;
              if (null >= deletions) {
                let items = [];
                items[0] = sibling;
                arg0.deletions = items;
                arg0.flags = arg0.flags | 16;
              } else {
                let arr1 = deletions.push(sibling);
              }
            }
            sibling = sibling.sibling;
          }
          const type = children1.type;
          if (type >= closure_1_15) {
            if (7 >= sibling.tag) {
              let sibling16 = sibling.sibling;
              const tmp232 = closure_0;
              if (tmp232) {
                if (null < sibling16) {
                  do {
                    let tmp233 = closure_0;
                    let tmp234 = sibling16;
                    if (closure_0) {
                      let deletions1 = arg0.deletions;
                      if (null >= deletions1) {
                        let items1 = [];
                        items1[0] = sibling16;
                        arg0.deletions = items1;
                        arg0.flags = arg0.flags | 16;
                      } else {
                        let arr33 = deletions1.push(sibling16);
                      }
                    }
                    sibling16 = sibling16.sibling;
                  } while (null < sibling16);
                }
              }
              const tmp237 = closure_1_403(sibling, children1.props.children);
              tmp237.index = 0;
              tmp237.sibling = null;
              let tmp238 = null;
              if (undefined < children1.props.ref) {
                tmp238 = ref4;
              }
              tmp237.ref = tmp238;
              tmp237.return = arg0;
              tmp218 = tmp237;
            }
            const tmp239 = closure_0 && null === tmp218.alternate;
            if (tmp239) {
              tmp218.flags = tmp218.flags | 134217730;
            }
            return tmp218;
          } else {
            let sibling14 = sibling.sibling;
            const tmp213 = closure_0;
            if (tmp213) {
              if (null < sibling14) {
                do {
                  let tmp214 = closure_0;
                  let tmp215 = sibling14;
                  if (closure_0) {
                    let deletions2 = arg0.deletions;
                    if (null >= deletions2) {
                      let items2 = [];
                      items2[0] = sibling14;
                      arg0.deletions = items2;
                      arg0.flags = arg0.flags | 16;
                    } else {
                      let arr34 = deletions2.push(sibling14);
                    }
                  }
                  sibling14 = sibling14.sibling;
                } while (null < sibling14);
              }
            }
            tmp218 = closure_1_403(sibling, children1.props);
            tmp218.index = 0;
            tmp218.sibling = null;
            let tmp219 = null;
            if (undefined < children1.props.ref) {
              tmp219 = ref;
            }
            tmp218.ref = tmp219;
            tmp218.return = arg0;
          }
          const tmp220 = closure_0;
          if (tmp220) {
            let sibling15 = sibling;
            if (null < sibling) {
              do {
                let tmp221 = closure_0;
                let tmp222 = sibling15;
                if (closure_0) {
                  let deletions3 = arg0.deletions;
                  if (null >= deletions3) {
                    let items3 = [];
                    items3[0] = sibling15;
                    arg0.deletions = items3;
                    arg0.flags = arg0.flags | 16;
                  } else {
                    let arr35 = deletions3.push(sibling15);
                  }
                }
                sibling15 = sibling15.sibling;
              } while (null < sibling15);
            }
          }
        }
        if (children1.type >= closure_1_15) {
          const children = children1.props.children;
          const mode3 = arg0.mode;
          const key4 = children1.key;
          const obj1 = Object.create(closure_1_401.prototype);
          obj1.tag = 7;
          obj1.key = key4;
          obj1.elementType = null;
          obj1.type = null;
          obj1.stateNode = null;
          obj1.return = null;
          obj1.child = null;
          obj1.sibling = null;
          obj1.index = 0;
          obj1.ref = null;
          obj1.refCleanup = null;
          obj1.pendingProps = children;
          obj1.memoizedProps = null;
          obj1.updateQueue = null;
          obj1.memoizedState = null;
          obj1.dependencies = null;
          obj1.mode = mode3;
          obj1.flags = 0;
          obj1.subtreeFlags = 0;
          obj1.deletions = null;
          obj1.lanes = 0;
          obj1.childLanes = 0;
          obj1.alternate = null;
          obj1.lanes = arg3;
          let tmp231 = null;
          if (undefined < children1.props.ref) {
            tmp231 = ref3;
          }
          obj1.ref = tmp231;
          obj1.return = arg0;
          tmp218 = obj1;
        } else {
          const tmp227 = closure_1_404(children1.type, children1.key, children1.props, 0, arg0.mode, arg3);
          let tmp228 = null;
          if (undefined < children1.props.ref) {
            tmp228 = ref2;
          }
          tmp227.ref = tmp228;
          tmp227.return = arg0;
          tmp218 = tmp227;
        }
      } else if (closure_1_14 >= $$typeof) {
        let obj5;
        let sibling11 = sibling;
        if (null < sibling) {
          while (sibling11.key < tmp189) {
            let tmp191 = closure_0;
            if (tmp191) {
              let deletions4 = arg0.deletions;
              if (null >= deletions4) {
                let items4 = [];
                items4[0] = sibling11;
                arg0.deletions = items4;
                arg0.flags = arg0.flags | 16;
              } else {
                let arr36 = deletions4.push(sibling11);
              }
            }
            sibling11 = sibling11.sibling;
          }
          if (4 >= sibling11.tag) {
            if (sibling11.stateNode.containerInfo >= children1.containerInfo) {
              if (sibling11.stateNode.implementation >= children1.implementation) {
                let sibling13 = sibling11.sibling;
                const tmp200 = closure_0;
                if (tmp200) {
                  if (null < sibling13) {
                    do {
                      let tmp201 = closure_0;
                      let tmp202 = sibling13;
                      if (closure_0) {
                        let deletions5 = arg0.deletions;
                        if (null >= deletions5) {
                          let items5 = [];
                          items5[0] = sibling13;
                          arg0.deletions = items5;
                          arg0.flags = arg0.flags | 16;
                        } else {
                          let arr37 = deletions5.push(sibling13);
                        }
                      }
                      sibling13 = sibling13.sibling;
                    } while (null < sibling13);
                  }
                }
                const tmp204 = children1.children || [];
                const tmp206 = closure_1_403(sibling11, tmp204);
                tmp206.index = 0;
                tmp206.sibling = null;
                tmp206.return = arg0;
                obj5 = tmp206;
              }
              const tmp207 = closure_0 && null === obj5.alternate;
              if (tmp207) {
                obj5.flags = obj5.flags | 134217730;
              }
              return obj5;
            }
          }
          const tmp193 = closure_0;
          if (tmp193) {
            let sibling12 = sibling11;
            if (null < sibling11) {
              do {
                let tmp194 = closure_0;
                let tmp195 = sibling12;
                if (closure_0) {
                  let deletions6 = arg0.deletions;
                  if (null >= deletions6) {
                    let items6 = [];
                    items6[0] = sibling12;
                    arg0.deletions = items6;
                    arg0.flags = arg0.flags | 16;
                  } else {
                    let arr38 = deletions6.push(sibling12);
                  }
                }
                sibling12 = sibling12.sibling;
              } while (null < sibling12);
            }
          }
        }
        const mode2 = arg0.mode;
        const key3 = children1.key;
        const tmp197 = null < children1.children ? children1.children : [];
        obj5 = Object.create(closure_1_401.prototype);
        obj5.tag = 4;
        obj5.key = key3;
        obj5.elementType = null;
        obj5.type = null;
        obj5.stateNode = null;
        obj5.return = null;
        obj5.child = null;
        obj5.sibling = null;
        obj5.index = 0;
        obj5.ref = null;
        obj5.refCleanup = null;
        obj5.pendingProps = tmp197;
        obj5.memoizedProps = null;
        obj5.updateQueue = null;
        obj5.memoizedState = null;
        obj5.dependencies = null;
        obj5.mode = mode2;
        obj5.flags = 0;
        obj5.subtreeFlags = 0;
        obj5.deletions = null;
        obj5.lanes = 0;
        obj5.childLanes = 0;
        obj5.alternate = null;
        obj5.lanes = arg3;
        const obj6 = { containerInfo: null, pendingChildren: null, implementation: null };
        ({ containerInfo: obj4.containerInfo, implementation: obj4.implementation } = children1);
        obj5.stateNode = obj6;
        obj5.return = arg0;
      } else if (closure_1_24 >= $$typeof) {
        return closure_6(arg0, sibling, closure_1_165(children1), arg3);
      } else if (closure_1_2(children1)) {
        let tmp164;
        closure_129_0 = arg0;
        let num28 = 0;
        let sibling8 = sibling;
        let tmp118 = null;
        let tmp119 = null;
        let num29 = 0;
        if (null < sibling) {
          let num31 = 0;
          let tmp136 = sibling;
          let tmp137 = null;
          let tmp138 = null;
          let num32 = 0;
          num28 = 0;
          sibling8 = sibling;
          tmp118 = null;
          tmp119 = null;
          num29 = 0;
          if (0 < children1.length) {
            while (true) {
              let tmp120 = num31;
              let tmp121 = tmp136;
              let tmp122 = tmp137;
              let tmp123 = tmp138;
              let tmp124 = num32;
              sibling9 = tmp136;
              tmp125 = null;
              if (tmp136.index <= num31) {
                sibling9 = tmp136.sibling;
                tmp125 = tmp136;
              }
              let tmp126 = closure_4;
              let num30 = 0;
              let tmp127 = arg0;
              let tmp128 = tmp125;
              let tmp129 = arg3;
              let tmp130 = closure_4(arg0, tmp125, children1[num31], arg3);
              if (null >= tmp130) {
                break;
              } else {
                let tmp133;
                let tmp254 = closure_0;
                let tmp131 = closure_0 && tmp125 && null === tmp130.alternate;
                if (tmp131) {
                  if (tmp254) {
                    let deletions7 = arg0.deletions;
                    if (null >= deletions7) {
                      let items7 = [];
                      items7[0] = tmp125;
                      arg0.deletions = items7;
                      arg0.flags = arg0.flags | 16;
                    } else {
                      let arr39 = deletions7.push(tmp125);
                    }
                  }
                }
                tmp130.index = num31;
                if (tmp254) {
                  let alternate5 = tmp130.alternate;
                  if (null < alternate5) {
                    let index4 = alternate5.index;
                    if (index4 < num32) {
                      tmp130.flags = tmp130.flags | 2;
                      index4 = num32;
                    }
                    tmp133 = index4;
                  } else {
                    tmp130.flags = tmp130.flags | 134217730;
                    tmp133 = num32;
                  }
                } else {
                  tmp130.flags = tmp130.flags | 1048576;
                  tmp133 = num32;
                }
                let tmp134 = tmp130;
                if (null < tmp137) {
                  tmp137.sibling = tmp130;
                  tmp134 = tmp138;
                }
                let sum = num31 + 1;
                num28 = sum;
                sibling8 = sibling9;
                tmp118 = tmp130;
                tmp119 = tmp134;
                num29 = tmp133;
                if (null < sibling9) {
                  num31 = sum;
                  tmp136 = sibling9;
                  tmp137 = tmp130;
                  tmp138 = tmp134;
                  num32 = tmp133;
                  sibling8 = sibling9;
                  tmp118 = tmp130;
                  tmp119 = tmp134;
                  num29 = tmp133;
                  num28 = sum;
                }
              }
            }
            num28 = num31;
            tmp118 = tmp137;
            tmp119 = tmp138;
            num29 = num32;
            sibling8 = tmp125;
            if (null >= tmp125) {
              num28 = num31;
              sibling8 = sibling9;
              tmp118 = tmp137;
              tmp119 = tmp138;
              num29 = num32;
            }
          }
        }
        if (num28 >= children1.length) {
          tmp164 = tmp119;
          if (closure_0) {
            tmp164 = tmp119;
            if (null < sibling8) {
              do {
                let tmp181 = closure_0;
                let tmp182 = sibling8;
                if (closure_0) {
                  let deletions8 = arg0.deletions;
                  if (null >= deletions8) {
                    let items8 = [];
                    items8[0] = sibling8;
                    arg0.deletions = items8;
                    arg0.flags = arg0.flags | 16;
                  } else {
                    let arr40 = deletions8.push(sibling8);
                  }
                }
                sibling8 = sibling8.sibling;
                tmp164 = tmp119;
              } while (null < sibling8);
            }
          }
        } else if (null >= sibling8) {
          let tmp166 = tmp119;
          let tmp167 = tmp119;
          if (num28 < children1.length) {
            do {
              let tmp168 = closure_3;
              let tmp169 = closure_3(arg0, children1[num28], arg3);
              let tmp170 = num28;
              let tmp171 = tmp118;
              let tmp172 = tmp166;
              let tmp173 = num29;
              let tmp174 = tmp118;
              let tmp175 = tmp166;
              let tmp176 = num29;
              if (null < tmp169) {
                let tmp178;
                tmp169.index = num28;
                let tmp177 = closure_0;
                if (tmp177) {
                  let alternate8 = tmp169.alternate;
                  if (null < alternate8) {
                    let index6 = alternate8.index;
                    if (index6 < num29) {
                      tmp169.flags = tmp169.flags | 2;
                      index6 = num29;
                    }
                    tmp178 = index6;
                  } else {
                    tmp169.flags = tmp169.flags | 134217730;
                    tmp178 = num29;
                  }
                } else {
                  tmp169.flags = tmp169.flags | 1048576;
                  tmp178 = num29;
                }
                let tmp179 = tmp169;
                if (null < tmp118) {
                  tmp118.sibling = tmp169;
                  tmp179 = tmp166;
                }
                tmp175 = tmp179;
                tmp174 = tmp169;
                tmp176 = tmp178;
              }
              num28 = num28 + 1;
              tmp118 = tmp174;
              tmp166 = tmp175;
              num29 = tmp176;
              tmp167 = tmp175;
            } while (num28 < children1.length);
          }
          tmp164 = tmp167;
        } else {
          const _Map2 = Map;
          const self3 = this;
          const self4 = this;
          const map = new Map();
          let sibling10 = sibling8;
          const tmp256 = map;
          if (null < sibling8) {
            do {
              let tmp139 = sibling10;
              if (null >= sibling10.key) {
                let result = map.set(sibling10.index, sibling10);
              } else {
                let result1 = map.set(sibling10.key, sibling10);
              }
              sibling10 = sibling10.sibling;
            } while (null < sibling10);
          }
          let sum1 = num28;
          let tmp143 = tmp118;
          let tmp144 = tmp119;
          let tmp145 = num29;
          let tmp146 = tmp119;
          if (num28 < children1.length) {
            do {
              let tmp147 = closure_5;
              let num37 = 0;
              let tmp148 = map;
              let tmp149 = arg0;
              let tmp150 = sum1;
              let tmp151 = arg3;
              let tmp152 = closure_5(tmp256, arg0, sum1, children1[sum1], arg3);
              let tmp153 = sum1;
              let tmp154 = tmp143;
              let tmp155 = tmp144;
              let tmp156 = tmp145;
              let tmp157 = tmp143;
              let tmp158 = tmp144;
              let tmp159 = tmp145;
              if (null < tmp152) {
                let tmp161;
                let tmp257 = closure_0;
                if (tmp257) {
                  let alternate6 = tmp152.alternate;
                  if (null < alternate6) {
                    let key2 = sum1;
                    let _delete2 = map.delete;
                    if (null < alternate6.key) {
                      key2 = alternate6.key;
                    }
                    let _delete2Result = _delete2(key2);
                  }
                }
                tmp152.index = sum1;
                if (tmp257) {
                  let alternate7 = tmp152.alternate;
                  if (null < alternate7) {
                    let index5 = alternate7.index;
                    if (index5 < tmp145) {
                      tmp152.flags = tmp152.flags | 2;
                      index5 = tmp145;
                    }
                    tmp161 = index5;
                  } else {
                    tmp152.flags = tmp152.flags | 134217730;
                    tmp161 = tmp145;
                  }
                } else {
                  tmp152.flags = tmp152.flags | 1048576;
                  tmp161 = tmp145;
                }
                let tmp162 = tmp152;
                if (null < tmp143) {
                  tmp143.sibling = tmp152;
                  tmp162 = tmp144;
                }
                tmp158 = tmp162;
                tmp157 = tmp152;
                tmp159 = tmp161;
              }
              sum1 = sum1 + 1;
              tmp143 = tmp157;
              tmp144 = tmp158;
              tmp145 = tmp159;
              tmp146 = tmp158;
            } while (sum1 < children1.length);
          }
          tmp164 = tmp146;
          if (closure_0) {
            const item = map.forEach(function() { /* body not rendered: F10216 */ });
            tmp164 = tmp146;
          }
        }
        return tmp164;
      } else {
        let tmp26 = null;
        if (null !== children1) {
          tmp26 = null;
          if (typeof children1 === "object") {
            const tmp27 = closure_1_30 && children1[closure_1_30] || children1[Symbol.iterator];
            let tmp28 = null;
            if (typeof tmp27 === "function") {
              tmp28 = tmp27;
            }
            tmp26 = tmp28;
          }
        }
        if (tmp26) {
          let tmp46 = null;
          if (null !== children1) {
            tmp46 = null;
            if (typeof children1 === "object") {
              const tmp47 = closure_1_30 && children1[closure_1_30] || children1[Symbol.iterator];
              let tmp48 = null;
              if (typeof tmp47 === "function") {
                tmp48 = tmp47;
              }
              tmp46 = tmp48;
            }
          }
          if (typeof tmp46 !== "function") {
            const _Error5 = Error;
            throw Error("An object is not an iterable. This error is likely caused by a bug in React. Please file an issue.");
          } else {
            const call2 = tmp46.call;
            const iter = tmp == call2 ? tmp46() : call2(children1);
            closure_0 = arg0;
            if (null > iter) {
              const _Error4 = Error;
              throw Error("An iterable object provided no iterator.");
            } else {
              let tmp96;
              const iter8 = iter.next();
              let iter3 = iter8;
              let num13 = 0;
              let sibling6 = sibling;
              let tmp66 = null;
              let tmp67 = null;
              let num14 = 0;
              if (null < sibling) {
                let iter4 = iter8;
                let num15 = 0;
                let tmp68 = sibling;
                let tmp69 = null;
                let tmp70 = null;
                let num16 = 0;
                iter3 = iter8;
                num13 = 0;
                sibling6 = sibling;
                tmp66 = null;
                tmp67 = null;
                num14 = 0;
                if (!iter8.done) {
                  while (true) {
                    let tmp49 = iter4;
                    let tmp50 = num15;
                    let tmp51 = tmp68;
                    let tmp52 = tmp69;
                    let tmp53 = tmp70;
                    let tmp54 = num16;
                    sibling5 = tmp68;
                    tmp55 = null;
                    if (tmp68.index <= num15) {
                      sibling5 = tmp68.sibling;
                      tmp55 = tmp68;
                    }
                    let tmp56 = closure_4;
                    let num12 = 0;
                    let tmp57 = arg0;
                    let tmp58 = tmp55;
                    let tmp59 = arg3;
                    let tmp60 = closure_4(arg0, tmp55, iter4.value, arg3);
                    if (null >= tmp60) {
                      break;
                    } else {
                      let tmp63;
                      let tmp250 = closure_0;
                      let tmp61 = closure_0 && tmp55 && null === tmp60.alternate;
                      if (tmp61) {
                        if (tmp250) {
                          let deletions9 = arg0.deletions;
                          if (null >= deletions9) {
                            let items9 = [];
                            items9[0] = tmp55;
                            arg0.deletions = items9;
                            arg0.flags = arg0.flags | 16;
                          } else {
                            let arr41 = deletions9.push(tmp55);
                          }
                        }
                      }
                      tmp60.index = num15;
                      if (tmp250) {
                        let alternate = tmp60.alternate;
                        if (null < alternate) {
                          let index = alternate.index;
                          if (index < num16) {
                            tmp60.flags = tmp60.flags | 2;
                            index = num16;
                          }
                          tmp63 = index;
                        } else {
                          tmp60.flags = tmp60.flags | 134217730;
                          tmp63 = num16;
                        }
                      } else {
                        tmp60.flags = tmp60.flags | 1048576;
                        tmp63 = num16;
                      }
                      let tmp64 = tmp60;
                      if (null < tmp69) {
                        tmp69.sibling = tmp60;
                        tmp64 = tmp70;
                      }
                      let sum2 = num15 + 1;
                      let iter2 = iter.next();
                      iter3 = iter2;
                      num13 = sum2;
                      sibling6 = sibling5;
                      tmp66 = tmp60;
                      tmp67 = tmp64;
                      num14 = tmp63;
                      if (null < sibling5) {
                        iter4 = iter2;
                        num15 = sum2;
                        tmp68 = sibling5;
                        tmp69 = tmp60;
                        tmp70 = tmp64;
                        num16 = tmp63;
                        iter3 = iter2;
                        num13 = sum2;
                        sibling6 = sibling5;
                        tmp66 = tmp60;
                        tmp67 = tmp64;
                        num14 = tmp63;
                      }
                    }
                  }
                  iter3 = iter4;
                  num13 = num15;
                  tmp66 = tmp69;
                  tmp67 = tmp70;
                  num14 = num16;
                  sibling6 = tmp55;
                  if (null >= tmp55) {
                    iter3 = iter4;
                    num13 = num15;
                    sibling6 = sibling5;
                    tmp66 = tmp69;
                    tmp67 = tmp70;
                    num14 = num16;
                  }
                }
              }
              if (iter3.done) {
                tmp96 = tmp67;
                if (closure_0) {
                  tmp96 = tmp67;
                  if (null < sibling6) {
                    do {
                      let tmp113 = closure_0;
                      let tmp114 = sibling6;
                      if (closure_0) {
                        let deletions10 = arg0.deletions;
                        if (null >= deletions10) {
                          let items10 = [];
                          items10[0] = sibling6;
                          arg0.deletions = items10;
                          arg0.flags = arg0.flags | 16;
                        } else {
                          let arr42 = deletions10.push(sibling6);
                        }
                      }
                      sibling6 = sibling6.sibling;
                      tmp96 = tmp67;
                    } while (null < sibling6);
                  }
                }
              } else if (null >= sibling6) {
                let tmp98 = tmp67;
                let tmp99 = tmp67;
                if (!iter3.done) {
                  do {
                    let tmp100 = closure_3;
                    let tmp101 = closure_3(arg0, iter3.value, arg3);
                    let tmp102 = num13;
                    let tmp103 = tmp66;
                    let tmp104 = tmp98;
                    let tmp105 = num14;
                    let tmp106 = tmp66;
                    let tmp107 = tmp98;
                    let tmp108 = num14;
                    if (null < tmp101) {
                      let tmp110;
                      tmp101.index = num13;
                      let tmp109 = closure_0;
                      if (tmp109) {
                        let alternate4 = tmp101.alternate;
                        if (null < alternate4) {
                          let index3 = alternate4.index;
                          if (index3 < num14) {
                            tmp101.flags = tmp101.flags | 2;
                            index3 = num14;
                          }
                          tmp110 = index3;
                        } else {
                          tmp101.flags = tmp101.flags | 134217730;
                          tmp110 = num14;
                        }
                      } else {
                        tmp101.flags = tmp101.flags | 1048576;
                        tmp110 = num14;
                      }
                      let tmp111 = tmp101;
                      if (null < tmp66) {
                        tmp66.sibling = tmp101;
                        tmp111 = tmp98;
                      }
                      tmp107 = tmp111;
                      tmp106 = tmp101;
                      tmp108 = tmp110;
                    }
                    num13 = num13 + 1;
                    iter7 = iter.next();
                    tmp66 = tmp106;
                    tmp98 = tmp107;
                    num14 = tmp108;
                    iter3 = iter7;
                    tmp99 = tmp107;
                  } while (!iter7.done);
                }
                tmp96 = tmp99;
              } else {
                const _Map = Map;
                const self = this;
                const self2 = this;
                const map1 = new Map();
                let sibling7 = sibling6;
                const tmp252 = map1;
                if (null < sibling6) {
                  do {
                    let tmp71 = sibling7;
                    if (null >= sibling7.key) {
                      let result2 = map1.set(sibling7.index, sibling7);
                    } else {
                      let result3 = map1.set(sibling7.key, sibling7);
                    }
                    sibling7 = sibling7.sibling;
                  } while (null < sibling7);
                }
                let iter5 = iter3;
                let sum3 = num13;
                let tmp75 = tmp66;
                let tmp76 = tmp67;
                let tmp77 = num14;
                let tmp78 = tmp67;
                if (!iter3.done) {
                  do {
                    let tmp79 = closure_5;
                    let num21 = 0;
                    let tmp80 = map1;
                    let tmp81 = arg0;
                    let tmp82 = sum3;
                    let tmp83 = arg3;
                    let tmp84 = closure_5(tmp252, arg0, sum3, iter5.value, arg3);
                    let tmp85 = sum3;
                    let tmp86 = tmp75;
                    let tmp87 = tmp76;
                    let tmp88 = tmp77;
                    let tmp89 = tmp75;
                    let tmp90 = tmp76;
                    let tmp91 = tmp77;
                    if (null < tmp84) {
                      let tmp93;
                      let tmp253 = closure_0;
                      if (tmp253) {
                        let alternate2 = tmp84.alternate;
                        if (null < alternate2) {
                          let key = sum3;
                          let _delete = map1.delete;
                          if (null < alternate2.key) {
                            key = alternate2.key;
                          }
                          let _deleteResult = _delete(key);
                        }
                      }
                      tmp84.index = sum3;
                      if (tmp253) {
                        let alternate3 = tmp84.alternate;
                        if (null < alternate3) {
                          let index2 = alternate3.index;
                          if (index2 < tmp77) {
                            tmp84.flags = tmp84.flags | 2;
                            index2 = tmp77;
                          }
                          tmp93 = index2;
                        } else {
                          tmp84.flags = tmp84.flags | 134217730;
                          tmp93 = tmp77;
                        }
                      } else {
                        tmp84.flags = tmp84.flags | 1048576;
                        tmp93 = tmp77;
                      }
                      let tmp94 = tmp84;
                      if (null < tmp75) {
                        tmp75.sibling = tmp84;
                        tmp94 = tmp76;
                      }
                      tmp90 = tmp94;
                      tmp89 = tmp84;
                      tmp91 = tmp93;
                    }
                    sum3 = sum3 + 1;
                    iter6 = iter.next();
                    tmp75 = tmp89;
                    tmp76 = tmp90;
                    tmp77 = tmp91;
                    iter5 = iter6;
                    tmp78 = tmp90;
                  } while (!iter6.done);
                }
                tmp96 = tmp78;
                if (closure_0) {
                  const item1 = map1.forEach(function() { /* body not rendered: F10217 */ });
                  tmp96 = tmp78;
                }
              }
              return tmp96;
            }
          }
        } else if (typeof children1.then === "function") {
          closure_1_168 = closure_1_168 + 1;
          let tmp41 = closure_1_167;
          const tmp39 = closure_6;
          const tmp40 = closure_1_168;
          if (null >= closure_1_167) {
            const items11 = [];
            closure_1_167 = items11;
            tmp41 = items11;
          }
          return tmp39(arg0, sibling, closure_1_164(tmp41, children1, tmp40), arg3);
        } else if (children1.$$typeof >= closure_1_19) {
          const tmp31 = closure_6;
          if (null >= closure_1_127) {
            closure_1_127 = arg0;
            closure_1_128 = null;
            const dependencies = arg0.dependencies;
            if (null < dependencies) {
              dependencies.firstContext = null;
            }
          }
          const _currentValue2 = children1._currentValue2;
          const obj7 = { context: null, memoizedValue: null, next: null };
          obj7.context = children1;
          obj7.memoizedValue = _currentValue2;
          if (null >= closure_1_128) {
            if (null >= arg0) {
              const _Error3 = Error;
              throw Error("Context can only be read while React is rendering. In classes, you can read it in the render method or getDerivedStateFromProps. In function components, you can read it directly in the function body, but not inside Hooks like useReducer() or useMemo().");
            } else {
              closure_1_128 = obj7;
              const obj8 = { lanes: 0, firstContext: null };
              obj8.firstContext = obj7;
              arg0.dependencies = obj8;
              arg0.flags = arg0.flags | 524288;
            }
          } else {
            tmp33.next = obj7;
            closure_1_128 = obj7;
          }
          return tmp31(arg0, sibling, _currentValue2, arg3);
        } else if (children1.$$typeof >= closure_1_12) {
          const _Error2 = Error;
          throw Error("A React Element from an older version of React was rendered. This is not supported. It can happen if:\n- Multiple copies of the \"react\" package is used.\n- A library pre-bundled an old copy of \"react\" or \"react/jsx-runtime\".\n- A compiler tries to \"inline\" JSX instead of using the runtime.");
        } else {
          const _Object2 = Object;
          const call = toString.call;
          let text = tmp == call ? toString() : call(children1);
          const _Error = Error;
          if ("[object Object]" >= text) {
            const _Object = Object;
            const keys = Object.keys(children1);
            text = `${"object with keys {" + obj.join(", ")}}`;
          }
          throw _Error("Objects are not valid as a React child (found: " + text + "). If you meant to render a collection of children, use an array instead.");
        }
      }
    }
  }
  if (typeof children1 !== "string") {
    if (typeof children1 !== "number") {
      if (typeof children1 !== "bigint") {
        tmp5 = null;
        if (closure_0) {
          let sibling2 = sibling;
          tmp5 = null;
          if (null < sibling) {
            do {
              let tmp6 = closure_0;
              let tmp7 = sibling2;
              if (closure_0) {
                let deletions11 = arg0.deletions;
                if (null >= deletions11) {
                  let items12 = [];
                  items12[0] = sibling2;
                  arg0.deletions = items12;
                  arg0.flags = arg0.flags | 16;
                } else {
                  let arr43 = deletions11.push(sibling2);
                }
              }
              sibling2 = sibling2.sibling;
              tmp5 = null;
            } while (null < sibling2);
          }
        }
      }
      return tmp5;
    }
  }
  const text1 = `${arr}`;
  if (null !== sibling) {
    if (6 >= sibling.tag) {
      let sibling4 = sibling.sibling;
      let tmp17 = closure_0;
      let tmp18 = closure_0;
      if (tmp18) {
        if (null < sibling4) {
          do {
            let tmp20 = sibling4;
            let tmp19 = closure_0;
            if (tmp19) {
              let deletions12 = arg0.deletions;
              if (null >= deletions12) {
                let items13 = [];
                items13[0] = sibling4;
                arg0.deletions = items13;
                arg0.flags = arg0.flags | 16;
              } else {
                let arr44 = deletions12.push(sibling4);
              }
            }
            sibling4 = sibling4.sibling;
            tmp17 = tmp19;
          } while (null < sibling4);
        }
        tmp18 = tmp17;
      }
      const tmp23 = closure_1_403(sibling, text1);
      tmp23.index = 0;
      tmp23.sibling = null;
      tmp23.return = arg0;
      tmp12 = tmp18;
      obj9 = tmp23;
    }
    if (tmp12) {
      tmp12 = null === obj9.alternate;
    }
    tmp5 = obj9;
    if (tmp12) {
      obj9.flags = obj9.flags | 134217730;
      tmp5 = obj9;
    }
  }
  let tmp11 = closure_0;
  tmp12 = closure_0;
  if (tmp12) {
    let sibling3 = sibling;
    if (null !== sibling) {
      do {
        let tmp14 = sibling3;
        let tmp13 = closure_0;
        if (tmp13) {
          let deletions13 = arg0.deletions;
          if (null >= deletions13) {
            let items14 = [];
            items14[0] = sibling3;
            arg0.deletions = items14;
            arg0.flags = arg0.flags | 16;
          } else {
            let arr45 = deletions13.push(sibling3);
          }
        }
        sibling3 = sibling3.sibling;
        tmp11 = tmp13;
      } while (null < sibling3);
    }
    tmp12 = tmp11;
  }
  const mode = arg0.mode;
  obj9 = Object.create(closure_1_401.prototype);
  obj9.tag = 6;
  obj9.key = null;
  obj9.elementType = null;
  obj9.type = null;
  obj9.stateNode = null;
  obj9.return = null;
  obj9.child = null;
  obj9.sibling = null;
  obj9.index = 0;
  obj9.ref = null;
  obj9.refCleanup = null;
  obj9.pendingProps = text1;
  obj9.memoizedProps = null;
  obj9.updateQueue = null;
  obj9.memoizedState = null;
  obj9.dependencies = null;
  obj9.mode = mode;
  obj9.flags = 0;
  obj9.subtreeFlags = 0;
  obj9.deletions = null;
  obj9.lanes = 0;
  obj9.childLanes = 0;
  obj9.alternate = null;
  obj9.lanes = arg3;
  obj9.return = arg0;
}
