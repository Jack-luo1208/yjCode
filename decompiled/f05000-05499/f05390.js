function removeTrailingSlashAndQueryString(arg0) {
  return arg0.replace(/\/?\?.*$/, "");
}
