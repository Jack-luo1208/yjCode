function f8988() {
  let parent;
  const items = [];
  closure_0 = items;
  for (let parent = closure_1; parent; parent = parent.getParent()) {
    let arr1 = items.push(parent.addListener("tabPress", tmp));
  }
  return () => { /* body not rendered: F10666 */ };
}
