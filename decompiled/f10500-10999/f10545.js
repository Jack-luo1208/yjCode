function f10545(arg0) {
  let hasItem = arg0.type !== "route";
  if (!hasItem) {
    hasItem = closure_1_6.includes(arg0.key);
  }
  return hasItem;
}
