function f10345() {
  const tmp = closure_2_8;
  if (!closure_2_8.default.shouldSignalBatch) {
    const API = tmp.default.API;
    API.flushQueue();
  }
  closure_0 = null;
  if (closure_5.__isNative) {
    const nativeEventEmitter = tmp.default.nativeEventEmitter;
    closure_0 = nativeEventEmitter.addListener("onUserDrivenAnimationEnded", () => { /* body not rendered: F11096 */ });
  }
  return () => { /* body not rendered: F11097 */ };
}
