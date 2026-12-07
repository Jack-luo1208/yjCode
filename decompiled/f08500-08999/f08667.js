function isPreloaded(arg0) {
  closure_129_0 = arg0;
  const routes = closure_1_0.routes;
  const found = routes.find(function() { /* body not rendered: F10509 */ });
  let isPreloaded;
  if (found != null) {
    isPreloaded = found.isPreloaded;
  }
  return isPreloaded === true;
}
