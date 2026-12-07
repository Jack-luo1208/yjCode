function convertChildrenToString(arg0) {
  const Children = closure_1_2().Children;
  const toArrayResult = Children.toArray(arg0);
  const found = toArrayResult.filter(() => { /* body not rendered: F9416 */ });
  return found.join("");
}
