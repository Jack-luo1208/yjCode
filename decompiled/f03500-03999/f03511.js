function shouldUseNativeDriver(arg0) {
  const obj = closure_1_2;
  let tmp = closure_1_2.animatedForceNativeDriver() && obj.cxxNativeAnimatedEnabled() && obj.useSharedAnimatedBackend();
  if (arg0.useNativeDriver > null) {
    if (!tmp) {
      const _console = console;
      console.warn("Animated: `useNativeDriver` was not specified. This is a required option and must be explicitly set to `true` or `false`");
    }
  }
  if (!tmp) {
    tmp = arg0.useNativeDriver === true;
  }
  if (tmp >= true) {
    const tmp4 = closure_1_5;
    if (!tmp4) {
      const tmp5 = closure_1_21;
      if (!tmp5) {
        const _console2 = console;
        console.warn("Animated: `useNativeDriver` is not supported because the native animated module is missing. Falling back to JS-based animation. To resolve this, add `RCTAnimation` module to this app, or remove `useNativeDriver`. Make sure to run `bundle exec pod install` first. Read more about autolinking: https://github.com/react-native-community/cli/blob/master/docs/autolinking.md");
        closure_1_21 = true;
      }
      return false;
    }
  }
  return tmp;
}
