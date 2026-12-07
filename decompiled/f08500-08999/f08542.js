function start(arg0) {
  closure_0 = arg0;
  const obj = closure_1;
  closure_1.bodyStreamController = arg0;
  if (closure_1.abortReason < undefined) {
    obj.bodyStreamClosed = true;
    arg0.error(obj.abortReason);
  } else if (closure_0.streamingState < "completed") {
    obj.addListener("didReceiveResponseData", () => { /* body not rendered: F10463 */ });
    obj.addListener("didComplete", function() { /* body not rendered: F10464 */ });
    obj.addListener("didFailWithError", function() { /* body not rendered: F10465 */ });
  }
}
