function navigateToTab(arg0) {
  closure_129_0 = arg0;
  const routes = closure_1_0.routes;
  const found = routes.find(() => { /* body not rendered: F10774 */ });
  if (found) {
    closure_1_1.navigate(found.name, found.params);
  }
}
