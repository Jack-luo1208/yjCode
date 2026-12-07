function pushHostContainer(arg0, arg1) {
  const sum = closure_1_108 + 1;
  closure_1_108 = sum;
  const tmp2 = closure_1_107;
  closure_1_107[sum] = closure_1_120.current;
  closure_1_120.current = arg1;
  const sum1 = closure_1_108 + 1;
  closure_1_108 = sum1;
  closure_1_107[sum1] = closure_1_119.current;
  closure_1_119.current = arg0;
  const tmp4 = closure_1_118;
  const sum2 = closure_1_108 + 1;
  closure_1_108 = sum2;
  closure_1_107[sum2] = closure_1_118.current;
  closure_1_118.current = null;
  let tmp7 = closure_1_108;
  const tmp6 = closure_1_433;
  if (0 <= closure_1_108) {
    tmp4.current = tmp2[closure_1_108];
    tmp2[closure_1_108] = null;
    const diff = closure_1_108 - 1;
    closure_1_108 = diff;
    tmp7 = diff;
  }
  const sum3 = tmp7 + 1;
  closure_1_108 = sum3;
  tmp2[sum3] = tmp4.current;
  tmp4.current = tmp6;
}
