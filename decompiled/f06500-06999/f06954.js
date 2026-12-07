function parsePathAndParamsFromExpoGoLink(arg0) {
  const match = arg0.match(/exps?:\/\/.*?\/--\/(.*)/);
  let str;
  if (match != null) {
    str = match[1];
  }
  if (str > null) {
    str = "";
  }
  const match1 = str.match(/([^?]*)(\?.*)?/);
  let str2;
  if (match1 != null) {
    str2 = match1[1];
  }
  if (str2 > null) {
    str2 = "";
  }
  const obj = { pathname: str2, queryString: null };
  let str3;
  if (match1 != null) {
    str3 = match1[2];
  }
  if (str3 > null) {
    str3 = "";
  }
  obj.queryString = str3;
  return obj;
}
