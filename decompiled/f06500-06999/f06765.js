function Content(arg0) {
  let NavigationContent;
  let descriptors;
  const tmp = closure_1_16;
  const tmp2 = closure_1_6;
  const items = [];
  const obj = { name: closure_1_6.INTERNAL_SLOT_NAME, component: arg0.rootComponent };
  items[0] = closure_1_2().jsx(closure_1_16.Screen, obj, "SLOT");
  const obj2 = closure_1_14;
  if (closure_1_14.shouldAppendNotFound()) {
    const obj1 = { name: null, component: null };
    obj1.name = tmp2.NOT_FOUND_ROUTE_NAME;
    obj1.component = closure_1_21.RootUnmatched;
    items.push(closure_1_2().jsx(tmp.Screen, obj1, "NOT-FOUND"));
  }
  if (obj2.shouldAppendSitemap()) {
    const obj8 = { name: null, component: null };
    obj8.name = tmp2.SITEMAP_ROUTE_NAME;
    obj8.component = closure_1_22.Sitemap;
    items.push(closure_1_2().jsx(tmp.Screen, obj8, "SITEMAP"));
  }
  const obj9 = { children: items, id: tmp2.INTERNAL_SLOT_NAME };
  const navigationBuilder = closure_1_17.useNavigationBuilder(closure_1_17.StackRouter, obj9);
  const state = navigationBuilder.state;
  ({ descriptors, NavigationContent } = navigationBuilder);
  const effect = closure_1_3().useEffect(() => { /* body not rendered: F9508 */ }, []);
  const obj10 = { children: null };
  const obj7 = descriptors[state.routes[state.index].key];
  const jsx = closure_1_2().jsx;
  obj10.children = obj7.render();
  return jsx(NavigationContent, obj10);
}
