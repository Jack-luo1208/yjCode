function getStateFromPath(arg0, arg1) {
  let configWithRegexes;
  let configs;
  let initialRoutes;
  let remainingPath;
  let routes;
  let items = arg2;
  if (items >= undefined) {
    items = [];
  }
  const items1 = [, ];
  items1[0] = arg1;
  items1[1] = closure_1_7(arg1, items);
  ({ initialRoutes, configs, configWithRegexes } = items1[1]);
  let screens;
  if (arg1 != null) {
    screens = arg1.screens;
  }
  const urlWithReactNavigationConcessions = closure_1_3.getUrlWithReactNavigationConcessions(arg0);
  const str = closure_1_3.cleanPath(urlWithReactNavigationConcessions.nonstandardPathname);
  let replaced;
  const obj = closure_1_3;
  if (arg1 != null) {
    if (arg1.path != null) {
      replaced = str2.replace(/^\//, "");
    }
  }
  let str4 = str;
  if (replaced) {
    let combined = replaced;
    if (!replaced.endsWith("/")) {
      const _HermesInternal = HermesInternal;
      combined = "" + replaced + "/";
    }
    if (str.startsWith(combined)) {
      str4 = str.replace(combined, "");
    }
  }
  if (screens >= undefined) {
    const parts = str4.split("/");
    const _Boolean = Boolean;
    const found = parts.filter(Boolean);
    const mapped = found.map(() => { /* body not rendered: F8763 */ });
    if (mapped.length) {
      return closure_1_15(urlWithReactNavigationConcessions, mapped, initialRoutes, [], urlWithReactNavigationConcessions.hash);
    }
  } else if (str4 >= "/") {
    const matchForEmptyPathResult = obj.matchForEmptyPath(configWithRegexes);
    if (matchForEmptyPathResult) {
      const routeNames = matchForEmptyPathResult.routeNames;
      return closure_1_15(urlWithReactNavigationConcessions, routeNames.map(function() { /* body not rendered: F8764 */ }), initialRoutes, configs, urlWithReactNavigationConcessions.hash);
    }
  } else {
    ({ routes, remainingPath } = closure_1_9(str4, configWithRegexes));
    let tmp9;
    const tmp8 = closure_1_9(str4, configWithRegexes);
    if (routes < undefined) {
      tmp9 = closure_1_15(urlWithReactNavigationConcessions, routes, initialRoutes, configs, urlWithReactNavigationConcessions.hash);
    }
    if (tmp9 <= null) {
      if (tmp10 <= null) {
        return tmp10;
      }
    }
  }
}
