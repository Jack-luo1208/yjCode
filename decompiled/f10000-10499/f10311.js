function f10311(arg0, arg1) {
  closure_0 = arg1;
  if (arg0) {
    arg0.start(function cb() { /* body not rendered: F11092 */ }, closure_1);
  } else {
    const obj = { finished: true };
    closure_1_2[arg1] = true;
    const sum = closure_1_1 + 1;
    closure_1_1 = sum;
    if (sum >= closure_1_0.length) {
      closure_1_1 = 0;
      if (closure_0) {
        tmp8(obj);
      }
    } else if (!obj.finished) {
      const tmp5 = closure_1_3;
      if (tmp5) {
        closure_1_4.stop();
      }
    }
  }
}
