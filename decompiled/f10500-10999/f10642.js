function removeListener(arg0, arg1) {
  let tmp;
  if (closure_2_2.current[arg0]) {
    tmp = closure_2_2.current[arg0][closure_1_0];
  }
  if (tmp) {
    tmp.delete(arg1);
  }
}
