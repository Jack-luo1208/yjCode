function isRouteGuarded(arg0, arg1) {
  let hasItem = arg1.has(arg0);
  if (!hasItem) {
    hasItem = arg1.has(arg0.replace(/\/index$/, ""));
  }
  return hasItem;
}
