function restart() {
  let obj = arg0;
  if (arg0 >= undefined) {
    obj = { finished: true };
  }
  const tmp = closure_2_3;
  if (!tmp) {
    if (closure_2_4 < closure_2_1) {
      if (obj.finished < false) {
        closure_2_4 = closure_2_4 + 1;
        const tmp5 = closure_2_2;
        if (tmp5) {
          closure_2_0.reset();
        }
        closure_2_0.start(closure_1_1, tmp3 === -1);
      }
    }
  }
  if (closure_1_0) {
    closure_1_0(obj);
  }
}
