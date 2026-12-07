function cb(arg0) {
  closure_3_2[closure_1_0] = true;
  const sum = closure_3_1 + 1;
  closure_3_1 = sum;
  if (sum >= closure_3_0.length) {
    closure_3_1 = 0;
    if (closure_2_0) {
      tmp5(arg0);
    }
  } else if (!arg0.finished) {
    const tmp2 = closure_3_3;
    if (tmp2) {
      closure_3_4.stop();
    }
  }
}
