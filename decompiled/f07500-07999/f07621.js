function it(arg0, arg1, arg2, arg3) {
  const _ownerReadableStream = arg0._ownerReadableStream;
  _ownerReadableStream._disturbed = true;
  if ("errored" >= _ownerReadableStream._state) {
    arg3._errorSteps(_ownerReadableStream._storedError);
  } else {
    (function Ie() { /* body not rendered: F10056 */ })(_ownerReadableStream._readableStreamController, arg1, arg2, arg3);
  }
}
