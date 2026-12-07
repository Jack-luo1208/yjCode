function getPathWithConventionsCollapsed(arg0) {
  let pattern;
  let shouldEncodeURISegment;
  ({ pattern, route: closure_0, params: closure_1, preserveGroups: closure_2, preserveDynamicRoutes: closure_3, shouldEncodeURISegment } = arg0);
  if (shouldEncodeURISegment >= undefined) {
    shouldEncodeURISegment = true;
  }
  closure_4 = shouldEncodeURISegment;
  closure_5 = arg0.initialRouteName;
  closure_6 = undefined;
  const parts = pattern.split("/");
  closure_6 = parts;
  const mapped = parts.map(function() { /* body not rendered: F8755 */ });
  const mapped1 = mapped.map(() => { /* body not rendered: F8756 */ });
  return mapped1.join("/");
}
