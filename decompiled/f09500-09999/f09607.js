function f9607(arg0) {
  let childrenResult;
  const children = arg0.children;
  if ("child" in arg0) {
    childrenResult = children(arg0.child);
  } else {
    childrenResult = children;
  }
  return childrenResult;
}
