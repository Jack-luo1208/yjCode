function addPoolingTo(arg0, arg1) {
  let tmp = arg1;
  arg0.instancePool = [];
  if (!arg1) {
    tmp = closure_1_3;
  }
  arg0.getPooled = tmp;
  if (!arg0.poolSize) {
    arg0.poolSize = closure_1_2;
  }
  arg0.release = closure_1_1;
  return arg0;
}
