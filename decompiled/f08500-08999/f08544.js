function cancel(arg0) {
  closure_1_1.bodyStreamClosed = true;
  const tmp = closure_1_0;
  const obj = closure_1_1;
  tmp.consumed = true;
  obj.cancelStreaming(String(arg0));
}
