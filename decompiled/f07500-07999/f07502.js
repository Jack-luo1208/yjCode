function endpoint(arg0, arg1) {
  const str = arg0.trim();
  const replaced = str.replace(/\/+$/, "");
  let combined = arg1;
  if (!arg1.startsWith("/")) {
    const _HermesInternal = HermesInternal;
    combined = "/" + arg1;
  }
  return "" + replaced + combined;
}
