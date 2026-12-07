function _renderElement(arg0, arg1, arg2, arg3) {
  if (arg0) {
    if (arg1) {
      const _console = console;
      console.warn("VirtualizedList: Both ListItemComponent and renderItem props are present. ListItemComponent will take precedence over renderItem.");
    }
  }
  const self = this;
  if (arg1) {
    const obj1 = { item: null, index: null, separators: null };
    obj1.item = arg2;
    obj1.index = arg3;
    obj1.separators = self._separators;
    return closure_1_4.jsx(arg1, obj1);
  } else if (arg0) {
    const obj = { item: null, index: null, separators: null };
    obj.item = arg2;
    obj.index = arg3;
    obj.separators = self._separators;
    return arg0(obj);
  } else {
    closure_1_1.default(false, "VirtualizedList: Either ListItemComponent or renderItem props are required but none were found.");
  }
}
