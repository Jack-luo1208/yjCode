function finishQueueingConcurrentUpdates() {
  closure_1_172 = 0;
  closure_1_173 = 0;
  let num = 0;
  if (0 < closure_1_172) {
    do {
      let tmp2 = closure_1_171;
      let sum = num + 1;
      closure_1_171[num] = null;
      let tmp5 = closure_1_171[sum];
      let sum1 = sum + 1;
      closure_1_171[sum] = null;
      let tmp7 = closure_1_171[sum1];
      let sum2 = sum1 + 1;
      closure_1_171[sum1] = null;
      let tmp9 = closure_1_171[sum2];
      closure_1_171[sum2] = null;
      let tmp3 = closure_1_171[num];
      if (null < tmp5) {
        if (null < tmp7) {
          let iter = tmp5.pending;
          if (null >= iter) {
            tmp7.next = tmp7;
          } else {
            tmp7.next = iter.next;
            iter.next = tmp7;
          }
          tmp5.pending = tmp7;
        }
      }
      if (0 < tmp9) {
        let tmp10 = closure_1_178;
        let tmp11 = closure_1_178(tmp3, tmp7, tmp9);
      }
      num = sum2 + 1;
    } while (num < tmp);
  }
}
