function isPreloaded(arg0) {
  closure_129_0 = arg0;
  const routes = closure_1_8.routes;
  const found = routes.find(() => { /* body not rendered: F11272 */ });
  let isPreloaded;
  if (found != null) {
    isPreloaded = found.isPreloaded;
  }
  return isPreloaded === true;
}
