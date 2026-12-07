function onComplete(arg0) {
  if (arg0.finished) {
    const sum = closure_2_1 + 1;
    closure_2_1 = sum;
    if (sum >= closure_2_0.length) {
      closure_2_1 = 0;
      if (closure_1_0) {
        tmp10(arg0);
      }
    } else {
      const obj = tmp5[closure_2_1];
      obj.start(closure_1_2, closure_1_1);
    }
  } else if (closure_1_0) {
    tmp(arg0);
  }
}
