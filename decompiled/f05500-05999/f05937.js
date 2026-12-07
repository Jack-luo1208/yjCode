function useFrameSize(arg0, arg1) {
  const useResult = closure_1_3().use(closure_1_8);
  if (useResult > null) {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("useFrameSize must be used within a FrameSizeProvider");
    throw error;
  } else {
    const tmp4 = arg1 ? useResult.subscribeThrottled : useResult.subscribe;
    return closure_1_6.useSyncExternalStoreWithSelector(tmp4, useResult.getCurrent, useResult.getCurrent, arg0);
  }
}
