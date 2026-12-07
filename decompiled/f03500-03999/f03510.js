function isNativeDriverForced() {
  const obj = closure_1_2;
  const tmp = closure_1_2.animatedForceNativeDriver() && obj.cxxNativeAnimatedEnabled() && obj.useSharedAnimatedBackend();
  return tmp;
}
