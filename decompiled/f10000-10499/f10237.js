function next() {
  let arr;
  const sum = closure_1_1 + 1;
  closure_1_1 = sum;
  if (sum < closure_1_0.length) {
    while (true) {
      let tmp3 = closure_2_1;
      let call = closure_2_1.call;
      arr = closure_1_0;
      let tmp4 = closure_1_1;
      if (tmp == call ? tmp3(tmp4) : call(arr, tmp4)) {
        break;
      } else {
        let tmp5 = closure_1_1;
        let sum1 = closure_1_1 + 1;
        closure_1_1 = sum1;
      }
    }
    closure_1_2.value = arr[closure_1_1];
    closure_1_2.done = false;
    return closure_1_2;
  }
  closure_1_2.value = undefined;
  closure_1_2.done = true;
  return closure_1_2;
}
