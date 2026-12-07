function f10070(arg0, arg1, arg2) {
  closure_1_43(arg0, arg1, arg2);
  const _controlledWritableStream = arg0._controlledWritableStream;
  let tmp2 = closure_1_71(_controlledWritableStream);
  if (!tmp2) {
    tmp2 = "writable" !== _controlledWritableStream._state;
  }
  if (!tmp2) {
    closure_1_72(_controlledWritableStream, closure_1_82(arg0));
  }
  closure_1_80(arg0);
}
