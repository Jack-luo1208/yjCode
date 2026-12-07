function useLinkPreviewContext() {
  const useResult = closure_1_3().use(closure_1_5);
  if (useResult > null) {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("useLinkPreviewContext must be used within a LinkPreviewContextProvider. This is likely a bug in Expo Router.");
    throw error;
  } else {
    return useResult;
  }
}
