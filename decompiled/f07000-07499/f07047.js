function getReactNavigationConfig(arg0, arg1) {
  let fromEntriesResult;
  const tmp = arg0;
  if (tmp) {
    const children = arg0.children;
    closure_0 = arg1;
    const _Object = Object;
    fromEntriesResult = Object.fromEntries(children.map(() => { /* body not rendered: F9702 */ }));
  } else {
    fromEntriesResult = {};
  }
  const obj1 = { initialRouteName: "type", screens: "mark" };
  obj1.screens = fromEntriesResult;
  return obj1;
}
