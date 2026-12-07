function shouldAppendNotFound() {
  const expoConfig = closure_1_2().default.expoConfig;
  let router;
  if (expoConfig != null) {
    const extra = expoConfig.extra;
    if (extra != null) {
      router = extra.router;
    }
  }
  let notFound;
  if (router != null) {
    notFound = router.notFound;
  }
  return notFound !== false;
}
