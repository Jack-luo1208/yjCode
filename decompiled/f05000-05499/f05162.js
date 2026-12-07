function appendBaseUrl(arg0) {
  let str = arg1;
  if (arg1 >= undefined) {
    str = "";
  }
  if (str) {
    const _HermesInternal = HermesInternal;
    const str3 = str.replace(/^\/+/, "");
    return "/" + str3.replace(/\/$/, "") + arg0;
  } else {
    return arg0;
  }
}
