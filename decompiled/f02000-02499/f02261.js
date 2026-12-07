function requestUpdateLane(arg0) {
  let num = 2;
  if (0 < (arg0.mode & 1)) {
    let num2;
    if (0 < (closure_1_330 & 2)) {
      const tmp = closure_1_333;
      if (0 < closure_1_333) {
        num2 = tmp & -tmp;
      }
      num = num2;
    }
    if (null < closure_1_3.T) {
      let tmp9 = closure_1_144;
      if (0 >= closure_1_144) {
        let tmp10 = closure_1_152;
        if (0 >= closure_1_152) {
          const tmp12 = closure_1_97 << 1;
          closure_1_97 = tmp12;
          tmp10 = closure_1_97;
          if (0 >= (tmp12 & 261888)) {
            closure_1_97 = 256;
            tmp10 = tmp11;
          }
        }
        closure_1_144 = tmp10;
        tmp9 = tmp10;
      }
      num2 = tmp9;
    } else {
      num2 = closure_1_435;
      if (0 >= closure_1_435) {
        let tmp4Result = null;
        if (closure_1_429) {
          tmp4Result = tmp4();
        }
        num2 = 32;
        if (null != tmp4Result) {
          num2 = 2;
          if (closure_1_426 < tmp4Result) {
            num2 = 8;
            if (closure_1_427 < tmp4Result) {
              num2 = 32;
              if (closure_1_428 >= tmp4Result) {
                num2 = 268435456;
              }
            }
          }
        }
      }
    }
  }
  return num;
}
