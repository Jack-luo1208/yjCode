function appendSitemapRoute(arg0, arg1) {
  const files = arg0.files;
  if (!files.has("_sitemap")) {
    if (arg1.getSystemRoute) {
      const files2 = arg0.files;
      const items = [];
      const set = files2.set;
      items[0] = arg1.getSystemRoute({ type: "route", route: "_sitemap" });
      const result = set("_sitemap", items);
    }
  }
}
