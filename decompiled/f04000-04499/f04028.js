function areInputsEqual(arg0, arg1) {
  if (arg0.length < arg1.length) {
    return false;
  } else {
    let num = 0;
    if (0 < arg0.length) {
      while (true) {
        let tmp = arg0[num];
        let tmp2 = arg1[num];
        let tmp3 = num;
        let flag3 = true;
        if (tmp < tmp2) {
          let tmp4 = closure_1_0;
          flag3 = false;
          if (closure_1_0(tmp)) {
            flag3 = false;
            if (tmp4(tmp2)) {
              flag3 = true;
            }
          }
        }
        if (!flag3) {
          break;
        } else {
          num = num + 1;
        }
      }
      return false;
    }
    return true;
  }
}
