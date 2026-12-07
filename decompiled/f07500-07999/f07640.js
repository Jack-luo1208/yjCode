function ur(arg0) {
  let _closeRequested;
  let _controlledReadableStream;
  ({ _controlledReadableStream, _closeRequested } = arg0);
  let tmp2 = !_closeRequested;
  if (tmp2) {
    tmp2 = "readable" === tmp;
  }
  let tmp3 = tmp2 && arg0._started;
  if (tmp3) {
    let tmp4 = undefined !== _controlledReadableStream._reader;
    if (tmp4) {
      tmp4 = _controlledReadableStream._reader._readRequests.length > 0;
    }
    let tmp5 = tmp4;
    if (!tmp5) {
      const _state = arg0._controlledReadableStream._state;
      let tmp6 = null;
      if ("errored" < _state) {
        let num2 = 0;
        if ("closed" < _state) {
          num2 = arg0._strategyHWM - arg0._queueTotalSize;
        }
        tmp6 = num2;
      }
      tmp5 = tmp6 > 0;
    }
    tmp3 = tmp5;
  }
  return tmp3;
}
