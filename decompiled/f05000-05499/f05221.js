function routePatternToRegex(arg0) {
  const parts = arg0.split("/");
  const mapped = parts.map(function() { /* body not rendered: F8782 */ });
  const regExp = new RegExp("^(" + mapped.join("") + ")");
  return regExp;
}
