function throwIfNoNativeResizeObserver() {
  const error = new Error("Missing native implementation of ResizeObserver");
  throw error;
}
