function cleanPath(arg0) {
  const str = arg0.replace(/\/+/g, "/");
  const str2 = str.replace(/^\//, "");
  const replaced = str2.replace(/\?.*$/, "");
  let combined = replaced;
  if (!replaced.endsWith("/")) {
    const _HermesInternal = HermesInternal;
    combined = "" + replaced + "/";
  }
  return combined;
}
