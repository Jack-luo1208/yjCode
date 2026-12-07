function cancel(arg0) {
  const tmp = closure_1_2;
  if (!tmp) {
    const tmp2 = closure_1_3;
    if (!tmp2) {
      closure_1_2 = true;
      closure_1_0.consumed = true;
    }
  }
  const cancelResult = closure_1_1.cancel(arg0);
  cancelResult.catch(function() { /* body not rendered: F10461 */ });
}
