function f10266(arg0) {
  const str = encodeURIComponent(closure_1_0);
  const replaced = str.replace(/%20/g, "+");
  const str2 = encodeURIComponent(arg0);
  return "" + replaced + "=" + str2.replace(/%20/g, "+");
}
