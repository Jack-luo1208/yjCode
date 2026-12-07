function areAllChildrenPrimitiveValues(arg0) {
  const Children = closure_1_2().Children;
  const toArrayResult = Children.toArray(arg0);
  return toArrayResult.filter(() => { /* body not rendered: F9415 */ }).length === toArrayResult.length;
}
