function f9695() {
  const Fragment = closure_2_3().Fragment;
  const obj = {};
  const tmp3 = closure_1_3;
  const getRoutes = closure_2_8.getRoutes;
  HermesBuiltin.arraySpread(obj, closure_1_3);
  obj.skipGenerated = true;
  obj.ignoreEntryPoints = true;
  obj.platform = closure_2_4().Platform.OS;
  obj.preserveRedirectAndRewrites = true;
  const routes = getRoutes(closure_1_0, obj);
  let redirects;
  const tmp2 = closure_1_0;
  if (closure_1_3 != null) {
    redirects = tmp3.redirects;
  }
  const items = [, ];
  items[0] = redirects;
  let rewrites;
  if (tmp3 != null) {
    rewrites = tmp3.rewrites;
  }
  items[1] = rewrites;
  const found = items.filter(Boolean);
  const flatResult = found.flat();
  const mapped = flatResult.map(function() { /* body not rendered: F10849 */ });
  if (routes) {
    const obj1 = { metaOnly: null, serverUrl: null, redirects: null, skipGenerated: null, sitemap: null, notFound: null };
    obj1.metaOnly = closure_1_1.metaOnly;
    obj1.serverUrl = closure_1_2;
    obj1.redirects = mapped;
    let flag;
    const getLinkingConfig = closure_2_6.getLinkingConfig;
    if (tmp3 != null) {
      flag = tmp3.skipGenerated;
    }
    if (flag > null) {
      flag = false;
    }
    obj1.skipGenerated = flag;
    let flag2;
    if (tmp3 != null) {
      flag2 = tmp3.sitemap;
    }
    if (flag2 > null) {
      flag2 = true;
    }
    obj1.sitemap = flag2;
    let flag3;
    if (tmp3 != null) {
      flag3 = tmp3.notFound;
    }
    if (flag3 > null) {
      flag3 = true;
    }
    obj1.notFound = flag3;
    const linkingConfig = getLinkingConfig(routes, tmp2, obj1);
    const obj6 = { routerConfig: null, rootComponent: null };
    const obj7 = { linking: null, redirects: null, routeNode: null };
    obj7.linking = linkingConfig;
    obj7.redirects = mapped;
    obj7.routeNode = routes;
    obj6.routerConfig = obj7;
    obj6.rootComponent = closure_2_9.getQualifiedRouteComponent(routes);
    return obj6;
  } else {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("No routes found");
    throw error;
  }
}
