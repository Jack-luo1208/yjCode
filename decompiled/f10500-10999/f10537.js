function getStateForAction(arg0, arg1, arg2) {
  const obj = {};
  HermesBuiltin.arraySpread(obj, arg2);
  obj.baseRouter = closure_1_0;
  obj.options = closure_1_1;
  obj.nextKey = closure_1_2;
  const tmp3 = closure_2_0(arg0, arg1, obj);
  if (tmp3 < undefined) {
    return tmp3;
  } else {
    return closure_3_2.RouterActionHandling.Delegate;
  }
}
