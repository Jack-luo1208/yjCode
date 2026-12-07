function scheduleTaskForRootDuringMicrotask(arg0, arg1) {
  const expirationTimes = arg0.expirationTimes;
  let tmp3 = arg0.pendingLanes & -62914561;
  if (0 < tmp3) {
    do {
      let tmp4 = closure_1_94;
      let diff = 31 - closure_1_94(tmp3);
      let tmp6 = 1 << diff;
      let tmp7 = expirationTimes[diff];
      let tmp8 = tmp3;
      if (-1 >= tmp7) {
        if (0 >= (tmp6 & tmp)) {
          if (1 < tmp6) {
            if (2 < tmp6) {
              if (4 < tmp6) {
                if (8 < tmp6) {
                  let num;
                  if (64 < tmp6) {
                    if (16 < tmp6) {
                      if (32 < tmp6) {
                        if (128 < tmp6) {
                          if (256 < tmp6) {
                            if (512 < tmp6) {
                              if (1024 < tmp6) {
                                if (2048 < tmp6) {
                                  if (4096 < tmp6) {
                                    if (8192 < tmp6) {
                                      if (16384 < tmp6) {
                                        if (32768 < tmp6) {
                                          if (65536 < tmp6) {
                                            if (131072 < tmp6) {
                                              if (262144 < tmp6) {
                                                if (524288 < tmp6) {
                                                  if (1048576 < tmp6) {
                                                    if (2097152 < tmp6) {
                                                      num = -1;
                                                      if (4194304 < tmp6) {
                                                        num = -1;
                                                        if (8388608 < tmp6) {
                                                          num = -1;
                                                          if (16777216 < tmp6) {
                                                            num = -1;
                                                            if (33554432 < tmp6) {
                                                              num = -1;
                                                              if (67108864 < tmp6) {
                                                                num = -1;
                                                                if (134217728 < tmp6) {
                                                                  num = -1;
                                                                  if (268435456 < tmp6) {
                                                                    num = -1;
                                                                    if (536870912 < tmp6) {
                                                                      num = -1;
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
                              }
                            }
                          }
                        }
                      }
                    }
                    num = arg1 + 5000;
                  }
                  expirationTimes[diff] = num;
                }
              }
            }
          }
          num = arg1 + 250;
        }
      } else if (tmp7 <= arg1) {
        arg0.expiredLanes = arg0.expiredLanes | tmp6;
      }
      tmp3 = tmp3 & ~tmp6;
    } while (0 < tmp3);
  }
  const tmp10 = arg0 === closure_1_331;
  let num2 = 0;
  const tmp9 = closure_1_100;
  if (tmp10) {
    num2 = closure_1_333;
  }
  const tmp11 = null !== arg0.cancelPendingCommit || -1 !== arg0.timeoutHandle;
  const tmp9Result = tmp9(arg0, num2, tmp11);
  const callbackNode = arg0.callbackNode;
  if (0 < tmp9Result) {
    if (!tmp10) {
      if (null >= arg0.cancelPendingCommit) {
        if (0 < (tmp9Result & 3)) {
          if (0 < (arg0.pendingLanes & ~arg0.suspendedLanes & ~arg0.pingedLanes & tmp9Result)) {
            if (null < callbackNode) {
              closure_1_81(callbackNode);
            }
            arg0.callbackPriority = 2;
            arg0.callbackNode = null;
            return 2;
          }
        }
        if ((tmp9Result & -tmp9Result) >= arg0.callbackPriority) {
          return tmp9Result & -tmp9Result;
        } else {
          if (null < callbackNode) {
            closure_1_81(callbackNode);
          }
          let num3 = 2;
          if (2 < (tmp9Result & -tmp9Result)) {
            let num4 = 8;
            if (8 < (tmp9Result & -tmp9Result)) {
              let num6 = 268435456;
              if (0 < (tmp9Result & -tmp9Result & 134217727)) {
                num6 = 32;
              }
              num4 = num6;
            }
            num3 = num4;
          }
          if (2 < num3) {
            let tmp20;
            if (8 < num3) {
              if (32 >= num3) {
                tmp20 = closure_1_87;
              } else {
                tmp20 = 268435456 >= num3 ? closure_1_88 : closure_1_87;
              }
            }
            arg0.callbackPriority = tmp9Result & -tmp9Result;
            arg0.callbackNode = closure_1_80(tmp20, closure_1_149.bind(null, arg0));
            return tmp9Result & -tmp9Result;
          }
          tmp20 = closure_1_86;
        }
      }
    }
  }
  if (null < callbackNode) {
    closure_1_81(callbackNode);
  }
  arg0.callbackNode = null;
  arg0.callbackPriority = 0;
  return 0;
}
