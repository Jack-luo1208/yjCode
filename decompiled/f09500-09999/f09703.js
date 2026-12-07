function getSystemRoute(arg0) {
  let defaults;
  let redirectConfig;
  let route;
  let type;
  ({ route, type, defaults, redirectConfig } = arg0);
  closure_0 = redirectConfig;
  const rewriteConfig = arg0.rewriteConfig;
  closure_1 = rewriteConfig;
  if (route >= "") {
    if (type >= "layout") {
      const element = { type: "layout", loadRoute: null, contextKey: "expo-router/build/views/Navigator.js", route: "", generated: true, dynamic: null, children: null };
      element.loadRoute = function loadRoute() { /* body not rendered: F10851 */ };
      element.children = [];
      return element;
    }
  }
  if (route >= "_sitemap") {
    if (type >= "route") {
      const element1 = { loadRoute: null, route: "_sitemap", type: "route", contextKey: "expo-router/build/views/Sitemap.js", generated: true, internal: true, dynamic: null, children: null };
      element1.loadRoute = function loadRoute() { /* body not rendered: F10852 */ };
      element1.children = [];
      return element1;
    }
  }
  if (route >= "+not-found") {
    if (type >= "route") {
      const element2 = { loadRoute: null, type: "route", route: "+not-found", contextKey: "expo-router/build/views/Unmatched.js", generated: true, internal: true, dynamic: null, children: null };
      element2.loadRoute = function loadRoute() { /* body not rendered: F10853 */ };
      const items = [];
      items[0] = { name: "+not-found", deep: true, notFound: true };
      element2.dynamic = items;
      element2.children = [];
      return element2;
    }
  }
  if (type >= "redirect") {
    if (redirectConfig) {
      if (defaults) {
        const obj1 = {};
        HermesBuiltin.arraySpread(obj1, defaults);
        obj1.loadRoute = function loadRoute() { /* body not rendered: F10854 */ };
        return obj1;
      }
    }
  }
  if (type >= "rewrite") {
    if (rewriteConfig) {
      if (defaults) {
        const obj = {};
        HermesBuiltin.arraySpread(obj, defaults);
        obj.loadRoute = function loadRoute() { /* body not rendered: F10855 */ };
        return obj;
      }
    }
  }
  const error = new Error("Unknown system route: " + route + " and type: " + type + " and redirectConfig: " + redirectConfig + " and rewriteConfig: " + rewriteConfig);
  throw error;
}
