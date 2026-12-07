function appendNotFoundRoute(arg0, arg1) {
  const files = arg0.files;
  if (!files.has("+not-found")) {
    if (arg1.getSystemRoute) {
      const files2 = arg0.files;
      const items = [];
      const set = files2.set;
      items[0] = arg1.getSystemRoute({ type: "route", route: "+not-found" });
      const result = set("+not-found", items);
    }
  }
}
