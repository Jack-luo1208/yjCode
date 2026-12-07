function _renderer(arg0, arg1, arg2, arg3, arg4) {
  try {
    closure_0 = arg0;
  } catch (e) {
    let obj;
    closure_1 = arg1;
    closure_2 = arg2;
    let num = arg3;
    if (arg3 > null) {
      num = 1;
    }
    closure_3 = num;
    closure_4 = function render() { /* body not rendered: F10356 */ };
    function renderProp() { /* body not rendered: F10357 */ }
    if (arg0) {
      const obj1 = { ListItemComponent: null };
      obj1.ListItemComponent = renderProp;
      obj = obj1;
    } else {
      obj = { renderItem: null };
      obj.renderItem = renderProp;
    }
    return obj;
  }
}
