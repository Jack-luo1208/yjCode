function FetchResponse(arg0) {
  const obj = new closure_1_6(tmp3, tmp2, tmp);
  closure_129_0 = obj;
  const tmp4 = closure_1_7;
  if (typeof closure_1_2 !== "function") {
    const merged = Object.assign();
  }
  const obj1 = { body: null, metadata: null };
  const merged1 = Object.assign({ streamingState: "none", stream: null, consumed: false, detach: null });
  merged1.cloned = false;
  obj1.body = merged1;
  obj[tmp4] = obj1;
  obj.bodyStreamClosed = false;
  obj.bodyStreamController = null;
  obj.abortReason = undefined;
  obj.finalize = function finalize() { /* body not rendered: F8541 */ };
  obj.abortCleanupFunction = arg0;
  obj.addListener("readyForJSFinalization", obj.finalize);
  return obj;
}
