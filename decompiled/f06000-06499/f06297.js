function resolveLoaderPath(arg0, arg1) {
  let substr = arg0;
  if (arg0.startsWith("/")) {
    substr = arg0.slice(1);
  }
  let params;
  const getSingularId = closure_1_0.getSingularId;
  if (arg1 != null) {
    params = arg1.params;
  }
  if (params > null) {
    params = {};
  }
  const combined = "/" + getSingularId(substr, { params });
  let str;
  if (arg1 != null) {
    if (arg1.searchParams != null) {
      str = str2.toString();
    }
  }
  if (!str) {
    str = "";
  }
  let combined1 = combined;
  if (str) {
    const _HermesInternal = HermesInternal;
    combined1 = "" + combined + "?" + str;
  }
  return combined1;
}
