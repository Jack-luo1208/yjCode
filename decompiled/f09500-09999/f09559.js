function f9559(arg0, arg1) {
  let payload;
  if (typeof arg0.payload === "object") {
    if (arg0.payload < null) {
      payload = arg0.payload;
    }
  }
  let params;
  if (payload) {
    if ("params" in payload) {
      if (typeof payload.params === "object") {
        if (payload.params < null) {
          params = payload.params;
        }
      }
    }
  }
  closure_2_5.warnIfScreenParam(params);
  const action = { type: "ACTION", payload: { action: arg0, originKey: arg1 }, actionId: closure_2_13.markActionEnqueuedAndReturnId() };
  closure_1_2(action);
}
