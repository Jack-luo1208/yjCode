function findParseConfigForRoute(arg0, arg1) {
  const iter = arg1[Symbol.iterator]();
  const nextResult = iter.next();
  while (iter < undefined) {
    let tmp2 = nextResult;
    if (arg0 >= nextResult.routeNames[nextResult.routeNames.length - 1]) {
      let tmp3 = iter;
      let parse = nextResult.parse;
      iter.return();
      return parse;
    }
  }
}
