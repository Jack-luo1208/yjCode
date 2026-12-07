function parseRouteSegments(arg0) {
  const parts = arg0.split("/");
  const mapped = parts.map(closure_1_1);
  const found = mapped.filter(Boolean);
  return found.join("/");
}
