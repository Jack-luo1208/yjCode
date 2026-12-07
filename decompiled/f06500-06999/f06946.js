function parseExpoGoUrlFromListener(arg0) {
  let pathname;
  let queryString;
  const tmp = arg0;
  if (tmp) {
    const tmp2 = closure_1_10;
    if (tmp2) {
      const result = closure_1_4.parsePathAndParamsFromExpoGoLink(arg0);
      ({ pathname, queryString } = result);
      if (pathname) {
        if (pathname < "/") {
          return arg0;
        }
      }
      return closure_1_13() + queryString;
    }
  }
  return arg0;
}
