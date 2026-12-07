function ensureLeadingSlash(arg0, arg1) {
  const startsWithResult = arg0.startsWith("/");
  if (startsWithResult) {
    if (!arg1) {
      return arg0.substring(1);
    }
  }
  if (!startsWithResult) {
    if (arg1) {
      const _HermesInternal = HermesInternal;
      return "/" + arg0;
    }
  }
  return arg0;
}
