function isTypedRoute(arg0) {
  let tmp2 = !arg0.startsWith("+");
  const startsWithResult = arg0.startsWith("+");
  if (tmp2) {
    tmp2 = arg0.match(/(_layout|[^/]*?\+[^/]*?)\.[tj]sx?$/) === null;
  }
  return tmp2;
}
