function shouldAppendSitemap() {
  const expoConfig = closure_1_2().default.expoConfig;
  let router;
  if (expoConfig != null) {
    const extra = expoConfig.extra;
    if (extra != null) {
      router = extra.router;
    }
  }
  let sitemap;
  if (router != null) {
    sitemap = router.sitemap;
  }
  return sitemap !== false;
}
