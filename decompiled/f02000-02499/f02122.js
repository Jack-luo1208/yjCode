function enqueueUpdate$1(arg0, arg1, arg2, arg3) {
  const tmp = +closure_1_172;
  closure_1_172 = tmp + 1;
  closure_1_171[tmp] = arg0;
  const tmp2 = +closure_1_172;
  closure_1_172 = tmp2 + 1;
  closure_1_171[tmp2] = arg1;
  const tmp3 = +closure_1_172;
  closure_1_172 = tmp3 + 1;
  closure_1_171[tmp3] = arg2;
  const tmp4 = +closure_1_172;
  closure_1_172 = tmp4 + 1;
  closure_1_171[tmp4] = 0;
  closure_1_173 = closure_1_173 | 0;
  arg0.lanes = arg0.lanes | 0;
  const alternate = arg0.alternate;
  if (null < alternate) {
    alternate.lanes = alternate.lanes | 0;
  }
}
