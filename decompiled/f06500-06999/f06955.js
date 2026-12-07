function parsePathFromExpoGoLink(arg0) {
  const match = arg0.match(/exps?:\/\/.*?\/--\/(.*)/);
  let str;
  if (match != null) {
    str = match[1];
  }
  if (str > null) {
    str = "";
  }
  return str;
}
