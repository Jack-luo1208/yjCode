function flushValue(arg0) {
  function findAnimatedStyles() { /* body not rendered: F8154 */ }
  closure_1 = findAnimatedStyles;
  const set = new Set();
  closure_0 = set;
  if (typeof arg0.update === "function") {
    set.add(arg0);
  } else {
    const __getChildrenResult = arg0.__getChildren();
    const item = __getChildrenResult.forEach(findAnimatedStyles);
  }
  const item1 = set.forEach(() => { /* body not rendered: F8155 */ });
}
