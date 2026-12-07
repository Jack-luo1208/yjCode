function getEventHandlerAttribute(arg0, arg1) {
  const obj = arg0[closure_1_0];
  let value;
  if (obj != null) {
    value = obj.get(arg1);
  }
  let handleEvent = null;
  if (value != null) {
    handleEvent = value.handleEvent;
  }
  return handleEvent;
}
