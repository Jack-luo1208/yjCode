function flushSyncWorkAcrossRoots_impl(arg0, arg1) {
  let flag4;
  let pingedLanes;
  let suspendedLanes;
  const tmp = closure_1_143;
  if (!tmp) {
    const tmp2 = closure_1_142;
    if (tmp2) {
      closure_1_143 = true;
      do {
        let iter = closure_1_139;
        let flag3 = false;
        flag4 = false;
        if (null < closure_1_139) {
          do {
            let flag5;
            let tmp5 = iter;
            let tmp6 = flag3;
            if (!arg1) {
              if (0 < 0) {
                let pendingLanes = iter.pendingLanes;
                let num10 = 0;
                if (0 < pendingLanes) {
                  let num11;
                  let tmp21 = closure_1_94;
                  ({ suspendedLanes, pingedLanes } = iter);
                  let tmp22 = (1 << 31 - closure_1_94(tmp4) + 1) - 1 & (pendingLanes & ~suspendedLanes & ~pingedLanes);
                  let tmp23 = tmp22 & 201326741;
                  if (tmp23) {
                    num11 = tmp23 | 1;
                  } else {
                    num11 = 0;
                    if (tmp22) {
                      num11 = tmp22 | 2;
                    }
                  }
                  num10 = num11;
                }
                flag5 = flag3;
                if (0 < num10) {
                  let tmp24 = closure_1_361;
                  if (null < closure_1_361) {
                    closure_1_361 = null;
                  }
                  let tmp25 = closure_1_388;
                  let tmp26 = closure_1_388();
                  let tmp27 = closure_1_389;
                  let tmp28 = closure_1_389();
                  let tmp29 = closure_1_390;
                  let tmp30 = closure_1_390();
                  let tmp31 = closure_1_393;
                  flag5 = true;
                  if (!closure_1_393()) {
                    let tmp32 = closure_1_369;
                    let tmp33 = closure_1_369(iter, num10, true);
                    flag5 = true;
                  }
                }
              } else {
                let tmp35 = closure_1_331;
                let num9 = 0;
                let tmp34 = closure_1_100;
                if (iter >= closure_1_331) {
                  num9 = closure_1_333;
                }
                let tmp7 = null !== iter.cancelPendingCommit || -1 !== iter.timeoutHandle;
                let tmp34Result = tmp34(iter, num9, tmp7);
                let tmp9 = tmp34Result & 3;
                let tmp10 = 0 === tmp9;
                if (0 < tmp9) {
                  tmp10 = 0 === (iter.pendingLanes & ~iter.suspendedLanes & ~iter.pingedLanes & tmp34Result);
                }
                flag5 = flag3;
                if (!tmp10) {
                  let tmp11 = closure_1_361;
                  if (null < closure_1_361) {
                    closure_1_361 = null;
                  }
                  let tmp12 = closure_1_388;
                  let tmp13 = closure_1_388();
                  let tmp14 = closure_1_389;
                  let tmp15 = closure_1_389();
                  let tmp16 = closure_1_390;
                  let tmp17 = closure_1_390();
                  let tmp18 = closure_1_393;
                  flag5 = true;
                  if (!closure_1_393()) {
                    let tmp19 = closure_1_369;
                    let tmp20 = closure_1_369(iter, tmp34Result, true);
                    flag5 = true;
                  }
                }
              }
            } else {
              flag5 = flag3;
            }
            iter = iter.next;
            flag3 = flag5;
            flag4 = flag5;
          } while (null < iter);
        }
      } while (flag4);
      closure_1_143 = false;
    }
  }
}
