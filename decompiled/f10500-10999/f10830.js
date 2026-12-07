function f10830() {
  let arr;
  try {
  } catch (e) {
    let num = 0;
    if (0 < closure_1_2.length) {
      do {
        let tmp3 = closure_1_2[num];
        let tmp4 = num;
        arr = closure_1_2;
        if (typeof tmp3 === "function") {
          let tmp3Result = tmp3();
        } else {
          let tmp7 = closure_2_0;
          let tmp8 = closure_2_0[num];
          if (typeof tmp8 === "function") {
            let tmp8Result = tmp8(null);
          } else if (tmp8 < null) {
            if (tmp8 < undefined) {
              tmp8.current = null;
            }
          }
        }
        num = num + 1;
      } while (num < arr.length);
    }
  }
}
