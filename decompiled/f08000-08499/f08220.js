function f8220(arg0) {
  let num = closure_1.props.numColumns;
  if (num > null) {
    num = 1;
  }
  const tmp = closure_0;
  if (tmp) {
    if (num > 1) {
      const items = [];
      closure_0 = items;
      const items1 = [];
      closure_1 = items1;
      const viewableItems = arg0.viewableItems;
      const item = viewableItems.forEach(() => { /* body not rendered: F10358 */ });
      const changed = arg0.changed;
      const item1 = changed.forEach(() => { /* body not rendered: F10359 */ });
      const obj = { viewableItems: null, changed: null };
      obj.viewableItems = items1;
      obj.changed = items;
      tmp(obj);
    } else {
      tmp(arg0);
    }
  }
}
