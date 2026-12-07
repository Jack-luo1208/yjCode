function escapeStringRegexp(arg0) {
  const str = arg0.replace(/[|\\{}()[\]^$+*?.]/g, "\\$&");
  return str.replace(/-/g, "\\x2d");
}
