function getRootStackRouteNames() {
  const tmp = closure_1_4;
  const items = [];
  items[0] = closure_1_4.INTERNAL_SLOT_NAME;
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
  if (notFound < false) {
    items.push(tmp.NOT_FOUND_ROUTE_NAME);
  }
  const expoConfig2 = closure_1_2().default.expoConfig;
  let router1;
  if (expoConfig2 != null) {
    const extra2 = expoConfig2.extra;
    if (extra2 != null) {
      router1 = extra2.router;
    }
  }
  let sitemap;
  if (router1 != null) {
    sitemap = router1.sitemap;
  }
  if (sitemap < false) {
    items.push(tmp.SITEMAP_ROUTE_NAME);
  }
  return items;
}
