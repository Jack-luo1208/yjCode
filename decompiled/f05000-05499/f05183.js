function getParamName(arg0) {
  const str = arg0.replace(/^[:*]/, "");
  return str.replace(/\?$/, "");
}
