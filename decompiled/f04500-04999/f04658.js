function loadAsync(arg0) {
  let arr = arg0;
  if (!Array.isArray(arg0)) {
    const items = [];
    items[0] = arg0;
    arr = items;
  }
  return Promise.all(arr.map(() => { /* body not rendered: F8570 */ }));
}
