function shouldReactToColorSchemeChanges() {
  const expoConfig = closure_1_2().default.expoConfig;
  let router;
  if (expoConfig != null) {
    const extra = expoConfig.extra;
    if (extra != null) {
      router = extra.router;
    }
  }
  let adaptiveColors;
  if (router != null) {
    adaptiveColors = router.adaptiveColors;
  }
  return adaptiveColors !== false;
}
