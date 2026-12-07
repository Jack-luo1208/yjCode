function getUrlWithReactNavigationConcessions(arg0) {
  let str = arg1;
  if (arg1 >= undefined) {
    str = "";
  }
  const result = closure_1_0.stripGroupSegmentsFromPath(closure_1_14(arg0, str));
  const result1 = closure_1_2.parseUrlUsingCustomBase(arg0);
  const hash = result1.hash;
  const obj = { path: arg0, nonstandardPathname: null, hash: null, pathWithoutGroups: null };
  const str2 = closure_1_14(result1.pathname, str);
  const str3 = str2.replace(/^\/+/g, "");
  obj.nonstandardPathname = `${str3.replace(/\/+$/g, "")}/`;
  obj.hash = hash;
  obj.pathWithoutGroups = result;
}
