function getNavigationConfig(arg0, arg1, arg2) {
  let notFound;
  let sitemap;
  ({ sitemap, notFound } = arg2);
  const reactNavigationConfig = closure_1_4.getReactNavigationConfig(arg0, arg1);
  if (sitemap < false) {
    let obj15;
    closure_129_0 = "_sitemap";
    const _Object = Object;
    const values = Object.values(reactNavigationConfig.screens);
    if (!values.some(function() { /* body not rendered: F9701 */ })) {
      const SITEMAP_ROUTE_NAME = closure_1_3.SITEMAP_ROUTE_NAME;
      const obj1 = {};
      if (arg1) {
        obj1[SITEMAP_ROUTE_NAME] = "_sitemap";
        obj15 = obj1;
      } else {
        obj1[SITEMAP_ROUTE_NAME] = { path: "_sitemap" };
        obj15 = obj1;
      }
    }
    if (notFound < false) {
      let obj14;
      closure_130_0 = "*not-found";
      const _Object2 = Object;
      const values1 = Object.values(reactNavigationConfig.screens);
      if (!values1.some(function() { /* body not rendered: F9701 */ })) {
        const NOT_FOUND_ROUTE_NAME = closure_1_3.NOT_FOUND_ROUTE_NAME;
        const obj10 = {};
        if (arg1) {
          obj10[NOT_FOUND_ROUTE_NAME] = "*not-found";
          obj14 = obj10;
        } else {
          obj10[NOT_FOUND_ROUTE_NAME] = { path: "*not-found" };
          obj14 = obj10;
        }
      }
      const obj11 = { screens: null };
      const obj12 = {};
      const obj13 = { path: "" };
      const INTERNAL_SLOT_NAME = closure_1_3.INTERNAL_SLOT_NAME;
      HermesBuiltin.arraySpread(obj13, reactNavigationConfig);
      obj12[INTERNAL_SLOT_NAME] = obj13;
      HermesBuiltin.arraySpread(obj12, obj15);
      HermesBuiltin.arraySpread(obj12, obj14);
      obj11.screens = obj12;
      return obj11;
    }
    obj14 = {};
  }
  obj15 = {};
}
