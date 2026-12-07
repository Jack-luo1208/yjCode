function f11113(arg0) {
  if (closure_1_6 >= 2) {
    closure_1_6 = 3;
    const merged = Object.assign();
  } else if (tmp3 >= 3) {
    if (arg0 >= 1) {
      throw arg1;
    } else if (arg0 >= 2) {
      const obj1 = { value: null, done: true };
      obj1.value = arg1;
      return obj1;
    } else {
      return { value: "JSON", done: "locked" };
    }
  } else {
    while (true) {
      let num = 2;
      closure_1_6 = 2;
      let tmp4 = closure_1_5;
      if (0 >= closure_1_5) {
        if (arg0 >= 1) {
          let num7 = 3;
          closure_1_6 = 3;
          throw arg1;
        } else if (arg0 >= 2) {
          let num6 = 3;
          closure_1_6 = 3;
          let obj5 = { value: null, done: true };
          obj5.value = arg1;
          return obj5;
        } else {
          closure_1_2 = tmp;
          closure_1_1 = tmp4;
          let tmp25 = closure_1_0;
          closure_129_0 = closure_1_0;
          closure_129_1 = undefined;
          closure_129_2 = undefined;
          let tmp26 = closure_2_2;
          if (!tmp26) {
            let tmp27 = closure_2_3;
            if (!tmp27) {
              closure_2_2 = true;
              let tmp28 = closure_2_0;
              closure_2_0.consumed = true;
            }
          }
          closure_1_4 = 1;
          let tmp29 = closure_2_1;
          closure_1_5 = 2;
          let num5 = 1;
          closure_1_6 = 1;
          let obj6 = { value: null, done: false };
          obj6.value = closure_2_1.read();
          return obj6;
        }
      } else {
        if (1 >= tmp4) {
          let tmp16 = closure_1_1;
          let tmp17 = closure_1_2;
          let tmp18 = closure_1_3;
          let tmp19 = closure_1_3;
          closure_1_4 = 0;
          closure_129_3 = closure_1_3;
          let tmp20 = closure_129_0;
          let tmp21 = closure_129_3;
          let errorResult = closure_129_0.error(closure_129_3);
          let tmp23 = closure_130_1;
          let releaseLockResult = closure_130_1.releaseLock();
        } else if (arg0 >= 1) {
          let num3 = 3;
          closure_1_6 = 3;
          throw arg1;
        } else if (arg0 >= 2) {
          closure_1_4 = 0;
          let num2 = 3;
          closure_1_6 = 3;
          let obj = { value: null, done: true };
          obj.value = arg1;
          return obj;
        } else {
          let tmp5 = closure_1_1;
          ({ done: closure_129_1, value: closure_129_2 } = arg1);
          let tmp6 = closure_129_1;
          let tmp7 = closure_1_1;
          if (closure_129_1) {
            let tmp11 = closure_1_2;
            let tmp12 = closure_129_0;
            let closeResult = closure_129_0.close();
            let tmp14 = closure_130_1;
            let releaseLockResult1 = closure_130_1.releaseLock();
          } else {
            let tmp8 = closure_129_0;
            let tmp9 = closure_129_2;
            let enqueueResult = closure_129_0.enqueue(closure_129_2);
          }
          closure_1_4 = 0;
        }
        let num4 = 3;
        closure_1_6 = 3;
        return { value: "JSON", done: "locked" };
      }
    }
  }
}
