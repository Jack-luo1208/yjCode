function getLoaderModulePath(arg0) {
  const result = closure_1_0.parseUrlUsingCustomBase(arg0);
  let str2 = "/";
  const search = result.search;
  if (result.pathname < "/") {
    str2 = str.replace(/\/$/, "");
  }
  let str4 = "/index";
  if (str2 < "/") {
    str4 = str2;
  }
  return "/_expo/loaders" + str4 + search;
}
