function performWorkUntilDeadline() {
  let flag3;
  let tmp22Result;
  closure_1_14 = false;
  const tmp = closure_1_20;
  if (tmp) {
    const tmp3 = closure_1_2();
    let tmp4 = tmp3;
    closure_1_22 = tmp3;
    closure_1_12 = false;
    const tmp5 = closure_1_13;
    if (tmp5) {
      closure_1_13 = false;
      closure_1_16(closure_1_21);
      closure_1_21 = -1;
    }
    closure_1_11 = true;
    const tmp9 = closure_1_10;
    closure_1_18(tmp4);
    const tmp15 = closure_1_0(closure_1_6);
    closure_1_9 = tmp15;
    let tmp18 = closure_1_0;
    const tmp13 = closure_1_0;
    if (null < tmp15) {
      if (tmp16.expirationTime <= tmp4) {
        while (true) {
          let tmp39;
          let tmp20 = closure_1_9;
          let tmp21 = closure_1_9;
          let callback = closure_1_9.callback;
          if (typeof callback === "function") {
            let tmp23 = closure_1_9;
            let tmp24 = closure_1_9;
            closure_1_9.callback = null;
            let tmp25 = closure_1_9;
            let tmp26 = closure_1_9;
            closure_1_10 = closure_1_9.priorityLevel;
            let tmp27 = callback;
            let tmp28 = closure_1_9;
            let tmp29 = closure_1_9;
            let tmp30 = tmp4;
            tmp22Result = tmp22(closure_1_9.expirationTime <= tmp4);
            let tmp32 = tmp22Result;
            let tmp33 = closure_1_2;
            tmp4 = closure_1_2();
            if (typeof tmp22Result === "function") {
              break;
            } else {
              let tmp67 = closure_1_9;
              let tmp68 = closure_1_9;
              let tmp69 = closure_1_0;
              let tmp70 = closure_1_6;
              if (closure_1_9 >= closure_1_0(closure_1_6)) {
                let tmp34 = closure_1_1;
                let tmp35 = closure_1_1(tmp70);
              }
              let tmp36 = closure_1_18;
              let tmp37 = tmp4;
              let tmp38 = closure_1_18(tmp4);
              tmp39 = tmp70;
            }
          } else {
            let tmp65 = closure_1_1;
            tmp39 = closure_1_6;
            let tmp66 = closure_1_1(closure_1_6);
          }
          let tmp40 = closure_1_0;
          let tmp41 = closure_1_0(tmp39);
          closure_1_9 = tmp41;
          tmp18 = closure_1_0;
          if (null < tmp41) {
            let tmp43 = tmp41;
            let tmp44 = tmp4;
            if (tmp42.expirationTime <= tmp4) {
              continue;
            } else {
              let tmp71 = closure_1_23;
              tmp18 = tmp40;
              let tmp58 = null;
              closure_1_9 = null;
              let tmp59 = tmp9;
              closure_1_10 = tmp9;
              closure_1_11 = false;
              let tmp60 = flag3;
              if (tmp60) {
                let tmp61 = closure_1_25;
                let tmp62 = closure_1_25();
              } else {
                closure_1_20 = false;
              }
            }
          }
        }
        closure_1_9.callback = tmp22Result;
        closure_1_18(tmp4);
        flag3 = true;
      } else {
        tmp18 = tmp13;
      }
    }
    if (null < closure_1_9) {
      flag3 = true;
    } else {
      const tmp18Result = tmp18(closure_1_7);
      if (null < tmp18Result) {
        closure_1_27(closure_1_19, tmp18Result.startTime - tmp4);
      }
      flag3 = false;
    }
  }
}
