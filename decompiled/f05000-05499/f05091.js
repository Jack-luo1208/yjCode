function isActionHandled(arg0) {
  let tmp = arg0 !== null;
  if (tmp) {
    tmp = arg0 !== closure_1_0.RouterActionHandling.Unhandled;
  }
  return tmp;
}
