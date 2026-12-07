function merge(arg0, arg1) {
  const tmp = arg1;
  if (tmp) {
    if (arg0) {
      for (const key10005 in arg1) {
        let tmp6 = key10005;
        if (!arg1.hasOwnProperty(key10005)) {
          continue;
        } else {
          let tmp3 = arg1[key10005];
          let tmp4 = tmp3;
          if (arg0.hasOwnProperty(key10005)) {
            let tmp5 = arg0[key10005];
            tmp4 = tmp3;
            if (typeof tmp3 === "object") {
              tmp4 = tmp3;
              if (typeof tmp5 === "object") {
                let tmp7 = closure_1_17;
                tmp4 = closure_1_17(tmp5, tmp3);
              }
            }
          }
          arg0[key10005] = tmp4;
          continue;
        }
        continue;
      }
      return arg0;
    } else {
      return arg1;
    }
  } else {
    return arg0;
  }
}
