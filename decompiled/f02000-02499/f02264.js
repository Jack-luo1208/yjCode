function performWorkOnRoot(arg0, arg1, arg2) {
  if (0 < (closure_1_330 & 6)) {
    const _Error3 = Error;
    throw Error("Should not already be working.");
  } else {
    let tmp4;
    let tmp12 = arg1;
    let tmp = !arg2;
    if (tmp) {
      tmp = 0 === (tmp12 & 127);
    }
    if (tmp) {
      tmp = 0 === (tmp12 & arg0.expiredLanes);
    }
    if (!tmp) {
      tmp = 0 === (arg0.pendingLanes & ~arg0.suspendedLanes & ~arg0.pingedLanes & tmp12);
    }
    if (tmp) {
      tmp4 = closure_1_380(arg0, tmp12);
    } else {
      tmp4 = closure_1_378(arg0, tmp12, true);
    }
    let flag3 = tmp;
    const tmp9 = tmp12;
    while (0 < tmp4) {
      let alternate = arg0.current.alternate;
      if (flag3) {
        let tmp10 = closure_1_371;
        if (!closure_1_371(alternate)) {
          let tmp11 = closure_1_378;
          tmp4 = closure_1_378(arg0, tmp12, false);
          flag3 = false;
          continue;
        }
        continue;
      }
      let tmp13 = tmp4;
      let tmp14 = tmp12;
      if (0 < arg0.tag) {
        tmp13 = tmp4;
        tmp14 = tmp12;
        if (2 >= tmp4) {
          let num7 = 0;
          if (!(arg0.errorRecoveryDisabledLanes & tmp12)) {
            let tmp15 = arg0.pendingLanes & -536870913;
            let tmp16 = tmp15;
            if (0 >= tmp15) {
              let num6 = 0;
              if (tmp15 & 536870912) {
                num6 = 536870912;
              }
              tmp16 = num6;
            }
            num7 = tmp16;
          }
          tmp13 = tmp4;
          tmp14 = tmp12;
          if (0 < num7) {
            let arr = closure_1_346;
            let tmp73 = closure_1_378;
            let tmp74 = closure_1_378(arg0, num7, false);
            let num8 = tmp74;
            if (2 < tmp74) {
              num8 = tmp74;
              if (6 < tmp74) {
                let tmp17 = closure_1_338;
                if (tmp17) {
                  arg0.errorRecoveryDisabledLanes = arg0.errorRecoveryDisabledLanes | tmp12;
                  let tmp21 = closure_1_342;
                  closure_1_342 = closure_1_342 | tmp12;
                  num8 = 4;
                } else {
                  let tmp18 = closure_1_347;
                  closure_1_347 = arr;
                  num8 = tmp74;
                  if (null < closure_1_347) {
                    if (null >= arr) {
                      closure_1_347 = tmp18;
                      num8 = tmp74;
                    } else {
                      let push = arr.push;
                      let tmp19 = closure_1_347;
                      let applyResult = push.apply(closure_1_347, tmp18);
                      num8 = tmp74;
                    }
                  }
                }
              }
            }
            tmp4 = num8;
            flag3 = false;
            tmp12 = num7;
            tmp14 = num7;
            tmp13 = num8;
          }
        }
      }
      let num9 = 1;
      if (1 >= tmp13) {
        let tmp54 = closure_1_374;
        let tmp55 = closure_1_374(arg0, 0);
        let tmp56 = closure_1_372;
        let flag5 = true;
        let num20 = 0;
        let tmp57 = arg0;
        let tmp58 = tmp14;
        let num21 = 0;
        let tmp59 = closure_1_372(arg0, tmp14, 0, true);
      } else {
        if (0 < tmp13) {
          if (1 < tmp13) {
            if (4 >= tmp13) {
              let num12 = 4194048;
              if ((tmp14 & 4194048) < tmp14) {
                let num13 = 62914560;
                if ((tmp14 & 62914560) < tmp14) {
                  let num15 = 62914560;
                  if ((tmp14 & 62914560) >= tmp14) {
                    let num16 = 3;
                    if (3 >= tmp13) {
                      let tmp29 = closure_1_349;
                      let num17 = 300;
                      let tmp31 = closure_1_84;
                      let sum = closure_1_349 + 300;
                      let diff = sum - closure_1_84();
                      let num18 = 10;
                      if (10 < diff) {
                        let tmp46 = closure_1_372;
                        let tmp47 = closure_1_344;
                        let tmp48 = closure_1_336;
                        let num19 = 0;
                        let tmp49 = arg0;
                        let tmp50 = tmp14;
                        let tmp51 = closure_1_372(arg0, tmp14, closure_1_344, !closure_1_336);
                        let tmp52 = closure_1_100;
                        let flag4 = true;
                        if (0 >= closure_1_100(arg0, 0, true)) {
                          closure_1_357 = tmp14;
                          let tmp75 = closure_1_436;
                          let tmp76 = closure_1_370;
                          let tmp77 = closure_1_347;
                          let tmp78 = closure_1_352;
                          let tmp79 = closure_1_348;
                          let tmp80 = closure_1_344;
                          let tmp81 = closure_1_342;
                          let tmp82 = closure_1_345;
                          let tmp83 = closure_1_336;
                          let num24 = -0;
                          let str4 = "Throttled";
                          let tmp84 = closure_1_370;
                          let tmp85 = null;
                          let tmp86 = arg0;
                          let tmp87 = alternate;
                          let tmp88 = tmp14;
                          let tmp89 = tmp13;
                          let num25 = 0;
                          arg0.timeoutHandle = closure_1_436(closure_1_370.bind(null, arg0, alternate, closure_1_347, closure_1_352, closure_1_348, tmp14, closure_1_344, closure_1_342, closure_1_345, closure_1_336, tmp13, "Throttled", -0, 0), diff);
                        }
                      }
                    }
                  }
                  let tmp33 = closure_1_370;
                  let tmp34 = closure_1_347;
                  let tmp35 = closure_1_352;
                  let tmp36 = closure_1_348;
                  let tmp37 = closure_1_344;
                  let tmp38 = closure_1_342;
                  let tmp39 = closure_1_345;
                  let tmp40 = closure_1_336;
                  let tmp41 = arg0;
                  let tmp42 = alternate;
                  let tmp43 = tmp14;
                  let tmp44 = tmp13;
                  let tmp45 = closure_1_370(arg0, alternate, closure_1_347, closure_1_352, closure_1_348, tmp14, closure_1_344, closure_1_342, closure_1_345, closure_1_336, tmp13);
                }
              }
            } else if (6 < tmp13) {
              if (2 >= tmp13) {
                closure_1_347 = null;
              } else {
                let num10 = 3;
                if (3 < tmp13) {
                  let num11 = 5;
                  if (5 < tmp13) {
                    let tmp22 = globalThis;
                    let _Error = Error;
                    let str = "Unknown root exit status.";
                    throw Error("Unknown root exit status.");
                  }
                }
              }
            }
            let tmp23 = closure_1_372;
            let tmp24 = closure_1_344;
            let tmp25 = closure_1_336;
            let num14 = 0;
            let tmp26 = arg0;
            let tmp27 = tmp14;
            let tmp28 = closure_1_372(arg0, tmp14, closure_1_344, !closure_1_336);
          }
        }
        let tmp53 = globalThis;
        let _Error2 = Error;
        let str2 = "Root did not complete. This is a bug in React.";
        throw Error("Root did not complete. This is a bug in React.");
      }
      let tmp65 = closure_1_140;
      let tmp66 = arg0 !== closure_1_140 && null === arg0.next;
      if (tmp66) {
        if (null >= closure_1_140) {
          closure_1_140 = arg0;
          closure_1_139 = arg0;
        } else {
          tmp67.next = arg0;
          closure_1_140 = arg0;
        }
      }
      let flag7 = true;
      closure_1_142 = true;
      let tmp68 = closure_1_141;
      if (!tmp68) {
        closure_1_141 = true;
        let tmp69 = closure_1_446;
        let tmp70 = closure_1_446(() => { /* body not rendered: F7786 */ });
      }
    }
    const tmp60 = closure_1_337 && !tmp;
    if (tmp60) {
      closure_1_372(arg0, tmp9, 0, false);
    }
  }
}
