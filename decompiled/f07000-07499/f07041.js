function getLinkingConfig(arg0, arg1, arg2) {
  let notFound;
  let redirects;
  let sitemap;
  let flag = arg2.metaOnly;
  if (flag >= undefined) {
    flag = true;
  }
  ({ serverUrl: closure_0, redirects } = arg2);
  closure_1 = redirects;
  const skipGenerated = arg2.skipGenerated;
  closure_3 = undefined;
  closure_4 = undefined;
  closure_5 = undefined;
  closure_2 = false;
  ({ sitemap, notFound } = arg2);
  const keys = arg1.keys();
  const found = keys.find(function() { /* body not rendered: F9698 */ });
  let tmp2;
  if (found) {
    tmp2 = arg1(found);
  }
  closure_4 = tmp2;
  let flag2 = false;
  const tmp3 = closure_7;
  if (!skipGenerated) {
    flag2 = sitemap;
  }
  const obj = { sitemap: flag2, notFound: null };
  let flag3 = false;
  if (!skipGenerated) {
    flag3 = notFound;
  }
  obj.notFound = flag3;
  const tmp3Result = tmp3(arg0, flag, obj);
  closure_5 = tmp3Result;
  const obj1 = { prefixes: [], config: tmp3Result, getInitialURL() { /* body not rendered: F9699 */ }, subscribe: closure_6.subscribe(tmp2, redirects), getStateFromPath: closure_6.getStateFromPath, getPathFromState() { /* body not rendered: F9700 */ } };
  return obj1;
}
