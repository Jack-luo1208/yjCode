function hasUrlProtocolPrefix(arg0) {
  const obj = /^([\w\d_+.-]+:)?\/\//;
  return obj.test(arg0);
}
