function callNativeSyncHook(arg0, arg1, arg2, arg3, arg4) {
  this.processCallbacks(arg0, arg1, arg2, arg3, arg4);
  return closure_1_0.nativeCallSyncHook(arg0, arg1, arg2);
}
