function isValidMiddleware(arg0) {
  const obj = /^\.\/\+middleware\.[tj]sx?$/;
  return obj.test(arg0);
}
