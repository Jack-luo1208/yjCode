function f9301() {
  const Animated = closure_2_4().Animated;
  const obj = { toValue: 1, duration: 200, useNativeDriver: closure_2_4().Platform.OS !== "web" };
  const timingResult = Animated.timing(closure_1_0, obj);
  timingResult.start();
}
