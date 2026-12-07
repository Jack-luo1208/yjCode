function advanceTimers(arg0) {
  let first = null;
  if (0 < closure_1_7.length) {
    first = closure_1_7[0];
  }
  if (null < first) {
    while (true) {
      let arr;
      let tmp2 = first;
      if (null >= first.callback) {
        let tmp7 = closure_1_1;
        let tmp8 = closure_1_7;
        let tmp9 = closure_1_1(closure_1_7);
        arr = closure_1_7;
        let first1 = null;
        if (0 < arr.length) {
          first1 = arr[0];
        }
        first = first1;
        if (null >= first1) {
          break;
        }
      } else if (first.startTime > arg0) {
        break;
      } else {
        let tmp11 = closure_1_1;
        let tmp12 = closure_1_7;
        let tmp13 = closure_1_1(closure_1_7);
        first.sortIndex = first.expirationTime;
        let tmp14 = closure_1_6;
        let length = closure_1_6.length;
        let arr1 = closure_1_6.push(first);
        arr = closure_1_7;
        if (0 < length) {
          while (true) {
            let tmp3 = length - 1 >>> 1;
            let tmp4 = tmp14[tmp3];
            let diff = tmp4.sortIndex - first.sortIndex;
            let tmp6 = length;
            if (0 >= diff) {
              diff = tmp4.id - first.id;
            }
            arr = tmp12;
            if (0 >= diff) {
              break;
            } else {
              tmp14[tmp3] = first;
              tmp14[length] = tmp4;
              arr = tmp12;
              length = tmp3;
              if (0 < tmp3) {
                continue;
              } else {
                break;
              }
              break;
            }
          }
        }
      }
      break;
    }
  }
}
