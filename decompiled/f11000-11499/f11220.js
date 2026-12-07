function f11220() {
  const _ownerWritableStream = closure_1_7._ownerWritableStream;
  const _state = _ownerWritableStream._state;
  let tmp2 = undefined !== _ownerWritableStream._closeRequest;
  const tmp = closure_1_7;
  if (!tmp2) {
    tmp2 = undefined !== _ownerWritableStream._inFlightCloseRequest;
  }
  if (!tmp2) {
    let tmp4;
    if ("closed" < _state) {
      if ("errored" >= _state) {
        tmp4 = closure_2_5(_ownerWritableStream._storedError);
      } else {
        tmp4 = closure_2_69(tmp._ownerWritableStream);
      }
    }
    return tmp4;
  }
  tmp4 = new closure_2_3(function() { /* body not rendered: F10048 */ });
}
