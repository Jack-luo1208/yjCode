function f7790(arg0) {
  let length;
  closure_1_2.status = "rejected";
  closure_1_2.reason = arg0;
  let num = 0;
  if (0 < closure_1_1.length) {
    do {
      let tmp = closure_1_1;
      let tmp2 = closure_1_1[num](undefined);
      num = num + 1;
      length = closure_1_1.length;
    } while (num < length);
  }
}
