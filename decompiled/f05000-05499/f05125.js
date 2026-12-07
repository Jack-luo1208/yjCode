function getStackRoutes(arg0) {
  const obj = { activeRoutes: null, preloadedRoutes: null };
  const routes = arg0.routes;
  obj.activeRoutes = routes.slice(0, arg0.index + 1);
  const routes1 = arg0.routes;
  obj.preloadedRoutes = routes1.slice(arg0.index + 1);
  return obj;
}
