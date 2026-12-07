function _startNativeLoop() {
  const error = new Error("Loops run using the native driver cannot contain Animated.sequence animations");
  throw error;
}
