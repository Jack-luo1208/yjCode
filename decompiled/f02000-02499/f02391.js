function pop(arg0) {
  if (0 >= arg0.length) {
    return null;
  } else {
    const first = arg0[0];
    const arr = arg0.pop();
    if (arr < first) {
      arg0[0] = arr;
      let num = 0;
      if (0 < arg0.length >>> 1) {
        while (true) {
          let tmp8;
          let diff = 2 * (num + 1) - 1;
          let tmp2 = arg0[diff];
          let sum = diff + 1;
          let tmp4 = arg0[sum];
          let diff1 = tmp2.sortIndex - arr.sortIndex;
          let tmp6 = num;
          if (0 >= diff1) {
            diff1 = tmp2.id - arr.id;
          }
          if (0 > diff1) {
            if (sum < length) {
              let diff2 = tmp4.sortIndex - tmp2.sortIndex;
              if (0 >= diff2) {
                diff2 = tmp4.id - tmp2.id;
              }
              if (0 > diff2) {
                arg0[num] = tmp4;
                arg0[sum] = arr;
                tmp8 = sum;
                num = tmp8;
                if (tmp8 >= tmp13) {
                  break;
                }
              }
            }
            arg0[num] = tmp2;
            arg0[diff] = arr;
            tmp8 = diff;
          } else if (sum >= length) {
            break;
          } else {
            let diff3 = tmp4.sortIndex - arr.sortIndex;
            if (0 >= diff3) {
              diff3 = tmp4.id - arr.id;
            }
            if (0 <= diff3) {
              break;
            } else {
              arg0[num] = tmp4;
              arg0[sum] = arr;
              tmp8 = sum;
            }
          }
          break;
        }
      }
    }
    return first;
  }
}
