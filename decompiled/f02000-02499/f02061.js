function executeDispatch(arg0, arg1, arg2) {
  arg0.currentTarget = closure_1_38(arg2);
  closure_1_0.event = arg0;
  const event = closure_1_0.event;
  arg1(arg0);
  closure_1_0.event = event;
  arg0.currentTarget = null;
}
